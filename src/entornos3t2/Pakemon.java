/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entornos3t2;

/**
 *Esta clase representa un pakemon
 * 
 * @author Jose Luis López Soto
 * @version 1.0
 * @see <a href="https://github.com/PacoIESJM/ExamDistancia.git ">Repositorio de Paco</a>
 */
public class Pakemon {
    
    /**
     * Nombre del jugador, se pide al crear el juego
     */
    private String nombreJugador;
    
    /**
     * Indica si se ha pasado el juego o aún no
     */
    private boolean juegoPasado; 
    
    /**
     * Indica los pakemon que tiene el jugador en su poder
     */
    private int pakemonCapturados;
    
    /**
     * Número de pokeballs disponibles para capturar pakemons
     */
    private int pakeballs; //

    /**
     * Método de la clase
     * @param nombreIn Nombre
     */
    public Pakemon(String nombreIn) {
        if (nombreIn.equals("")) {
            this.nombreJugador = "Vago/a";
        } else {
            this.nombreJugador = nombreIn;
        }
        this.juegoPasado = false;
        this.pakemonCapturados = 0;
    }

    /**
     * Método que sirve para capturar pakemons
     * @param nombrePakemon Nombre del pakemon
     * @return Devuelve si lo hs conseguido atrapar o no
     */
    public boolean capturarPakemon(String nombrePakemon) {
        if (this.pakeballs == 0) {
            System.out.println("No se puede capturar");
            return false;
        } else if (nombrePakemon.equals("Mew")) {
            System.out.println("Casi imposible, majo");
            return false;
        } else {
            System.out.println("¡Capturado!");
            this.pakeballs--;
            return true;
        }
    }
    
    /**
     * Método que sirve para coger una pokeball y sumarla a tu inventario
     */
    public void cogerPakeball() {
        this.pakeballs++;
        System.out.println("Se ha encontrado una Pakeball");
    }
    
    /**
     * Método que sirve para decir l clave final
     * @param claveFin Clave final
     * @return Devuelve si has acertado o no
     */
    public String decirClaveFinal(int claveFin) {
        if (claveFin == 1223424345) {
            return "¡Has ganado!";
        } else {
            return "¡Chicos, hay que estudiar más!";
        }
    }
    
    /**
     * Método que devuelve el nombre del jugador
     * @return Nombre del jugador
     */
    public String getNombreJugador() {
        return nombreJugador;
    }
    
    /**
     * Método que modifica el nombre del jugador
     * @param nombreJugador Nombre del jugador
     */
    public void setNombreJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
    }
    
    /**
     * Método que verifica que te hayas pasado el juego
     * @return El juego ha sido pasado o no
     */
    public boolean isJuegoPasado() {
        return juegoPasado;
    }
    
    /**
     * Método que modifica si te has pasado el juego
     * @param juegoPasado Te has pasado el juego o no
     */
    public void setJuegoPasado(boolean juegoPasado) {
        this.juegoPasado = juegoPasado;
    }
    
    /**
     * Método que devuelve el número de pakemon capturado
     * @return Número de capturas
     */
    public int getPakemonCapturados() {
        return pakemonCapturados;
    }
    
    /**
     * Método que modifica el número de pokamon capturados
     * @param pakemonCapturados Número de pokamons
     */
    public void setPakemonCapturados(int pakemonCapturados) {
        this.pakemonCapturados = pakemonCapturados;
    }
    
    /**
     * Método que devuelve el número de pokeballs
     * @return Número de pokeballs
     */
    public int getPakeballs() {
        return pakeballs;
    }
    
    /**
     * Método que modifica el número de pokeballs
     * @param pakeballs Cantidad de pokeballs
     */
    public void setPakeballs(int pakeballs) {
        this.pakeballs = pakeballs;
    }

}
