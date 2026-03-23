package ejeArrayList.eje01;
public class Coche {

   
    private String modelo;
    private int distanciaTotal;
    private int distanciaParcial;
    private boolean motor;          
    private int velocidad;
    private int velocidadMax;

   
    Coche(String modelo, int velocidadMax) {
        this.modelo = modelo;
        this.velocidadMax = velocidadMax;
        this.distanciaTotal = 0;
        this.distanciaParcial = 0;
        this.motor = false;
        this.velocidad = 0;
    }

   
    public boolean arrancar() {
        if (motor) {
            infoError("El coche ya está arrancado");
            return false;
        }
        motor = true;
        return true;
    }

   
    public boolean parar() {
        if (!motor) {
            infoError("El coche ya está parado");
            return false;
        }
        motor = false;
        velocidad = 0;
        distanciaParcial = 0;
        return true;
    }

  
    public boolean acelera(int cantidad) {
        if (!motor) {
            infoError("No se puede acelerar con el coche parado");
            return false;
        }

        if (velocidad + cantidad > velocidadMax) {
            infoError("No se puede superar la velocidad máxima");
            return false;
        }

        velocidad += cantidad;
        return true;
    }

  
    public boolean frena(int cantidad) {
        if (!motor) {
            infoError("No se puede frenar con el coche parado");
            return false;
        }

        if (velocidad == 0) {
            infoError("No se puede frenar si la velocidad es 0");
            return false;
        }

        velocidad -= cantidad;
        if (velocidad < 0)
            velocidad = 0;

        return true;
    }

   
    public boolean recorre() {
        if (!motor) {
            infoError("No se puede recorrer con el coche parado");
            return false;
        }

        distanciaParcial += velocidad;
        distanciaTotal += velocidad;
        return true;
    }

    
    public String info() {
        String estado = motor ? "Arrancado" : "Parado";

        return "Modelo: " + modelo +
               "\nEstado: " + estado +
               "\nVelocidad: " + velocidad + " km/h" +
               "\nKm Parciales: " + distanciaParcial +
               "\nKm Totales: " + distanciaTotal;
    }

   
    public int getKilometros() {
        return distanciaParcial;
    }
    
    public String getModelo() {
    	return modelo;
    }

    
    private void infoError(String mensaje) {
        System.err.println("ERROR: " + mensaje);
    }

}
