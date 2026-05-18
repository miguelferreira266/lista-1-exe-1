
import java.util.*;
import java.util.function.ToIntFunction;

public class PortariaControle {
    private final HashTableEncadeada<Integer, Morador> tabela;

    public PortariaControle(int capacidade) {
        ToIntFunction<Integer> hash = ap -> {
            int andar = ap / 100;
            int unidade = ap % 100;
            return andar * 31 + unidade;
        };
        this.tabela = new HashTableEncadeada<>(capacidade, hash);
    }

    public void cadastrar(Morador m) { tabela.put(m.apartamento, m); }
    public Morador consultar(int ap) { return tabela.get(ap); }
    public boolean excluir(int ap) { return tabela.remove(ap); }

    public java.util.List<Morador> listarPorAndar(int andar) {
        java.util.List<Morador> r = new java.util.ArrayList<>();
        tabela.forEachBucket((idx, entries) -> {
            for (var e: entries) if (e.getValue().andar()==andar) r.add(e.getValue());
        });
        return r;
    }

    public void imprimirTabela() {
        tabela.forEachBucket((i, ents) -> {
            System.out.print(i+": ");
            if (ents.isEmpty()) System.out.println("NULL");
            else {
                for (int k=0;k<ents.size();k++){
                    System.out.print(ents.get(k).getValue());
                    System.out.print(k==ents.size()-1?" | NULL":" -> ");
                }
                System.out.println();
            }
        });
    }
}
