package dao;

import database.ConexionDB;
import model.Actor;

import java.sql.*;

public class ActorDAO {

    public void insertar(Actor a) throws Exception {

        String sql="INSERT INTO actores(nombre,nacionalidad,edad) VALUES(?,?,?)";

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,a.getNombre());
            ps.setString(2,a.getNacionalidad());
            ps.setInt(3,a.getEdad());
            ps.executeUpdate();
        }
    }

    public void actualizar(Actor a) throws Exception {

        String sql="UPDATE actores SET nombre=?,nacionalidad=?,edad=? WHERE id=?";

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,a.getNombre());
            ps.setString(2,a.getNacionalidad());
            ps.setInt(3,a.getEdad());
            ps.setInt(4,a.getId());
            ps.executeUpdate();
        }
    }

    public void borrar(int id) throws Exception {

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(
                    "DELETE FROM actores WHERE id=?")){

            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }

    // ASIGNAR ACTOR A PELICULA
    public void asignarActor(int actorId,int peliculaId,String personaje) throws Exception {

        String sql="INSERT INTO reparto(actor_id,pelicula_id,personaje) VALUES(?,?,?)";

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,actorId);
            ps.setInt(2,peliculaId);
            ps.setString(3,personaje);
            ps.executeUpdate();
        }
    }

    // ELIMINAR ACTOR DE PELICULA
    public void eliminarActor(int actorId,int peliculaId) throws Exception {

        String sql="DELETE FROM reparto WHERE actor_id=? AND pelicula_id=?";

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,actorId);
            ps.setInt(2,peliculaId);
            ps.executeUpdate();
        }
    }

    // NUM ACTORES POR NACIONALIDAD
    public void actoresPorNacionalidad() throws Exception {

        String sql="SELECT nacionalidad,COUNT(*) total FROM actores GROUP BY nacionalidad";

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){

            while(rs.next())
                System.out.println(rs.getString(1)+" -> "+rs.getInt(2));
        }
    }

    // EDAD MEDIA
    public void edadMedia() throws Exception {

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(
                    "SELECT AVG(edad) FROM actores");
            ResultSet rs=ps.executeQuery()){

            if(rs.next())
                System.out.println("Edad media: "+rs.getDouble(1));
        }
    }

    // SIN PELICULAS
    public void actoresSinPeliculas() throws Exception {

        String sql="""
            SELECT a.nombre
            FROM actores a
            LEFT JOIN reparto r ON a.id=r.actor_id
            WHERE r.actor_id IS NULL
        """;

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){

            while(rs.next())
                System.out.println(rs.getString(1));
        }
    }
}