
import javax.swing.*;

public class PortariaView {
    public static void main(String[] args) {
        PortariaControle ctrl = new PortariaControle(53);
        while (true) {
            String op = JOptionPane.showInputDialog(
                "Portaria
1 Cadastrar
2 Consultar
3 Excluir
4 Listar por andar
5 Imprimir tabela
0 Sair");
            if (op==null || op.equals("0")) break;
            try {
                switch (op) {
                    case "1" -> {
                        int ap = Integer.parseInt(JOptionPane.showInputDialog("Apartamento (ex 101):"));
                        String nome = JOptionPane.showInputDialog("Nome:");
                        String modelo = JOptionPane.showInputDialog("Modelo:");
                        String cor = JOptionPane.showInputDialog("Cor:");
                        String placa = JOptionPane.showInputDialog("Placa:");
                        ctrl.cadastrar(new Morador(ap,nome,modelo,cor,placa));
                    }
                    case "2" -> {
                        int ap = Integer.parseInt(JOptionPane.showInputDialog("Apartamento:"));
                        Morador m = ctrl.consultar(ap);
                        JOptionPane.showMessageDialog(null, m==null?"Não encontrado":m.toString());
                    }
                    case "3" -> {
                        int ap = Integer.parseInt(JOptionPane.showInputDialog("Apartamento:"));
                        JOptionPane.showMessageDialog(null, ctrl.excluir(ap)?"Excluído":"Não encontrado");
                    }
                    case "4" -> {
                        int andar = Integer.parseInt(JOptionPane.showInputDialog("Andar (1..10):"));
                        var lista = ctrl.listarPorAndar(andar);
                        StringBuilder sb = new StringBuilder();
                        for (var x: lista) sb.append(x).append("
");
                        JOptionPane.showMessageDialog(null, lista.isEmpty()?"Vazio":sb.toString());
                    }
                    case "5" -> {
                        ctrl.imprimirTabela();
                        JOptionPane.showMessageDialog(null, "Tabela impressa no console.");
                    }
                }
            } catch (Exception e) { JOptionPane.showMessageDialog(null, "Erro: "+e.getMessage()); }
        }
    }
}
