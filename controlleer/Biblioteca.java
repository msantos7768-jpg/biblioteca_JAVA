package biblioteca.controlleer;
import biblioteca.biblioteca.exception.LivroIndisponívelException;
import biblioteca.biblioteca.exception.LivroNaoEmprestadoException;
import biblioteca.model.Emprestimo;
import biblioteca.model.Livro;
import biblioteca.model.Usuario;
import biblioteca.model.estudante;
import biblioteca.DAO.usuarioDAO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

///
public class Biblioteca {

    private ArrayList<Livro>livros;
    private ArrayList<Usuario>usuarios;
    private ArrayList<Emprestimo>emprestimos;
    private int proximoIdLivro = 1;
    private int proximoIdUsuario = 1;

    public Biblioteca() {
        this.livros = new ArrayList<Livro>();
        this.usuarios = new ArrayList<Usuario>();
        this.emprestimos = new ArrayList<Emprestimo>();
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void cadastrarLivro(String titulo, String autor){
        Livro livro = new Livro(proximoIdLivro, titulo, autor);
        livros.add(livro);

        proximoIdLivro ++;
    }

    public void listarLivros(){ //implementar a listagem de livros
        for (int i = 0; i < livros.size(); i++){
            System.out.println("ID: " + livros.get(i).getId() + "\nLivro: " + livros.get(i).getTitulo() +
                    "\nAutor: " + livros.get(i).getAutor() + "\n----------\n");
        }
    }


    public void cadastrarUsuario(String nome, String email, String curso, int matricula){
        estudante est = null;
           for (int i = 0; i < usuarios.size(); i++) {
                if (usuarios.get(i).getEmail().equals(email)) {
                    System.out.println("E-mail já existente");
                    //break;
                }
            }
            est = new estudante(proximoIdUsuario, nome, email, curso, matricula);
            usuarios.add(est);

            proximoIdUsuario++;
    }

    public void listarUsuarios(){
        for (int i = 0; i < usuarios.size(); i++){
            System.out.println("ID do usuário: " + usuarios.get(i).getId() + "\nNome: " + usuarios.get(i).getNome()
                    + "\nE-mail: " + usuarios.get(i).getEmail() + "\n----------\n");
        }
    }

    public Livro buscarLivroPorId(int Id){
        for (int i = 0; i < livros.size(); i++){
            if (Id == livros.get(i).getId()){
                System.out.println("Livro encontrado!");
                return livros.get(i);
            }
        }
        return null;

    }

    public Usuario buscarUsuarioPorId(int Id){
        for (int i = 0; i <usuarios.size(); i++){
            if (Id == usuarios.get(i).getId()){
                System.out.println("Usuário encontrado!");
                return usuarios.get(i);
            }
        }
        return null;
    }


    public void realizarEmprestimo(int idLivro, int idUsuario){
       Livro l = buscarLivroPorId(idLivro);
        Usuario us = buscarUsuarioPorId(idUsuario);
        if (l == null){
        }
        else if (us == null){
        }
        else if (l.isDisponibilidade()) {
            System.out.println("Realizando empréstimo...");
            LocalDate data = LocalDate.now();
            Emprestimo emprestimo = new Emprestimo(l,us, data);
            emprestimos.add(emprestimo);
            l.setDisponibilidade(false);
            System.out.println("Empréstimo realizado!");

        }
        else{
            throw new LivroIndisponívelException("Livro indisponível para empréstimo!");
        }
    }

    public void devolverLivro(int idUsuario, int idLivro)
            throws LivroNaoEmprestadoException {
        Livro livro = buscarLivroPorId(idLivro);
        if (livro == null) {
            throw new LivroNaoEmprestadoException(
                    "Livro não identificado."
            );
        }
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo emprestimo = emprestimos.get(i);

            if (emprestimo.getLivro().getId() == idLivro
                    && emprestimo.getUsuario().getId() == idUsuario
                    && emprestimo.isAtivo()) {

                livro.setDisponibilidade(true);
                emprestimo.setAtivo(false);

                System.out.println("Devolução realizada com sucesso!");
                return;
            }
        }
        throw new LivroNaoEmprestadoException(
                "Não foi encontrado empréstimo ativo desse livro para este usuário."
        );
    }
    public void consultarEmprestimos(){

        for (int i = 0; i <emprestimos.size(); i++){
            Emprestimo emprestimo = emprestimos.get(i);
            String status;
            if (emprestimo.isAtivo()){
                status = "Ativo";
            } else {
                status = "Devolvido";
            }

            System.out.println("Usuário: "+ emprestimo.getUsuario().getNome() + "\nID do Usuário: " + emprestimo.getUsuario().getId()
                    + "\nData do empréstimo: " + emprestimo.getDataEmprestimo() + "\nLivro: " + emprestimo.getLivro().getTitulo()
                    + "\nStatus de empréstimo: " + status + "\n");
        }
    }

    public void consultarEmprestimosPorIdUsuario(int idUsuario){
        for (int i = 0; i < emprestimos.size(); i++){
            Emprestimo emprestimo = emprestimos.get(i);
            String status;
            if (emprestimo.isAtivo()){
                status = "Ativo";
            } else {
                status = "Devolvido";
            }
            if (emprestimo.getUsuario().getId() == idUsuario){
                System.out.println("Usuário: "+ emprestimo.getUsuario().getNome() + "\nID do Usuário: " + emprestimo.getUsuario().getId()
                        + "\nData do empréstimo: " + emprestimo.getDataEmprestimo() + "\nLivro: " + emprestimo.getLivro().getTitulo()
                        + "\nStatus de empréstimo: " + status + "\n");
            }
            else {
                System.out.println("Usuário não identificado!");
            }
        }
    }

    public Emprestimo buscarEmprestimoAtivoPorLivro(int idLivro)
            throws LivroNaoEmprestadoException {

        for (int i = 0; i < emprestimos.size(); i++) {

            Emprestimo emprestimo = emprestimos.get(i);

            if (emprestimo.getLivro().getId() == idLivro
                    && emprestimo.isAtivo()) {

                return emprestimo;
            }
        }

        throw new LivroNaoEmprestadoException(
                "O livro não está em empréstimo."
        );
    }
    public Usuario tentativasUsuario(int idUsuario){
        int tentativas = 0;
        Usuario usuario = null;

        while (tentativas < 3 && usuario == null){
            usuario = buscarUsuarioPorId(idUsuario);
            if(usuario == null){
                tentativas++;

                if(tentativas < 3){
                    System.out.println("Usuário não encontrado. Tente novamente");
                }
            }
        }
        if(usuario == null){
            System.out.println("Número de tentativas atingido. Tente novamente!");
        }

        return  usuario;
    }

    public Livro tentativasLivro(int idLivro){
        int tentativas = 0;
        Livro livro = null;

        while (tentativas < 3 && livro == null){
            livro = buscarLivroPorId(idLivro);
            if(livro == null){
                tentativas++;

                if(tentativas <3){
                    System.out.println("Livro não encontrado. Tente novamente.");
                }
            }
        }
        if (livro == null){
            System.out.println("Número de tentativas atingido. Tente novamente!");
        }

        return livro;
    }

    public void livrosDisponiveis(){
        for (int i =0; i <livros.size();i++) {
            if (livros.get(i).isDisponibilidade()){
                System.out.println("ID do Livro: " + livros.get(i).getId()
                        +"\nNome do Livro: " + livros.get(i).getTitulo()+"\nAutor: "+livros.get(i).getAutor());
            }
        }
        }
    }
