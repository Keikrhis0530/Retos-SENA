package Reto2;

public class CuerpoDeAgua extends ObjetoGeografico {
    
    private String tipoCuerpoAgua;
    private String tipoAgua;
    private double irca;
    
    public CuerpoDeAgua(int id, String nombre, String municipio, String tipoCuerpoAgua, String tipoAgua, double irca) {
        super(id, nombre, municipio);
        this.tipoCuerpoAgua = tipoCuerpoAgua;
        this.tipoAgua = tipoAgua;
        this.irca = irca;
    }

    public String getTipoCuerpoAgua() {
        return tipoCuerpoAgua;
    }

    public void setTipoCuerpoAgua(String tipoCuerpoAgua) {
        this.tipoCuerpoAgua = tipoCuerpoAgua;
    }

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        this.tipoAgua = tipoAgua;
    }

    public double getIrca() {
        return irca;
    }

    public void setIrca(double irca) {
        this.irca = irca;
    }
    
    
    
    public String nivel() {
        
        if (irca > 80) {
            return "INVIABLE SANITARIAMENTE";
        } else if (irca > 35) {
            return "ALTO";
        } else if (irca > 14) {
            return "MEDIO";
        } else if (irca > 5) {
            return "BAJO";
        } else {
            return "SIN RIESGO";
        }
    }
    
}
