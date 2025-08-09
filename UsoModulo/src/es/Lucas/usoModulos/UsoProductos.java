package es.Lucas.usoModulos;

import es.Lucas.producto.Producto;

public class UsoProductos {

	public static void main(String[] args) {
		Producto producto1 = new Producto();
		producto1.setPrecio(230000);	
		System.out.println(producto1.getDescuento());
	
	}

}
