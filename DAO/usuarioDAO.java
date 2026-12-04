package biblioteca.DAO;
import biblioteca.model.estudante;
import biblioteca.connection.conexaoBD;

import java.math.BigInteger;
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

        String sql = "SELECT * FROM usuario WHERE idusuario = ?";

        try (
                Connection con = conexaoBD.getCon();
                PreparedStatement comando = con.prepareStatement(sql)
        ) {
            comando.setInt(1, estudante.getId());

            try (ResultSet rs = comando.executeQuery()) {

                if (rs.next()) {
                    estudante est = new estudante(
                            rs.getInt("idusuario"),
                            rs.getString("nome"),
                            rs.getString("email"),
                            rs.getString("curso"),
                            rs.getInt("matricula")
                    );

                    return est;
                }
            }
        }

        return null;
    }

}

