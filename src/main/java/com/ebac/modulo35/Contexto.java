package com.ebac.modulo35;
import com.ebac.modulo35.dto.Usuario;
import com.ebac.modulo35.model.UsuarioModel;
import com.ebac.modulo35.dto.Telefonos;
import com.ebac.modulo35.model.TelefonoModel;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.swing.text.html.parser.Entity;

public class Contexto {
    public static  void main (String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("connectionLocalMySQL");
        EntityManager entityManager= entityManagerFactory.createEntityManager();

        UsuarioModel usuarioModel= new UsuarioModel(entityManager);
        TelefonoModel telefonoModel= new TelefonoModel(entityManager);
/*
        //Crear Usuario
        Usuario usuarioJuan = new Usuario();
        usuarioJuan.setNombre("Juan");
        usuarioJuan.setEdad(38);
        usuarioModel.guardar(usuarioJuan);

        //Obtener usuario
        Usuario usuario = usuarioModel.obtenerPorId(8);
        System.out.println("Usuario Juan: " + usuario);

        //Actualizar usuario
        usuario.setEdad(50);
        usuarioModel.actualizar(usuario);

        Usuario usuarioJuanActualizado = usuarioModel.obtenerPorId(8);
        System.out.println("Usuario Juan actualizado: " + usuarioJuanActualizado);

        usuarioModel.eliminar(usuario);
        usuario = usuarioModel.obtenerPorId(8);
        System.out.println("Usuario Juan: " + usuario);
*/
        //crearUsuarios (15, usuarioModel);
        usuarioModel.obtenerUsuarios().forEach(System.out::println);
        //entityManager.close();
        //entutyManagerFactory.close();


        //Crear telefono
        Telefonos telefono1 = new Telefonos();
        telefono1.setNumero("7226483512");
        telefono1.setTipo("oficina");
        telefono1.setIdTelefono(2);
        telefonoModel.guardar(telefono1);

        //Obtener telefonos
        Telefonos telefono = telefonoModel.obtenerPorId(1);
        System.out.println("Telefono: " + telefono);

        //Actualizar telefono
        telefono.setTipo("Casa");
        telefonoModel.actualizar(telefono);

        Telefonos telefonoActualizado = telefonoModel.obtenerPorId(2);
        System.out.println("Telefono actualizado: " + telefonoActualizado);

        telefonoModel.eliminar(telefono);
        telefono = telefonoModel.obtenerPorId(2);
        System.out.println("Telefono eliminado: " + telefono);

        //crearTelefono (5, telefonoModel);
        telefonoModel.obtenerTelefonos().forEach(System.out::println);
        //entityManager.close();
        //entutyManagerFactory.close();
    }

    private static void crearUsuarios (int num, UsuarioModel usuarioModel) {
        Usuario usuario;
        for (int i = 0; i<num; i++){
            usuario =new Usuario();
            usuario.setNombre("Usuario"+usuario);
            usuario.setEdad(20+i);
            usuarioModel.guardar(usuario);
        }
    }

    //TELEFONOS
        private static void crearTelefono (int num, TelefonoModel telefonoModel) {
            Telefonos telefono;
            for (int i = 0; i<num; i++){
                telefono =new Telefonos();
                telefono.setIdUsuario(20+i);
                telefono.setNumero("565489236");
                telefono.setTipo("Casa");
                telefonoModel.guardar(telefono);
            }
        }
}
