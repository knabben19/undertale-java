import java.util.*;

public class UndertaleAdvanced {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    static int playerHP = 30;
    static int genocidioCount = 0;
    static int misericordiaCount = 0;

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("        UNDERTALE - JAVA");
        System.out.println("=================================\n");

        List<Monstro> monstros = new ArrayList<>();

        monstros.add(new Monstro("Froggit", 12, "medroso"));
        monstros.add(new Monstro("Loox", 18, "agressivo"));
        monstros.add(new Monstro("Whimsun", 8, "medroso"));
        monstros.add(new Monstro("Knightmare", 25, "estrategico"));

        for (Monstro m : monstros) {
            if (playerHP <= 0) break;
            batalha(m);
        }

        finalJogo();
    }

    static void batalha(Monstro monstro) {
        System.out.println("\nUm " + monstro.nome + " apareceu!");
        monstro.dialogoInicial();

        while (playerHP > 0 && monstro.hp > 0 && !monstro.poupado) {

            mostrarStatus(monstro);
            menu(monstro);

            if (monstro.hp > 0 && !monstro.poupado) {
                monstro.acaoMonstro();
            }
        }

        if (monstro.poupado) misericordiaCount++;
        if (monstro.hp <= 0) genocidioCount++;
    }

    static void mostrarStatus(Monstro m) {
        System.out.println("\n----------------------");
        System.out.println("Seu HP: " + playerHP);
        System.out.println(m.nome + " HP: " + m.hp);
        System.out.println("----------------------");
    }

    static void menu(Monstro m) {
        System.out.println("1 - Lutar");
        System.out.println("2 - Agir");
        System.out.println("3 - Poupar");

        int escolha = scanner.nextInt();

        switch (escolha) {
            case 1:
                int dano = random.nextInt(6) + 3;
                System.out.println("Você atacou causando " + dano + " de dano!");
                m.hp -= dano;
                m.furia++;
                break;

            case 2:
                m.dialogoAgir();
                break;

            case 3:
                if (m.podePoupar()) {
                    System.out.println(m.nome + " foi poupado!");
                    m.poupado = true;
                } else {
                    System.out.println(m.nome + " ainda não está pronto para ser poupado!");
                }
                break;

            default:
                System.out.println("Escolha inválida.");
        }
    }

    static void finalJogo() {
        System.out.println("\n=================================");

        if (playerHP <= 0) {
            System.out.println("Você morreu...");
        } else if (genocidioCount > misericordiaCount) {
            System.out.println("Você escolheu o caminho da violência.");
            System.out.println("Final: ROTA GENOCIDA.");
        } else if (misericordiaCount > genocidioCount) {
            System.out.println("Você mostrou compaixão.");
            System.out.println("Final: ROTA PACIFISTA.");
        } else {
            System.out.println("Você trilhou um caminho indefinido.");
            System.out.println("Final: ROTA NEUTRA.");
        }

        System.out.println("=================================");
    }

    // ==============================
    // CLASSE MONSTRO (IA + DIÁLOGO)
    // ==============================

    static class Monstro {

        String nome;
        int hp;
        String personalidade;
        boolean poupado = false;
        int furia = 0;
        int confianca = 0;

        Monstro(String nome, int hp, String personalidade) {
            this.nome = nome;
            this.hp = hp;
            this.personalidade = personalidade;
        }

        void dialogoInicial() {
            switch (personalidade) {
                case "medroso":
                    System.out.println(nome + ": E-eu não queria lutar...");
                    break;
                case "agressivo":
                    System.out.println(nome + ": Vou te destruir humano!");
                    break;
                case "estrategico":
                    System.out.println(nome + ": Interessante... vamos analisar você.");
                    break;
            }
        }

        void dialogoAgir() {
            switch (personalidade) {
                case "medroso":
                    System.out.println("Você conforta " + nome + ".");
                    confianca++;
                    break;

                case "agressivo":
                    System.out.println("Você encara firmemente " + nome + ".");
                    confianca++;
                    break;

                case "estrategico":
                    System.out.println("Você conversa logicamente com " + nome + ".");
                    confianca += 2;
                    break;
            }
        }

        boolean podePoupar() {
            return confianca >= 2 && furia < 3;
        }

        void acaoMonstro() {
            int dano;

            switch (personalidade) {

                case "medroso":
                    dano = random.nextInt(4) + 1;
                    System.out.println(nome + " ataca hesitante causando " + dano + " de dano.");
                    break;

                case "agressivo":
                    dano = random.nextInt(6) + 3;
                    System.out.println(nome + " ataca violentamente causando " + dano + " de dano!");
                    break;

                case "estrategico":
                    if (furia >= 2) {
                        dano = random.nextInt(8) + 4;
                        System.out.println(nome + " analisa seus movimentos e ataca criticamente causando " + dano + " de dano!");
                    } else {
                        dano = random.nextInt(5) + 2;
                        System.out.println(nome + " testa sua defesa causando " + dano + " de dano.");
                    }
                    break;

                default:
                    dano = 2;
            }

            playerHP -= dano;
        }
    }
}
