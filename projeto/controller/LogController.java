package controller;

import model.estrutura.ListaLogCircular;

public class LogController {
    private ListaLogCircular logLista;

    public LogController(int maxLogs) {
        this.logLista = new ListaLogCircular(maxLogs);
    }

    public void novoLog(String log) {
        logLista.adicionarLog(log);
    }

    public void imprimirLogs() {
        logLista.imprimirLogsInvertido();
    }
}
