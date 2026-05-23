package br.com.fideles.dao;

import br.com.fideles.domain.Cliente;

import javax.swing.*;
import java.util.Collection;

/**
 * @matheusfideles-stack
 */
public class App {

    private static IClienteDAO clienteDAO;

    // MELHORIA: mensagem do menu centralizada para não duplicar texto
    private static final String MENU =
            "Digite uma opção:\n" +
                    "1 - Cadastrar cliente\n" +
                    "2 - Consultar cliente\n" +
                    "3 - Excluir cliente\n" +
                    "4 - Alterar cliente\n" +
                    "5 - Listar todos\n" +   // MELHORIA: nova opção
                    "6 - Sair";

    public static void main(String[] args) {
        clienteDAO = new ClienteMapDAO();

        String opcao = JOptionPane.showInputDialog(null, MENU, "Menu", JOptionPane.INFORMATION_MESSAGE);

        // BUG CORRIGIDO: loop agora exibe o menu correto (não "opção inválida") a cada iteração
        while (opcao != null) {
            if (!isOpcaoValida(opcao)) {
                JOptionPane.showMessageDialog(null, "Opção inválida! Tente novamente.", "Erro", JOptionPane.ERROR_MESSAGE);
            } else if (isOpcaoSair(opcao)) {
                sair();
            } else if ("1".equals(opcao)) {
                cadastrar();
            } else if ("2".equals(opcao)) {
                consultar();
            } else if ("3".equals(opcao)) {
                excluir();       // BUG CORRIGIDO: opção 3 estava sem implementação
            } else if ("4".equals(opcao)) {
                alterar();       // BUG CORRIGIDO: opção 4 estava sem implementação
            } else if ("5".equals(opcao)) {
                listarTodos();   // MELHORIA: nova funcionalidade
            }

            opcao = JOptionPane.showInputDialog(null, MENU, "Menu", JOptionPane.INFORMATION_MESSAGE);
        }

        // Usuário fechou a janela com o X
        sair();
    }

