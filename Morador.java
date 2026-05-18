
public class Morador {
    public final int apartamento;
    public final String nome;
    public final String modelo;
    public final String cor;
    public final String placa;
    public Morador(int apartamento, String nome, String modelo, String cor, String placa) {
        this.apartamento = apartamento; this.nome = nome; this.modelo = modelo; this.cor = cor; this.placa = placa;
    }
    public int andar(){ return apartamento/100; }
    @Override public String toString(){ return apartamento+" - "+nome+" ("+modelo+", "+cor+", "+placa+")"; }
}
