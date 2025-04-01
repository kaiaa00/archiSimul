package ig;

import javafx.scene.canvas.Canvas;
import javafx.scene.control.TreeItem;
import javafx.scene.layout.BorderPane;

import java.util.HashMap;
import java.util.Map;

public class CanvasManager {
    private BorderPane root;
    private TreeItem<String> project;
    private Map<TreeItem<String>, Canvas> circuitCanvases;
    private View c;

    public CanvasManager(BorderPane root, TreeItem<String> p) {
        this.root = root;
        this.project = p;
        this.circuitCanvases = new HashMap<>();

        // Initialiser le canvas principal

        Canvas mainCanvas = new Canvas(800, 800);

        circuitCanvases.put(project, mainCanvas);
        root.setRight(mainCanvas);
    }

    public void addCircuit() {
        TreeItem<String> newCircuit = new TreeItem<>("Circuit " + (project.getChildren().size() + 1));
        project.getChildren().add(newCircuit);

        Canvas newCanvas = new Canvas(800, 800);
        circuitCanvases.put(newCircuit, newCanvas);
        c.dessinerCanvas();
        // Mettre à jour l'affichage pour montrer le nouveau canvas
        root.setRight(newCanvas);
    }

    public void removeCircuit(TreeItem<String> selectedItem) {
        if (selectedItem != null && selectedItem != project){ //&& selectedItem.childof(project)) {
            project.getChildren().remove(selectedItem);
            circuitCanvases.remove(selectedItem);

            // Mettre à jour l'affichage pour revenir au canvas principal ou précédent
            if (!project.getChildren().isEmpty()) {
                root.setRight(circuitCanvases.get(project.getChildren().get(project.getChildren().size() - 1)));
            } else {
                root.setRight(circuitCanvases.get(project));
            }
        }
    }

    public void selectCircuit(TreeItem<String> selectedItem) {
        if (selectedItem != null){// && selectedItem.childof(project)) {
            Canvas selectedCanvas = circuitCanvases.get(selectedItem);
            if (selectedCanvas != null) {
                root.setRight(selectedCanvas);
            }
        }
    }
}
