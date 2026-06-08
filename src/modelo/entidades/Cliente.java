package modelo.entidades;

import java.io.Serializable;
//gbv
/**
 *
 * @author IS2: Norberto Díaz-Díaz
 */
public interface Cliente extends Serializable {
    
    public String getDNI();
    public String getNombre();
    public String getDireccion();
    public String getTipo();
    
    public void setDNI(String dni);
    public void setNombre(String nombre);
    public void setDireccion(String direccion);
    public void setTipo(String tipo);
}
