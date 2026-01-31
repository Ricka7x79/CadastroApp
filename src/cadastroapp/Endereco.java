package cadastroapp;

public class Endereco {

    private int id;
    private String logradouro;
    private String numero;
    private String cidade;
    private String estado;

    
    public Endereco(String logradouro) {
        this.logradouro = logradouro;
        this.numero = "S/N";
        this.cidade = "";
        this.estado = "";
    }

    
    public Endereco(int id, String logradouro, String numero, String cidade, String estado) {
        this.id = id;
        this.logradouro = logradouro;
        this.numero = numero;
        this.cidade = cidade;
        this.estado = estado;
    }

    
    public int getId() { return id; }
    public String getLogradouro() { return logradouro; }
    public String getNumero() { return numero; }
    public String getCidade() { return cidade; }
    public String getEstado() { return estado; }

    
    public void setId(int id) { this.id = id; }
    public void setLogradouro(String logradouro) { this.logradouro = logradouro; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public void setEstado(String estado) { this.estado = estado; }

    
    @Override
    public String toString() {
        
        if (numero == null || numero.equals("S/N") || numero.isEmpty()) {
            return logradouro;
        }
        return logradouro + ", " + numero + " - " + cidade + "/" + estado;
    }
}