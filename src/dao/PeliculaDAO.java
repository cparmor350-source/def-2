package dao;

import database.ConexionDB;
import model.Actor;
import model.Pelicula;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeliculaDAO {

    // INSERTAR
    public void insertar(Pelicula p) throws Exception {
        String sql="INSERT INTO peliculas(titulo,genero,duracion,presupuesto) VALUES(?,?,?,?)";

        try(Connection con= ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,p.getTitulo());
            ps.setString(2,p.getGenero());
            ps.setInt(3,p.getDuracion());
            ps.setDouble(4,p.getPresupuesto());
            ps.executeUpdate();
        }
    }

    // ACTUALIZAR
    public void actualizar(Pelicula p) throws Exception {
        String sql="UPDATE peliculas SET titulo=?,genero=?,duracion=?,presupuesto=? WHERE id=?";

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,p.getTitulo());
            ps.setString(2,p.getGenero());
            ps.setInt(3,p.getDuracion());
            ps.setDouble(4,p.getPresupuesto());
            ps.setInt(5,p.getId());

            ps.executeUpdate();
        }
    }

    // BORRAR
    public void borrar(int id) throws Exception {
        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(
                    "DELETE FROM peliculas WHERE id=?")){

            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }

    // TODAS CON NUM ACTORES
    public void peliculasConNumActores() throws Exception {

        String sql="""
            SELECT p.titulo, COUNT(r.actor_id) total
            FROM peliculas p
            LEFT JOIN reparto r ON p.id=r.pelicula_id
            GROUP BY p.id
        """;

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){

            while(rs.next()){
                System.out.println(rs.getString(1)+" -> "+rs.getInt(2));
            }
        }
    }

    // ACTORES DE UNA PELICULA
    public List<Actor> actoresDePelicula(int id) throws Exception {

        List<Actor> lista=new ArrayList<>();

        String sql="""
            SELECT a.*
            FROM actores a
            JOIN reparto r ON a.id=r.actor_id
            WHERE r.pelicula_id=?
        """;

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                Actor a=new Actor();
                a.setId(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                lista.add(a);
            }
        }

        return lista;
    }

    // MAS DE 3 ACTORES
    public void peliculasMas3Actores() throws Exception {

        String sql="""
            SELECT p.titulo
            FROM peliculas p
            JOIN reparto r ON p.id=r.pelicula_id
            GROUP BY p.id
            HAVING COUNT(*)>3
        """;

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){

            while(rs.next())
                System.out.println(rs.getString(1));
        }
    }

    // TOP 3 PRESUPUESTO
    public void top3Presupuesto() throws Exception {

        String sql="SELECT titulo,presupuesto FROM peliculas ORDER BY presupuesto DESC LIMIT 3";

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()){

            while(rs.next())
                System.out.println(rs.getString(1)+" "+rs.getDouble(2));
        }
    }

    // MAS LARGA POR GENERO
    public void masLargaGenero(String genero) throws Exception {

        String sql="""
            SELECT titulo,duracion
            FROM peliculas
            WHERE genero=?
            ORDER BY duracion DESC
            LIMIT 1
        """;

        try(Connection con=ConexionDB.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,genero);

            ResultSet rs=ps.executeQuery();

            if(rs.next())
                System.out.println(rs.getString(1)+" "+rs.getInt(2));
        }
    }
}