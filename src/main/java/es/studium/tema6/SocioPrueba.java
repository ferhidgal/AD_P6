package es.studium.tema6;

import org.bson.Document;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import static com.mongodb.client.model.Filters.eq;

import java.util.ArrayList;
import java.util.List;

public class SocioPrueba {
	
	public static void main(String[] args)
	{
		// Conexión con MongoDB
		MongoClient conexion = MongoClients.create("mongodb://localhost:27017");
		
		// Base de datos
		MongoDatabase database = conexion.getDatabase("Gimnasio");
		
		// Colección
		MongoCollection<Document> socios = database.getCollection("socios");
		
		// INSERTAR SOCIO DE PRUEBA
		socios.insertOne(Document.parse(
		"{Nombre: 'Socio de Prueba', Edad: 25, Cuota_pagada: false, Id_socio: 'TEST01', " +
		"contacto: {telefono: '600000000', tipo: 'movil'}, " +
		"actividades: ['Yoga']}"));
		
		// BUSCAR SOLO EL SOCIO DE PRUEBA
		FindIterable<Document> busqueda = socios.find(eq("Nombre", "Socio de Prueba"));
		
		// Convertir FindIterable a lista para usar for con índice
		List<Document> listaSocio = new ArrayList<>();
		busqueda.into(listaSocio);
		
		// MOSTRAR SOLO ESTE SOCIO
		for(int i = 0; i < listaSocio.size(); i++) {
			Document socio = listaSocio.get(i);
			
			System.out.println("Nombre: " + socio.get("Nombre"));
			System.out.println("Edad: " + socio.get("Edad"));
			System.out.println("Cuota pagada: " + socio.get("Cuota_pagada"));
			System.out.println("ID socio: " + socio.get("Id_socio"));
			
			Document contacto = (Document) socio.get("contacto");
			System.out.println("Telefono: " + contacto.get("telefono"));
			System.out.println("Tipo telefono: " + contacto.get("tipo"));
			
			System.out.println("Actividades: " + socio.get("actividades"));
			System.out.println();
		}

		conexion.close();
	}
}
