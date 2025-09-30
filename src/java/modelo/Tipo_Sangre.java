/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.ResultSet;
import java.util.HashMap;

/**
 *
 * @author gmayl
 */
public class Tipo_Sangre extends Estudiante {
    private int id_puesto;
    private String Sangre;
    private Conexion cn;

    public Tipo_Sangre() {}
    public Tipo_Sangre(int id_puesto, String Sangre, int id, String carne, String nombres, String apellidos, String direccion, String telefono, String fecha_nacimiento, String tipo_sangre, String correo_electronico) {
        super(id, carne, nombres, apellidos, direccion, telefono, fecha_nacimiento, tipo_sangre, correo_electronico);
        this.id_puesto = id_puesto;
        this.Sangre = Sangre;
    }

    public int getId_puesto() {
        return id_puesto;
    }

    public void setId_puesto(int id_puesto) {
        this.id_puesto = id_puesto;
    }

    public String getSangre() {
        return Sangre;
    }

    public void setSangre(String Sangre) {
        this.Sangre = Sangre;
    }
    public HashMap id_sangre(){
        HashMap<String,String> drop=new HashMap();
        try{
            cn = new Conexion();
            String query="SELECT id_tipo_sangre as id,sangre FROM tipos_sangre;";
            cn.abrir_conexion();
            ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
            while (consulta.next()){
                drop.put (consulta.getString("id"), consulta.getString("puesto"));
            }
            cn.cerrar_conexion();
        
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }
        return drop;
    }
    @Override
    public void crear(){}
    
    
}
