package org.example;

import java.util.ArrayList;
import java.util.List;

public class GerenciamentoManga {
    private List<Manga> catalogoDeMangas;
    private int proximoId;

    public GerenciamentoManga(){
        this.catalogoDeMangas = new ArrayList<Manga>();
        carregarMangasIniciais();
    }
    private void carregarMangasIniciais(){
        System.out.println("Carregando catálogo inicial de mangás...");
        catalogoDeMangas.add(new Manga(1,"Naruto","Masashi Kishimoto","Um jovem ninja rejeitado, que carrega um demônio raposa dentro de si, luta incansavelmente para ganhar o respeito de sua vila e realizar seu sonho de se tornar o maior líder de todos, o Hokage.","Manga","Shonen/Acao","R$ 52,50"));
        catalogoDeMangas.add(new Manga(2,"One Piece","Eiichiro Oda","O jovem pirata Monkey D. Luffy, cujo corpo se estica como borracha, viaja pelos mares com sua tripulação em busca do tesouro supremo, o One Piece, para realizar seu sonho de se tornar o Rei dos Piratas.", "Manga", "Shonen/Aventura", "R$ 36,90"));
        catalogoDeMangas.add(new Manga(3,"Dragon Ball Z","Akira Toriyama","O guerreiro Saiyajin Goku e seus aliados defendem a Terra de ameaças intergalácticas cada vez mais poderosas, superando seus próprios limites em batalhas espetaculares.","","Shonen/Acao","R$ 32,50"));
        catalogoDeMangas.add(new Manga(4,"Atack On Titan","Hajime Isayama","Em um mundo onde a humanidade vive cercada por muralhas para se proteger de titãs devoradores de homens, um jovem jura exterminar todos eles após sua cidade ser destruída.","Manga","Seinen","R$ 42,50"));
        catalogoDeMangas.add(new Manga(5,"Alice in Boderland","Haro Aso","Um jovem e seus amigos são transportados para uma versão paralela e deserta de Tóquio, onde são forçados a participar de jogos sádicos e mortais para sobreviver.","Manga","Shonen","R$ 62,50"));
        catalogoDeMangas.add(new Manga(6,"Death Note", "Tsugumi Ohba & Takeshi Obata","Um estudante genial do ensino médio encontra um caderno sobrenatural que lhe permite matar qualquer pessoa apenas escrevendo seu nome, iniciando um jogo mortal de gato e rato com o melhor detetive do mundo, que tenta detê-lo a qualquer custo.", "Manga", "Shonen/Suspense/Psicológico", "R$ 34,90"));
        catalogoDeMangas.add(new Manga(7,"Berserk", "Kentaro Miura","Em um mundo medieval brutal e impiedoso, o espadachim amaldiçoado Guts, conhecido como o \"Espadachim Negro\", embarca em uma jornada sombria e violenta em busca de vingança contra seu antigo amigo e líder, que o traiu e se tornou um poderoso demônio.", "Manga", "Fantasia Sombria", "R$ 49,90"));
        catalogoDeMangas.add(new Manga(8,"Mo Dao Zu Shi","Mo Xiang Tong Xiu", "Um temido cultivador que trilhou um caminho demoníaco é ressuscitado anos após sua morte para resolver um mistério sobrenatural, forçando-o a confrontar seu trágico passado e as pessoas que o abandonaram.", "Manhua", "Danmei/Xianxia", "R$ 54,90"));
        catalogoDeMangas.add(new Manga(9,"Solo Leveling","Chugong", "Considerado o caçador mais fraco da humanidade, Sung Jinwoo recebe a habilidade única de \"upar\" de nível como em um jogo, iniciando uma jornada para se tornar o ser mais poderoso do mundo.", "Manhwa", "Shonen/Ação", "R$ 59,90"));
        catalogoDeMangas.add(new Manga(10,"Tower of God","Slave In Utero", "Um jovem chamado Bam entra em uma torre misteriosa que concede qualquer desejo, enfrentando testes mortais em cada andar, tudo para encontrar sua única amiga, Rachel, que o deixou para trás.", "Manhwa", "Shonen/Aventura", "R$ 59,90"));
        this.proximoId = catalogoDeMangas.size()+1;
    }
    public void adcionarManga(String nome, String autor, String descricao, String categoria, String genero, String preco){
        Manga novoManga = new Manga(proximoId, nome, autor, descricao, categoria, genero, preco);
        this.catalogoDeMangas.add(novoManga);
        System.out.println("-> Manga '" + nome + "' cadastrado com sucesso com o ID " + proximoId + ".");
        proximoId++;
    }
    public void removerManga(int id){
        boolean removeu = this.catalogoDeMangas.removeIf(manga -> manga.getId() == id);

        if (removeu == true) {
            System.out.println("-> Manga com ID " + id + " foi removido com sucesso.");
        }
        else {
            System.err.println("Erro: Manga com ID " + id + " não encontrado.");
        }
    }
    public List<Manga> getCatalogoDeMangas() {
        return this.catalogoDeMangas;
    }
    public void listarTodosOsMangas() {
        System.out.println("\n--- Catálogo Completo ---");
        for (Manga manga : this.catalogoDeMangas) {
            System.out.println(manga);
        }
    }
}
