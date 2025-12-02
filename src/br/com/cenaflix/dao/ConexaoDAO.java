package br.com.cenaflix.dao; // Informa que esta classe pertence ao pacote 'dao'

import java.sql.Connection;     // Para representar a conexão
import java.sql.DriverManager;  // Para gerenciar a conexão
import java.sql.SQLException;     // Para tratar erros de SQL
import javax.swing.JOptionPane; // Para mostrar pop-ups de erro

/**
 * Classe responsável por gerenciar a conexão com o banco de dados.
 * Utiliza o padrão Data Access Object (DAO) para centralizar a conexão.
 */
public class ConexaoDAO {

    /**
     * Método que estabelece e retorna uma conexão com o banco de dados 'ATIVIDADE1'.
     *
     * @return Um objeto Connection se a conexão for bem-sucedida, ou null se falhar.
     */
    public Connection getConexao() {

        // Tenta carregar o driver JDBC do MySQL.
        // Se o .jar (mysql-connector-j) não estiver na biblioteca, vai falhar aqui.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
        } catch (ClassNotFoundException e) {
            // Se o driver não for encontrado, exibe um erro e encerra.
            JOptionPane.showMessageDialog(null, "Erro: Driver MySQL não encontrado!\nVerifique se o 'mysql-connector-j.jar' está nas Bibliotecas.");
            e.printStackTrace();
            return null;
        }

        // Tenta se conectar ao banco de dados
        try {
            // 1. A URL da conexão (protocolo:banco://servidor:porta/nome_do_banco)
            String url = "jdbc:mysql://localhost:3306/ATIVIDADE1";

            // 2. O usuário do banco (padrão é 'root')
            String user = "root";

            // 3. A SENHA que você criou na instalação do MySQL
            String pass = "Maequeridas2!"; // <-- MUDE ESTA LINHA!

            // Tenta estabelecer a conexão e a retorna
            Connection conn = DriverManager.getConnection(url, user, pass);
            return conn;

        } catch (SQLException e) {
            // Se a conexão falhar (senha errada, banco 'ATIVIDADE1' não existe, etc.)
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados!\n" + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}