    // -------------------------------------------------------------------------
    // CADASTRAR
    // -------------------------------------------------------------------------
    private static void cadastrar() {
        String dados = JOptionPane.showInputDialog(null,
                "Digite os dados separados por vírgula:\nNome, CPF, Telefone, Endereço, Número, Cidade, Estado",
                "Cadastrar", JOptionPane.INFORMATION_MESSAGE);

        if (dados == null || dados.trim().isEmpty()) return;

        // MELHORIA: validação do número de campos antes de tentar acessar o array
        String[] campos = dados.split(",");
        if (campos.length < 7) {
            JOptionPane.showMessageDialog(null,
                    "Preencha todos os 7 campos separados por vírgula.",
                    "Erro de Cadastro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Cliente cliente = new Cliente(
                    campos[0], campos[1], campos[2],
                    campos[3], campos[4], campos[5], campos[6]
            );
            boolean cadastrado = clienteDAO.cadastrar(cliente);
            if (cadastrado) {
                JOptionPane.showMessageDialog(null,
                        "Cliente cadastrado com sucesso!\n" + cliente,
                        "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                        "CPF já cadastrado. Operação cancelada.",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            // MELHORIA: trata erro de conversão de CPF/telefone/número
            JOptionPane.showMessageDialog(null,
                    "Erro: CPF, Telefone e Número devem conter apenas dígitos.\n" + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // -------------------------------------------------------------------------
    // CONSULTAR
    // -------------------------------------------------------------------------
    private static void consultar() {
        String cpfStr = JOptionPane.showInputDialog(null, "Digite o CPF:", "Consultar", JOptionPane.INFORMATION_MESSAGE);
        if (cpfStr == null || cpfStr.trim().isEmpty()) return;

        try {
            Cliente cliente = clienteDAO.consultar(Long.parseLong(cpfStr.trim()));
            // BUG CORRIGIDO: não chama .toString() quando cliente é null
            if (cliente != null) {
                JOptionPane.showMessageDialog(null,
                        "Cliente encontrado:\n" + cliente,
                        "Consulta", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                        "Nenhum cliente encontrado com o CPF: " + cpfStr,
                        "Não encontrado", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "CPF inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // -------------------------------------------------------------------------
    // EXCLUIR  (BUG CORRIGIDO: faltava implementação)
    // -------------------------------------------------------------------------
    private static void excluir() {
        String cpfStr = JOptionPane.showInputDialog(null, "Digite o CPF do cliente a excluir:", "Excluir", JOptionPane.INFORMATION_MESSAGE);
        if (cpfStr == null || cpfStr.trim().isEmpty()) return;

        try {
            long cpf = Long.parseLong(cpfStr.trim());
            Cliente cliente = clienteDAO.consultar(cpf);

            if (cliente == null) {
                JOptionPane.showMessageDialog(null,
                        "CPF não encontrado.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // MELHORIA: pede confirmação antes de excluir
            int confirma = JOptionPane.showConfirmDialog(null,
                    "Confirma a exclusão do cliente?\n" + cliente,
                    "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);

            if (confirma == JOptionPane.YES_OPTION) {
                clienteDAO.excluir(cpf);
                JOptionPane.showMessageDialog(null,
                        "Cliente excluído com sucesso.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "CPF inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // -------------------------------------------------------------------------
    // ALTERAR  (BUG CORRIGIDO: faltava implementação)
    // -------------------------------------------------------------------------
    private static void alterar() {
        String cpfStr = JOptionPane.showInputDialog(null, "Digite o CPF do cliente a alterar:", "Alterar", JOptionPane.INFORMATION_MESSAGE);
        if (cpfStr == null || cpfStr.trim().isEmpty()) return;

        try {
            long cpf = Long.parseLong(cpfStr.trim());
            Cliente clienteExistente = clienteDAO.consultar(cpf);

            if (clienteExistente == null) {
                JOptionPane.showMessageDialog(null,
                        "CPF não encontrado.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String dados = JOptionPane.showInputDialog(null,
                    "Cliente atual:\n" + clienteExistente +
                            "\n\nDigite os novos dados (CPF não pode ser alterado):\nNome, CPF, Telefone, Endereço, Número, Cidade, Estado",
                    "Alterar", JOptionPane.INFORMATION_MESSAGE);

            if (dados == null || dados.trim().isEmpty()) return;

            String[] campos = dados.split(",");
            if (campos.length < 7) {
                JOptionPane.showMessageDialog(null,
                        "Preencha todos os 7 campos.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Cliente clienteAtualizado = new Cliente(
                    campos[0], campos[1], campos[2],
                    campos[3], campos[4], campos[5], campos[6]
            );
            clienteDAO.alterar(clienteAtualizado);
            JOptionPane.showMessageDialog(null,
                    "Cliente alterado com sucesso!\n" + clienteDAO.consultar(cpf),
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro: verifique CPF, Telefone e Número.\n" + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // -------------------------------------------------------------------------
    // LISTAR TODOS  (MELHORIA: funcionalidade nova)
    // -------------------------------------------------------------------------
    private static void listarTodos() {
        Collection<Cliente> clientes = clienteDAO.buscarTodos();
        if (clientes.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Nenhum cliente cadastrado.", "Lista", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("Total: " + clientes.size() + " cliente(s)\n\n");
        for (Cliente c : clientes) {
            sb.append(c.toString()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Lista de Clientes", JOptionPane.INFORMATION_MESSAGE);
    }

    // -------------------------------------------------------------------------
    // Utilitários
    // -------------------------------------------------------------------------

    // BUG CORRIGIDO: métodos estavam declarados fora da classe
    private static boolean isOpcaoValida(String opcao) {
        return "1".equals(opcao) || "2".equals(opcao) || "3".equals(opcao)
                || "4".equals(opcao) || "5".equals(opcao) || "6".equals(opcao);
    }

    private static boolean isOpcaoSair(String opcao) {
        return "6".equals(opcao);
    }

    private static void sair() {
        JOptionPane.showMessageDialog(null, "Até logo!", "Sair", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}
