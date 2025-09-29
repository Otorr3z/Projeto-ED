package model.estrutura;

public class ListaLogCircular {
    private No<String> ultimo = null;
    private int tamanho = 0;
    private final int MAX_ELEMENTS;
    private boolean bloqueado = false;

    public ListaLogCircular(int max) {
        this.MAX_ELEMENTS = max;
    }

    public void adicionarLog(String log) {
        if (bloqueado) {
            System.out.println("Adição bloqueada durante a impressão.");
            return;
        }

        No<String> novo = new No<>(log);

        if (ultimo == null) {
            novo.setProximo(novo);
            novo.setAnterior(novo);
            ultimo = novo;
            tamanho = 1;
        } else if (tamanho < MAX_ELEMENTS) {
            No<String> primeiro = ultimo.getProximo();
            novo.setAnterior(ultimo);
            novo.setProximo(primeiro);
            ultimo.setProximo(novo);
            primeiro.setAnterior(novo);
            ultimo = novo;
            tamanho++;
        } else {
            No<String> substituir = ultimo.getProximo(); // mais antigo
            substituir.setValor(log);
            ultimo = substituir; // move o ponteiro
        }
    }

    public void imprimirLogsInvertido() {
        if (ultimo == null) {
            System.out.println("[Nenhum log para mostrar]");
            return;
        }

        bloqueado = true;

        System.out.println("=== Últimos logs (mais recentes primeiro) ===");
        No<String> atual = ultimo;
        for (int i = 0; i < tamanho; i++) {
            System.out.println("- " + atual.getValor());
            atual = atual.getAnterior();
        }

        bloqueado = false;
    }

    // Getter para teste externo de bloqueio (opcional)
    public boolean isBloqueado() {
        return bloqueado;
    }

    public int getTamanho() {
        return tamanho;
    }
}
