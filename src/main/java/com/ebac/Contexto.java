package com.ebac;
import com.ebac.modulo33.MysqlConnection;
import com.ebac.modulo34.dto.Direccion;
import com.ebac.modulo34.dto.Telefono;
import com.ebac.modulo34.dto.Usuario;
import com.ebac.modulo34.model.DireccionModel;
import com.ebac.modulo34.model.TelefonoModel;
import com.ebac.modulo34.model.UsuarioModel;
import java.sql.Connection;
import java.sql.SQLException;

public class Contexto {

    static Connection connection;
    public static void main (String[] args) throws SQLException, ClassNotFoundException {
        String url = "jdbc:mysql://localhost:3306/modulo33";
        String user = "root";
        String password = "root123";

        MysqlConnection mysqlConnection = new MysqlConnection();
        connection = mysqlConnection.getConnection(url, user, password);

        //OperacionConUsuarios();
        //OperacionConTelefonos();
        OperacionConDirecciones();

        connection.close();
    }


    public static void OperacionConUsuarios() throws SQLException{
        System.out.println("--Operación con usuarios--");
        Usuario usuarioMaria = crearUsuario("Maria",25);
        Usuario usuarioJulian = crearUsuario("Julian",23);

        UsuarioModel usuarioModel = new UsuarioModel(connection);
        usuarioMaria = usuarioModel.save(usuarioMaria);
        usuarioJulian = usuarioModel.save(usuarioJulian);

        System.out.println(usuarioMaria);
        System.out.println(usuarioJulian);
        System.out.println("-------------------");

        Usuario usuario1EnDB = usuarioModel.getById(1);
        System.out.println(usuario1EnDB);
        Usuario usuario2EnDB = usuarioModel.getById(2);
        System.out.println(usuario2EnDB);
        System.out.println("-------------------");

        Usuario usuarioInexistente = usuarioModel.getById(3);
        System.out.println(usuarioInexistente);
        System.out.println("-------------------");

        usuarioModel.deleteById(2);
        Usuario usuario2Eliminado = usuarioModel.getById(2);
        System.out.println("Usuario eliminado");

    }

    private static Usuario crearUsuario(String nombre, int edad) {
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEdad(edad);
        return usuario;
    }

    public static void OperacionConTelefonos () throws SQLException {
        System.out.println("--Operación con telefonos--");
        Telefono telefono = crearTelefono(1,"722-568-4836","celular");

        TelefonoModel telefonoModel = new TelefonoModel(connection);
        telefonoModel.save(telefono);
        Telefono telefonoEnDB = telefonoModel.getById(1);
        System.out.println(telefonoEnDB);
    }

    private static Telefono crearTelefono(int idUsuario, String numero, String tipo){
        Telefono telefono = new Telefono();
        telefono.setIdUsuario(idUsuario);
        telefono.setNumero(numero);
        telefono.setTipo(tipo);
        return telefono;
    }

    public static void OperacionConDirecciones () throws SQLException {
        System.out.println("--Operación con direcciones--");
        Direccion direccion = crearDireccion(1, "Septiembre", 16, "México");

        DireccionModel direccionModel = new DireccionModel(connection);
        direccionModel.save(direccion);
        Direccion direccionEnDB = direccionModel.getById(1);
        System.out.println(direccionEnDB);
    }

    private static Direccion crearDireccion(int idUsuario, String calle,int numero, String estado){
        Direccion direccion = new Direccion();
        direccion.setIdUsuario(idUsuario);
        direccion.setCalle(calle);
        direccion.setNumero(numero);
        direccion.setEstado(estado);
        return direccion;
    }
}
