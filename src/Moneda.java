public class Moneda {

    int idMoneda = 0;
    String codMoneda = null;

    public Moneda() {
    }

    public Moneda(int idMoneda, String codMoneda) {
        this.idMoneda = idMoneda;
        this.codMoneda = codMoneda;
    }

    public int getIdMoneda() {
        return idMoneda;
    }

    public void setIdMoneda(int idMoneda) {
        this.idMoneda = idMoneda;
    }

    public String getCodMoneda() {
        return codMoneda;
    }

    public void setCodMoneda(String codMoneda) {
        this.codMoneda = codMoneda;
    }
}
