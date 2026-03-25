package table;

public class Reserva {
    private int id;
    private String usuariold;
    private String isbnLivro;
    private String dataReserva;
    private boolean status;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getUsuariold() {
        return usuariold;
    }
    public void setUsuariold(String usuariold) {
        this.usuariold = usuariold;
    }
    public String getIsbnLivro() {
        return isbnLivro;
    }
    public void setIsbnLivro(String isbnLivro) {
        this.isbnLivro = isbnLivro;
    }
    public String getDataReserva() {
        return dataReserva;
    }
    public void setDataReserva(String dataReserva) {
        this.dataReserva = dataReserva;
    }
    public boolean isStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }

    
}
