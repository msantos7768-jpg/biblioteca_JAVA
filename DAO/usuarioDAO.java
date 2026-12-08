package biblioteca.DAO;
import biblioteca.model.estudante;
import biblioteca.connection.conexaoBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class usuarioDAO {

    public void cadastrarUsuario(estudante estudante) throws ClassNotFoundException, SQLException{
        Connection con = conexaoBD.getCon();
        PreparedStatement comando = con.prepareStatement("insert into  usuario (nome, email, curso, matricula) values (?,?,?,?)");
        comando.setString(1, estudante.getNome());
        comando.setString(2,estudante.getEmail());
        comando.setString(3, estudante.getCurso());
        comando.setInt(4, estudante.getMatricula());
        comando.execute();
        con.close();
    }

    public void deletar(estudante estudante) throws ClassNotFoundException, SQLException{
        Connection con = conexaoBD.getCon();
        PreparedStatement comando = con.prepareStatement("delete from estudante where id = ?");
        comando.setInt(1, estudante.getId());
        comando.execute();
        con.close();
    }

    public void atualizar (estudante estudante) throws ClassNotFoundException, SQLException{
        Connection connection = conexaoBD.getCon();
        PreparedStatement comando = connection.prepareStatement("update estudante set nome = ?, email = ?, curso = ?");
        comando.setString(1, estudante.getNome());
        comando.setString(2, estudante.getEmail());
        comando.setString(3, estudante.getCurso());
    }
    public estudante consultarUsuariobyId(estudante estudante)
            throws SQLException {
        try {
            Connection con = conexaoBD.getCon();
            PreparedStatement comando = con.prepareStatement("select * from estudante where id =?");
            comando.setInt(1, estudante.getId());
            ResultSet rs = comando.executeQuery();
            estudante est = new estudante();
            if (rs.next()) {
                est.setId(rs.getInt("id"));
                est.setNome(rs.getString("nome"));
                est.setEmail(rs.getString("email"));
                est.setCurso(rs.getString("curso"));
                est.setMatricula(rs.getInt("matricula"));
                return est;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new SQLException("Erro capturado " + e.getMessage());
        }
    }
}

