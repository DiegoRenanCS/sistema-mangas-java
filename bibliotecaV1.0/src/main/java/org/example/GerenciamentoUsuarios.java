package org.example;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class GerenciamentoUsuarios {
    private List<Usuario> usuarios;
    private int proximoId = 1;

    public GerenciamentoUsuarios() {
        this.usuarios = new ArrayList<>();
    }

    public void criarUsuario(String nome, String cpf, String email, String senha) {
        Usuario novoUsuario = new Usuario(proximoId, nome, cpf, email, senha);
        this.usuarios.add(novoUsuario);
        System.out.println("-> Usuário '" + nome + "' cadastrado com sucesso com o ID " + proximoId + ".");
        proximoId++;
    }
    public void deletarUsuario(int id) {
        boolean removeu = this.usuarios.removeIf(usuario -> usuario.getId() == id);

        if (removeu == true) {
            System.out.println("-> Usuário com ID " + id + " foi removido com sucesso.");
        }
        else {
            System.err.println("Erro: Usuário com ID " + id + " não encontrado.");
        }
    }
    public void listarUsuarios() {
        System.out.println("\n--- Listando Todos os Usuários ---");
        if (this.usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            for (Usuario usuario : this.usuarios) {
                System.out.println(usuario);
            }
        }
    }
}

