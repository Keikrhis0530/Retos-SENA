package Modelo;

public class CuerpoDeAgua extends ObjetoGeografico {
    
    private String tipoCuerpo;
    private String tipoAgua;
    private double irca;

    public CuerpoDeAgua(int id, String nombre, String municipio, String tipoCuerpo, String tipoAgua, double irca) {
        super(id, nombre, municipio);
        this.tipoCuerpo = tipoCuerpo;
        this.tipoAgua = tipoAgua;
        this.irca = irca;
    }


    public String getTipoCuerpo() {
        return tipoCuerpo;
    }

    public void setTipoCuerpo(String tipoCuerpo) {
        this.tipoCuerpo = tipoCuerpo;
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
        
        if (irca > 80 && irca <= 100) {
            return "INVIABLE SANITARIAMENTE";
        } else if (irca > 35 && irca <= 80) {
            return "ALTO";
        } else if (irca > 14 && irca <= 35) {
            return "MEDIO";
        } else if (irca > 5 && irca <= 14) {
            return "BAJO";
        } else if (irca >= 0 && irca <= 5) {
            return "SIN RIESGO";
        } else {
            return "IRCA FUERA DEL ALCANCE";
        }
    }
}
