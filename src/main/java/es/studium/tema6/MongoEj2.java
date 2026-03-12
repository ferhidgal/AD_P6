package es.studium.tema6;

import org.bson.Document;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import static com.mongodb.client.model.Filters.*;

import java.util.ArrayList;
import java.util.List;

public class MongoEj2
{
	public static void main(String[] args)
	{
		// Conexión con MongoDB
		MongoClient conexion = MongoClients.create("mongodb://localhost:27017");
		
		// Base de datos
		MongoDatabase database = conexion.getDatabase("Gimnasio");
		
		// Colección socios
		MongoCollection<Document> socios = database.getCollection("socios");
		
		// Listar todos los socios
		System.out.println("LISTADO COMPLETO DE SOCIOS\n");
		FindIterable<Document> busquedaTotal = socios.find();
		
		// Convertir FindIterable a lista para usar for con índice
		List<Document> listaTotal = new ArrayList<>();
		busquedaTotal.into(listaTotal);
		
		for(int i = 0; i < listaTotal.size(); i++)
		{
			Document socio = listaTotal.get(i);
			mostrarSocio(socio);
		}
		
		// Listar socios con cuota no paga y < 30 años.	
		System.out.println("\nSOCIOS CON CUOTA NO PAGADA Y EDAD MENOR A 30\n");
		FindIterable<Document> busquedaCondicion = socios.find(
				and(
						eq("Cuota_pagada", false),
						lt("Edad", 30)
				   )
				);
		
		// Convertir FindIterable a lista para usar for con índice.
		List<Document> listaCondicion = new ArrayList<>();
		busquedaCondicion.into(listaCondicion);
		
		for(int i = 0; i < listaCondicion.size(); i++)
		{
			Document socio = listaCondicion.get(i);
			mostrarSocio(socio);
		}
		
		// Listar socios con contacto tipo fijo.
		System.out.println("\nSOCIOS CON TELEFONO FIJO\n");
		FindIterable<Document> busquedaTelefono = socios.find(
				eq("contacto.tipo", "fijo")
				);
		
		// Convertir FindIterable a lista para usar for con índice
		List<Document> listaTelefono = new ArrayList<>();
		busquedaTelefono.into(listaTelefono);
		
		for(int i = 0; i < listaTelefono.size(); i++)
		{
			Document socio = listaTelefono.get(i);
			mostrarSocio(socio);
		}
		
		// Cerrar conexión
		conexion.close();
	}
	
	// Método para mostrar los campos del socio
	public static void mostrarSocio(Document socio)
	{
		System.out.println("Nombre: " + socio.get("Nombre"));
		System.out.println("Edad: " + socio.get("Edad"));
		System.out.println("Cuota pagada: " + socio.get("Cuota_pagada"));
		System.out.println("ID socio: " + socio.get("Id_socio"));
		
		// Documento embebido contacto
		Document contacto = (Document) socio.get("contacto");
		System.out.println("Telefono: " + contacto.get("telefono"));
		System.out.println("Tipo telefono: " + contacto.get("tipo"));
		
		// Lista actividades
		System.out.println("Actividades: " + socio.get("actividades"));
		
		System.out.println("\n");
	}
}