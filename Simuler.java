public class Circuit{

    private static final int MAX_ITERATIONS=100;

    public void simulerr(){
        boolean b;
        int i=0; //nb d'itérations


        //Initialiser tous les fils à I
        for(Fil f : fils){
            f.setsignal(0);   // on pourrait ajouter une méthode dans la classe Fil pour fixer une valeur au fil
        }

        while(i<MAX_ITERATIONS){
            b=true; //on suppose que le circuit est stable puis on commence à vérifier si elle le reste avant MAX_IT

            //On vérifie pour chaque fil du circuit
            for(Fil f : fils){
                int vs; //valeur de sortie du composant lié au fil
                int valeurmax=0;
                int v = fil.getSignal();

                    for(Composant c : f.sources){ //On pourrait ajouter une méthode pour avoir toutes les sources du fil(les composants liés au fil)
                         vs=c.evaluer();   //on calcule la valeur de sortie de ce composant en particulier, lié au fil
                    
                        if(vs>valeurmax){
                            valeurmax=vs;       //c'est v' la valeur maximale de toutes les valeurs de sorties possibles des composants liés au fil
                        }
                    }
                 //Comparer la valeur v de f au sup v' de tous les valeurs de sorties possibles
                if(v!=valeurmax){
                    f.setSignal(valeurmax);
                    b=false; //le circuit n'est pour le moment pas stable
                }
            }
            if(b==true){
                return;
            }
            i++;
        }
        //on a fini MAX itérations donc le circuit est instable
        throw new IllegalStateException("On a fini MAX_ITERATIONS : le circuit est instable");
    }
}
