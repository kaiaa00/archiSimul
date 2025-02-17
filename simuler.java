    private static final int MAX_ITERATIONS=100;

    public boolean simuler() {
        boolean b;
        int i=0; //nb d'itérations


        //Initialiser tous les fils à I
        for(Fil f : fils){
            f.setSignal(true); //Pour l'instant je n'ai pas initialisé à -1
        }

        while(i<MAX_ITERATIONS){
            b=true; //on suppose que le circuit est stable puis on commence à vérifier si elle le reste avant MAX_IT

            //On vérifie pour chaque fil du circuit
            for(Fil f : fils){
                boolean vs; //valeur de sortie du composant lié au fil
                boolean valeurmax=false;
                boolean v = fil.getSignal();

                    for(Composant c : f.getSource()){ //On parcourt les composants sources du fil
                         vs=c.evaluer();   //on calcule la valeur de sortie de ce composant en particulier, lié au fil
                    
                        if(vs!=valeurmax){
                            valeurmax=vs; //on a au moins une valeur true
                            break;       //(v') -> la valeur maximale de toutes les valeurs de sorties possibles des composants liés au fil
                        }
                    }
                 //Comparer la valeur v de f au sup v' de tous les valeurs de sorties possibles
                if(v!=valeurmax){
                    f.setSignal(valeurmax);
                    b=false; //le circuit n'est pour le moment pas stable
                }
            }
            if(b==true){
                return true;
            }
            i++;
        }
        return false;
        //on a fini MAX itérations et les fils changent toujours de valeur donc le circuit est instable
        //throw new IllegalStateException("On a fini MAX_ITERATIONS : le circuit est instable");
    }

