package table;

public class Multa {
    private int id;
    private String emprestimold;
    private int valor;
    private int diasAtraso;
    private boolean quitada;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getEmprestimold() {
        return emprestimold;
    }
    public void setEmprestimold(String emprestimold) {
        this.emprestimold = emprestimold;
    }
    public int getValor() {
        return valor;
    }
    public void setValor(int valor) {
        this.valor = valor;
    }
    public int getDiasAtraso() {
        return diasAtraso;
    }
    public void setDiasAtraso(int diasAtraso) {
        this.diasAtraso = diasAtraso;
    }
    public boolean isQuitada() {
        return quitada;
    }
    public void setQuitada(boolean quitada) {
        this.quitada = quitada;
    }
}
