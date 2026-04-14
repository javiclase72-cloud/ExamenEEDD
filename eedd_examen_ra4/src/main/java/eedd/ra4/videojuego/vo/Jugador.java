package eedd.ra4.videojuego.vo;

/**
 *
 * Jugador: Clase de persistencia que representa un Jugador.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 03 marzo 2026
 * 
 * 
 */
public class Jugador extends Personaje {
    /**
	 * 
	 */
	private static final int danio = 20;
	/**
	 * 
	 */
	private static final int vida_inicial = 100;
	public int experiencia;

    public void ganarExperiencia(int puntos) {
        experiencia += puntos;
        if (experiencia > vida_inicial) {
            nivel++;
            experiencia = 0;
        }
    }
    
    public void ataqueEspecial(Personaje objetivo) {
        int danio = nivel * danio;
        objetivo.vida -= danio;
    }
}
