package br.com.documento.historico;

import java.util.ArrayList;
import java.util.List;

import br.com.documento.model.MementoDocumento;

public class HistoricoDocumento {

    private List<MementoDocumento> historico;

    public HistoricoDocumento() {
        historico = new ArrayList<>();
    }

    public void adicionarMemento(
            MementoDocumento memento
    ) {
        historico.add(memento);
    }

    public MementoDocumento recuperarMemento(
            int indice
    ) {

        if (indice >= 0 && indice < historico.size()) {
            return historico.get(indice);
        }

        return null;
    }
}