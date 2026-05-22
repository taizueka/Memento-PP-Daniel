package br.com.documento.main;

import br.com.documento.historico.HistoricoDocumento;
import br.com.documento.model.Documento;

public class Main {

    public static void main(String[] args) {

        HistoricoDocumento historico =
                new HistoricoDocumento();

        Documento documento = new Documento(
                "Relatório",
                "Conteúdo inicial do documento.",
                "Carlos",
                "Versão 1"
        );

        System.out.println("ESTADO INICIAL");
        documento.exibirDocumento();

        historico.adicionarMemento(
                documento.salvar()
        );

        documento.alterarConteudo(
                "Conteúdo alterado após revisão.",
                "Versão 2"
        );

        historico.adicionarMemento(
                documento.salvar()
        );

        documento.alterarConteudo(
                "Conteúdo final com mudanças importantes.",
                "Versão 3"
        );

        System.out.println("ESTADO ATUAL");
        documento.exibirDocumento();

        System.out.println(
                "RESTAURANDO PARA VERSÃO 2"
        );

        documento.restaurar(
                historico.recuperarMemento(1)
        );

        documento.exibirDocumento();

        System.out.println(
                "RESTAURANDO PARA VERSÃO 1"
        );

        documento.restaurar(
                historico.recuperarMemento(0)
        );

        documento.exibirDocumento();
    }
}