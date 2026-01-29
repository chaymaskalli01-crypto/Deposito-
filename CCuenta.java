package cuentas;


/**
 * Clase que representa una cuenta bancaria.
 * Permite consultar saldo, ingresar y retirar dinero.
 */


public class CCuenta {

/** Nombre del titular de la cuenta */
    private String nombre;
    
/** Número de la cuenta bancaria */
    private String cuenta;
    
    /** Saldo disponible en la cuenta */
    private double saldo;
    
    /** Tipo de interés de la cuenta */
    private double tipoInteres; // sin acento

/**
 * Constructor vacío de la clase CCuenta.
 */
    public CCuenta()
    {
    }
/**
 * Constructor con parámetros de la cuenta.
 * @param nom Nombre del titular
 * @param cue Número de cuenta
 * @param sal Saldo inicial
 * @param tipo Tipo de interés
 */
    public CCuenta(String nom, String cue, double sal, double tipo)
{
    nombre = nom;
    cuenta = cue;
    saldo = sal;
    tipoInteres = tipo; // corregido
}
/**
 * Devuelve el saldo actual de la cuenta.
 * @return saldo actual
 */
    public double estado()
    {
        return saldo;
    }
/**
 * Ingresa una cantidad en la cuenta.
 * @param cantidad Cantidad a ingresar
 * @throws Exception si la cantidad es negativa
 */
    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }

/**
 * Retira una cantidad de la cuenta.
 * @param cantidad Cantidad a retirar
 * @throws Exception si la cantidad es negativa o no hay suficiente saldo
 */
    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }
    // Getters y Setters

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public String getCuenta() {
    return cuenta;
}

public void setCuenta(String cuenta) {
    this.cuenta = cuenta;
}

public double getSaldo() {
    return saldo;
}

public void setSaldo(double saldo) {
    this.saldo = saldo;
}

public double getTipoInteres() {
    return tipoInteres;
}

public void setTipoInteres(double tipoInteres) {
    this.tipoInteres = tipoInteres;
}

}
