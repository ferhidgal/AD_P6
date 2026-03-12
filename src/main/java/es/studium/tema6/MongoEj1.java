package es.studium.tema6;


import java.util.ArrayList;
import java.util.List;

import org.bson.Document;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

public class MongoEj1
{
	public static void main(String[] args)
	{
		// Conexión con MongoDB
		MongoClient conexion = MongoClients.create("mongodb://localhost:27017");
		
		// Base de datos
		MongoDatabase database = conexion.getDatabase("Gimnasio");
		
		// Colección socios
		MongoCollection<Document> socios = database.getCollection("socios");
		
		//INSERCIÓN DE SOCIOS.
		
		// Socio 1
		socios.insertOne(Document.parse(
		"{Nombre: 'Francisco', Edad: 28, Cuota_pagada: true, Id_socio: '01', " +
		"contacto: {telefono: '699123456', tipo: 'movil'}, " +
		"actividades: ['Yoga', 'Pesas']}"));

		// Socio 2
		socios.insertOne(Document.parse(
		"{Nombre: 'Laura', Edad: 35, Cuota_pagada: false, Id_socio: '02', " +
		"contacto: {telefono: '954220044', tipo: 'fijo'}, " +
		"actividades: ['Pilates', 'Spinning']}"));

		// Socio 3
		socios.insertOne(Document.parse(
		"{Nombre: 'Roberto', Edad: 41, Cuota_pagada: true, Id_socio: '03', " +
		"contacto: {telefono: '611998877', tipo: 'movil'}, " +
		"actividades: ['Boxeo']}"));

		// Socio 4
		socios.insertOne(Document.parse(
		"{Nombre: 'Susana', Edad: 22, Cuota_pagada: true, Id_socio: '04', " +
		"contacto: {telefono: '955445566', tipo: 'fijo'}, " +
		"actividades: ['Yoga', 'Zumba', 'Pesas']}"));
		
		// Socio 5
		socios.insertOne(Document.parse(
		"{Nombre: 'Rodrigo', Edad: 72, Cuota_pagada: false, Id_socio: '05', " +
		"contacto: {telefono: '955448888', tipo: 'fijo'}, " +
		"actividades: ['Fútbol', 'Tenis', 'Pesas']}"));
		
		// Socio 6
		socios.insertOne(Document.parse(
		"{Nombre: 'Juana', Edad: 22, Cuota_pagada: false, Id_socio: '06', " +
		"contacto: {telefono: '900445566', tipo: 'fijo'}, " +
		"actividades: ['Yoga', 'Pesas']}"));
		
		
		// Mostrar todos los socios. 
		FindIterable<Document> busquedaTotal = socios.find();
		
		// Convertir FindIterable a lista
		List<Document> listaSocios = new ArrayList<>();
		busquedaTotal.into(listaSocios);

		// Bucle for normal con índice
		for(int i = 0; i < listaSocios.size(); i++) {
		    Document socio = listaSocios.get(i);
		    
		    System.out.println("Nombre: " + socio.get("Nombre"));
		    System.out.println("Edad: " + socio.get("Edad"));
		    System.out.println("Cuota pagada: " + socio.get("Cuota_pagada"));
		    System.out.println("ID socio: " + socio.get("Id_socio"));
		    
		    // Obtener documento contacto
		    Document contacto = (Document) socio.get("contacto");
		    System.out.println("Telefono: " + contacto.get("telefono"));
		    System.out.println("Tipo telefono: " + contacto.get("tipo"));
		    
		    // Obtener lista de actividades
		    System.out.println("Actividades: " + socio.get("actividades"));
		    
		    System.out.println("\n");
		}
		
		// Cerrar conexión
		conexion.close();
	}
}
