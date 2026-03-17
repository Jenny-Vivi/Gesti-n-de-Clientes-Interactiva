package com.ecodeup.mvc;

import com.ecodeup.controller.ClienteController;
import com.ecodeup.model.Cliente;
import com.ecodeup.view.ClienteView;
import java.util.Scanner;

public class MvcDemo {

	public static void main(String[] args) {
		//objeto vista, y modelo creado con el metodo estatico
		Cliente modelo= llenarDatosCliente();
		ClienteView vista= new ClienteView();
		
		//se crea un objetocontrolador y se le pasa el modelo y la vista
		ClienteController controlador=new ClienteController(modelo, vista);
		
		//se muestra los datos del Cliente
		controlador.actualizarVista();
		
		//se actualiza un cliente y se muestra de nuevo los datos
		controlador.setNombre("Xavier");
		controlador.actualizarVista();
	}
	//metodo estatico que retorna el cliente con sus datos
	private static Cliente llenarDatosCliente() {
		Scanner leer=new Scanner(System.in);
		
		
		Cliente cliente=new Cliente();
		cliente.setId(1);
		cliente.setNombre("Karina");
		cliente.setApellido("Carchi");
		System.out.println("Ingrese Id: ");
		int id=leer.nextInt();
		cliente.setId(id);
		System.out.println("Ingrese nombre: ");
		String nom=leer.next();
		cliente.setNombre(nom);
		System.out.println("Ingrese Apellido: ");
		String apell=leer.next();
		cliente.setApellido(apell);
		return cliente;
	}
}
