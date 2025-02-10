package mvc_ex;

public class CounterController {
    private final CounterModel model;
    private final View view;

    public CounterController(CounterModel model, View view) {
        this.model = model;
        this.view = view;

        // Ajoute l'action au bouton
        view.getIncrementButton().setOnAction(event -> incrementCounter());
    }

    public void incrementCounter() {
        model.increment();
        view.updateCount(model.getCount());
    }
}
