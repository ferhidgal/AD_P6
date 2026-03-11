package es.studium.tema6;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import static com.mongodb.client.model.Filters.*;

public class MongoEj4
{
	public static void main(String[] args)
	{
		// Conexión con MongoDB
		MongoClient conexion = MongoClients.create("mongodb://localhost:27017");
		
		// Base de datos
		MongoDatabase database = conexion.getDatabase("Gimnasio");
		
		// Colección
		MongoCollection<Document> socios = database.getCollection("socios");
		
		// BORRAR SOCIO PRUEBA
		socios.deleteOne(eq("Nombre", "Socio de Prueba"));
		
		// BORRAR SOCIOS CON MÁS DE 70 AÑOS		
		socios.deleteMany(gt("Edad", 70));
		
		System.out.println("Borrados realizados correctamente.");
		
		// Cerrar conexión
		conexion.close();
	}
}