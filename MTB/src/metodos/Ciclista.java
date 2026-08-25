package metodos;

import java.util.ArrayList;

import padres.Recorrido;

public class Ciclista {
	private int velociPromedio;              
	private ArrayList<Recorrido> recorridos;
	
	public Ciclista(int velociPromedio,ArrayList<Recorrido> recorridos) {
		this.recorridos = recorridos;
		this.velociPromedio = velociPromedio;
	}
	
	public double puntosCiclista() {
		double puntos = 0;
		for(Recorrido p: recorridos) {
			puntos =+ p.getPuntos();
		}
		
		return puntos;
	}
	
	public double tiempoRecorrido() {
		double tiempo = 0;
		for(Recorrido p: recorridos) {
			tiempo =+ p.tiempoEstimado();
		}
		
		return tiempo;
	}

	public ArrayList<Recorrido> getRecorridos() {
		return recorridos;
	}

	public void setRecorridos(ArrayList<Recorrido> recorridos) {
		this.recorridos = recorridos;
	}

	public int getVelociPromedio() {
		return velociPromedio;
	}

	public void setVelociPromedio(int velociPromedio) {
		this.velociPromedio = velociPromedio;
	}
}
