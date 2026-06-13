package com.ebac.modulo36.model;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import java.util.Objects;
import java.util.Optional;

public class TelefonoModel {
    private final MongoCollection<Document> collection;
    public TelefonoModel(MongoDatabase database){collection=database.getCollection("telefonos");}
    public void guardar(Document document){
        collection.insertOne(document);
    }
    public void obtener (){
        FindIterable<Document> telefonos = collection.find();
        for (Document telefono : telefonos){
            ObjectId id = telefono.getObjectId("_id");
            int numero = telefono.getInteger("numero");
            String tipo = telefono.getString("tipo");
            System.out.println("Id: " +id +", Numero: " + numero + ", Tipo: " + tipo);
        }
    }
    public Optional<Document> ObtenerPorId(Document document){
        Document telefono = collection.find(document).first();
        if (!Objects.isNull(telefono)){
            ObjectId id = telefono.getObjectId("_id");
            int numero = telefono.getInteger("numero");
            String tipo = telefono.getString("tipo");
            System.out.println("Id: " +id +", Numero: " + numero + ", Tipo: " + tipo);

            return Optional.of(telefono);
        }
        return Optional.empty();
    }
    public void actualizar(Document documentoActual, Document documentoNuevo){
        UpdateResult updateResult = collection.updateOne(documentoActual, documentoNuevo);
        if (updateResult.getModifiedCount()>0){
            System.out.println("Telefono actualizado exitosamente");
        } else {
            System.out.println("Telefono no actualizado");
        }
    }
    public void eliminar(Document document){
        DeleteResult deleteResult = collection.deleteOne(document);
        if (deleteResult.getDeletedCount()>0){
            System.out.println("Telefono eliminado exitosamente");
        } else {
            System.out.println("Telefono no eliminado");
        }
    }
}
