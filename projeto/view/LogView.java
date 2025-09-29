package view;

import controller.LogController;

public class LogView {
    public static void main(String[] args) {
        LogController controller = new LogController(5);

        controller.novoLog("Erro 1: Falha de conexão");
        controller.novoLog("Erro 2: Timeout");
        controller.novoLog("Erro 3: Memória insuficiente");
        controller.novoLog("Erro 4: Arquivo não encontrado");
        controller.novoLog("Erro 5: Banco de dados inativo");

        controller.imprimirLogs();

        System.out.println("\n--- Adicionando mais logs ---\n");
        controller.novoLog("Erro 6: Serviço fora do ar");
        controller.novoLog("Erro 7: Falha ao carregar módulo");

        controller.imprimirLogs();
    }
}
