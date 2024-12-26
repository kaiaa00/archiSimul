public class Simulation {
    private boolean button ;

    public  Simulation()
    {
        button=false ;
    }
    public  void startsimulation()
    {
        button =true ;
    }
    public  void stopsimulation()
    {
        button =false ;
    }
    public  boolean statut ()
    {
        return button;
    }
}
