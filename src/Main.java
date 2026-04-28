import dao.ActorDAO;
import dao.PeliculaDAO;
import model.Actor;
import model.Pelicula;

public class Main {

    public static void main(String[] args) throws Exception {

        PeliculaDAO peliculaDAO=new PeliculaDAO();
        ActorDAO actorDAO=new ActorDAO();

        // MISMO OBJETO
        Pelicula p=new Pelicula("Prueba","Accion",120,5000000);

        peliculaDAO.insertar(p);

        p.setId(11);
        p.setTitulo("Actualizada");
        peliculaDAO.actualizar(p);

        peliculaDAO.borrar(11);

        peliculaDAO.peliculasConNumActores();
        peliculaDAO.peliculasMas3Actores();
        peliculaDAO.top3Presupuesto();
        peliculaDAO.masLargaGenero("Acción");

        Actor a=new Actor("Actor Test","España",40);

        actorDAO.insertar(a);
        a.setId(11);
        actorDAO.actualizar(a);

        actorDAO.asignarActor(1,1,"Extra");
        actorDAO.eliminarActor(1,1);

        actorDAO.actoresPorNacionalidad();
        actorDAO.edadMedia();
        actorDAO.actoresSinPeliculas();
    }
}