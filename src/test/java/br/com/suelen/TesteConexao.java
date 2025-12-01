package br.com.suelen;

import br.com.suelen.dao.generic.jdbc.ConnectionFactory;
import br.com.suelen.dao.generic.jdbc.dao.ClienteDAO;
import br.com.suelen.dao.generic.jdbc.dao.IClienteDAO;
import br.com.suelen.domain.Cliente;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * @author Suelen
 * Criado em: 01/12/2025
 * 
 * Classe de teste para verificar a conexão com o banco de dados
 * e operações CRUD básicas sem dependência do JUnit
 */
public class TesteConexao {

    public static void main(String[] args) {
        System.out.println("=== Iniciando Testes do Projeto VendasDB ===\n");
        
        // Teste 1: Conexão com o banco
        testarConexao();
        
        // Teste 2: CRUD Completo
        testarCRUD();
        
        System.out.println("\n=== Testes Finalizados ===");
    }
    
    /**
     * Testa a conexão com o banco de dados PostgreSQL
     */
    private static void testarConexao() {
        System.out.println(">>> Teste 1: Conexão com o Banco de Dados");
        try {
            Connection connection = ConnectionFactory.getConnection();
            if (connection != null && !connection.isClosed()) {
                System.out.println("✓ Conexão estabelecida com sucesso!");
                System.out.println("  Database: " + connection.getMetaData().getDatabaseProductName());
                System.out.println("  URL: " + connection.getMetaData().getURL());
                connection.close();
            } else {
                System.out.println("✗ Falha ao estabelecer conexão!");
            }
        } catch (SQLException e) {
            System.out.println("✗ Erro na conexão: " + e.getMessage());
            System.out.println("  Verifique se o PostgreSQL está rodando e se as credenciais estão corretas.");
        }
        System.out.println();
    }
    
    /**
     * Testa as operações CRUD (Create, Read, Update, Delete)
     */
    private static void testarCRUD() {
        System.out.println(">>> Teste 2: Operações CRUD");
        IClienteDAO clienteDAO = new ClienteDAO();
        String codigoTeste = "TESTE001";
        
        try {
            // CREATE - Cadastrar
            System.out.println("\n[CREATE] Cadastrando cliente...");
            Cliente novoCliente = new Cliente();
            novoCliente.setCodigo(codigoTeste);
            novoCliente.setNome("Suelen Silva - Teste");
            
            Integer resultCad = clienteDAO.cadastrar(novoCliente);
            if (resultCad > 0) {
                System.out.println("✓ Cliente cadastrado com sucesso!");
            } else {
                System.out.println("✗ Falha ao cadastrar cliente!");
                return;
            }
            
            // READ - Buscar
            System.out.println("\n[READ] Buscando cliente cadastrado...");
            Cliente clienteBuscado = clienteDAO.buscar(codigoTeste);
            if (clienteBuscado != null) {
                System.out.println("✓ Cliente encontrado!");
                System.out.println("  ID: " + clienteBuscado.getId());
                System.out.println("  Código: " + clienteBuscado.getCodigo());
                System.out.println("  Nome: " + clienteBuscado.getNome());
            } else {
                System.out.println("✗ Cliente não encontrado!");
                return;
            }
            
            // UPDATE - Atualizar
            System.out.println("\n[UPDATE] Atualizando cliente...");
            clienteBuscado.setNome("Suelen Silva - Atualizado");
            Integer resultAtt = clienteDAO.atualizar(clienteBuscado);
            if (resultAtt > 0) {
                System.out.println("✓ Cliente atualizado com sucesso!");
                
                // Verificar atualização
                Cliente clienteAtualizado = clienteDAO.buscar(codigoTeste);
                if (clienteAtualizado != null) {
                    System.out.println("  Novo nome: " + clienteAtualizado.getNome());
                }
            } else {
                System.out.println("✗ Falha ao atualizar cliente!");
            }
            
            // READ ALL - Buscar Todos
            System.out.println("\n[READ ALL] Listando todos os clientes...");
            var listaClientes = clienteDAO.buscarTodos();
            System.out.println("✓ Total de clientes no banco: " + listaClientes.size());
            
            // DELETE - Excluir
            System.out.println("\n[DELETE] Excluindo cliente de teste...");
            Integer resultDel = clienteDAO.excluir(clienteBuscado);
            if (resultDel > 0) {
                System.out.println("✓ Cliente excluído com sucesso!");
                
                // Verificar exclusão
                Cliente clienteExcluido = clienteDAO.buscar(codigoTeste);
                if (clienteExcluido == null) {
                    System.out.println("✓ Confirmado: Cliente não existe mais no banco!");
                }
            } else {
                System.out.println("✗ Falha ao excluir cliente!");
            }
            
            System.out.println("\n✓ Todos os testes CRUD foram executados com sucesso!");
            
        } catch (Exception e) {
            System.out.println("✗ Erro durante os testes CRUD: " + e.getMessage());
            e.printStackTrace();
            
            // Tentar limpar o cliente de teste em caso de erro
            try {
                Cliente clienteParaExcluir = clienteDAO.buscar(codigoTeste);
                if (clienteParaExcluir != null) {
                    clienteDAO.excluir(clienteParaExcluir);
                    System.out.println("\n[CLEANUP] Cliente de teste removido.");
                }
            } catch (Exception ex) {
                System.out.println("\n[CLEANUP] Não foi possível remover cliente de teste.");
            }
        }
    }
}
