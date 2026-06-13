package com.ebac.modulo36;

import com.ebac.modulo36.model.UsuarioModel;
import com.ebac.modulo36.model.TelefonoModel;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Optional;

public class Contexto {
    public static  void main (String[] args){
        String connectionString = "mongodb://admin:admin123@localhost:27017";
        MongoClient mongoClient = MongoClients.create(connectionString);
        MongoDatabase database = mongoClient.getDatabase("modulo36");
        UsuarioModel usuarioModel = new UsuarioModel(database);
        TelefonoModel telefonoModel = new TelefonoModel(database);
        //Usuario
        /*
        Document document= new Document("nombre", "Pedro").append("edad",24);
        usuarioModel.guardar(document);
        */
        usuarioModel.obtener();

        ObjectId objectId= new ObjectId("6a2ced1e0676f94906ea7201");
        Document documentoABuscar = new Document("_id", objectId);
        Optional<Document> usuarioEncontrado = usuarioModel.ObtenerPorId(documentoABuscar);
        usuarioModel.ObtenerPorId(documentoABuscar);

        usuarioEncontrado.ifPresent(usuarioActual -> {
            Document document = new Document("nombre","PedroActualizado").append("edad", 20);
            Document usuarioActualizado = new Document("$set", document);
            usuarioModel.actualizar(usuarioActual, usuarioActualizado);
        });
        usuarioModel.obtener();

        usuarioModel.obtener();
        usuarioEncontrado.ifPresent(usuarioModel::eliminar);
        usuarioModel.obtener();
        //Telefonos

        Document document= new Document("numero", 55896824).append("tipo","oficina");
        telefonoModel.guardar(document);

        telefonoModel.obtener();

        ObjectId telefonoId= new ObjectId("6a2ced1e0676f94906ea7225");
        Document documentoTelefonoBuscar = new Document("_id", telefonoId);
        Optional<Document> telefonoEncontrado = telefonoModel.ObtenerPorId(documentoTelefonoBuscar);
        telefonoModel.ObtenerPorId(documentoTelefonoBuscar);

        telefonoEncontrado.ifPresent(telefonoActual -> {
            Document document1 = new Document("numero",55896145).append("tipo", "casa");
            Document telefonoActualizado = new Document("$set", document1);
            telefonoModel.actualizar(telefonoActual, telefonoActualizado);
        });
        telefonoModel.obtener();

        telefonoModel.obtener();
        telefonoEncontrado.ifPresent(telefonoModel::eliminar);
        telefonoModel.obtener();
    }
}
