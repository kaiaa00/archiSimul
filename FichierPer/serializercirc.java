package circuit;
import javax.swing.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;



public class serializercirc {
    public void sauvegardercircuit(){
//un fichier Jfilechoose a été crée pour permettre a l'utilisateur de sauvegarder son fichier a l'endoit voulu//
    JFileChooser fichchoix = new JFileChooser();
    fichchoix.setDialogTitle("sauvegarde du fichier");
    //le show permet d'afficher la boite de sauvegarde en attendant la selection du user//

    int userselect =fichchoix.showSaveDialog(null);
    if(userselect == JFileChooser.APPROVED_OPTION){
        //récupère le ficher après que le user ait cliqué sur save//

        File filesauv= fichchoix.getSelectedFile();
    final circuit circ= new circuit();
    //ObjectOutputStream nouv = null(a revoir)//


    // Sérialiser l'objet Circuit dans le fichier sélectionnépar le user//
    try (FileOutputStream fich = new FileOutputStream(filesauv);
    ObjectOutputStream nouv = new ObjectOutputStream(fich)) {

         nouv.writeObject(circ); // Écrire l'objet dans le fichier sélectionné//
         nouv.flush(); // Forcer l'écriture des données pour etre bien sur//

   // Afficher un message de succès//
   JOptionPane.showMessageDialog(null, "Circuit sauvegardé dans " + filesauv.getAbsolutePath());

} catch (IOException e) {
   // Gérer les erreurs //
   JOptionPane.showMessageDialog(null, "Erreur de sauvegarde : " + e.getMessage());
}
} else {
     // Si le user annule la sauvegarde//
     JOptionPane.showMessageDialog(null, "Sauvegarde annulée");
        }
    }
}

    

