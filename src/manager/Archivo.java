package manager;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;

public class Archivo implements Serializable {

    private File archivo;
    private int ID;
    private int cant_regisros;
    private ArrayList<Campos> campos = new ArrayList();
    private static final long SerialVersionUID = 777L;
    private LinkedList AvailList = new LinkedList();
    //private String nombre;

    public Archivo() {
    } // Fin Constructor Archivo

    public Archivo(File archivo, int ID) {
        this.archivo = archivo;
        this.ID = ID;
        cant_regisros = 0;
    } // Fin Constructor Archivo

    public int getID() {
        return ID;
    } // Fin Get ID;

    public void setID(int ID) {
        this.ID = ID;
    } // Fin Set ID;

    public File getArchivo() {
        return archivo;
    } // Fin Get Archivo

    public void setArchivo(File archivo) {
        this.archivo = archivo;
    } // Fin Set Archivo

    public ArrayList<Campos> getCampos() {
        return campos;
    } // Fin Get Campos

    public void setCampos(ArrayList<Campos> campos) {
        this.campos = campos;
    } // Fin Set Campos

    public void addCampo(Campos ca) {
        this.campos.add(ca);
    } // Fin Set Campo

    public void RemoveCampo(Campos ca) {
        this.campos.remove(ca);
    } // Fin Remove Campo

    public void setAvailList(LinkedList AvailList) {
        this.AvailList = AvailList;
    } // Fin Set AvailList

    public LinkedList getAvailList() {
        return AvailList;
    } // Fin Get AvailList

    public int getCant_Registros() {
        return cant_regisros;
    } // Fin Get Cant Registros

    public void setCant_Registros(boolean incrementa) {
        if (incrementa) {
            this.cant_regisros++;
        } else {
            this.cant_regisros--;
        } // Fin If
    } // Fin Set Cant Registros  
}
