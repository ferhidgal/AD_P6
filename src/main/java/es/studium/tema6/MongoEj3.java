package es.studium.tema6;

import org.bson.Document;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import static com.mongodb.client.model.Filters.*;
import static com.mongodb.client.model.Updates.*;
import com.mongodb.client.model.Updates;

import java.util.ArrayList;
import java.util.List;

public class MongoEj3
{
	public static void main(String[] args)
	{
		// Conexión con MongoDB
		MongoClient conexion = MongoClients.create("mongodb://localhost:27017");
		
		// Base de datos
		MongoDatabase database = conexion.getDatabase("Gimnasio");
		
		// Colección socios
		MongoCollection<Document> socios = database.getCollection("socios");
	
		// Socios que tengan "Yoga" en actividades
		socios.updateMany(
				eq("actividades", "Yoga"),
				Updates.combine(
						set("Cuota_pagada", true),
						set("descuento_fidelidad", 15)
				)
		);
		
		// Mostrar resultados actualizados.
		System.out.println("SOCIOS ACTUALIZADOS\n");
		
		FindIterable<Document> busqueda = socios.find(eq("actividades", "Yoga"));
		
		// Convertir FindIterable a lista para usar for con índice.
		List<Document> listaSocios = new ArrayList<>();
		busqueda.into(listaSocios);
		
		for(int i = 0; i < listaSocios.size(); i++)
		{
			Document socio = listaSocios.get(i);
			System.out.println("Nombre: " + socio.get("Nombre"));
			System.out.println("Edad: " + socio.get("Edad"));
			System.out.println("Cuota pagada: " + socio.get("Cuota_pagada"));
			System.out.println("Descuento fidelidad: " + socio.get("descuento_fidelidad"));
			System.out.println("\n");
		}
		
		// Cerrar conexión
		conexion.close();
	}
}