enum NivelAcesso {
    BASICO, INTERMEDIARIO, ADMIN
}

class Usuario {
    private String nome;
    private NivelAcesso nivel;

    public Usuario(String nome, NivelAcesso nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public void exibirMensagem() {
        switch (nivel) {
            case BASICO:
                System.out.println(nome + " tem acesso básico. Bem-vindo!");
                break;
            case INTERMEDIARIO:
                System.out.println(nome + " tem acesso intermediário. Acesso a mais funcionalidades.");
                break;
            case ADMIN:
                System.out.println(nome + " é administrador. Acesso total permitido!");
                break;
        }
    }
}

public class Nivel {
    public static void main(String[] args) {
        Usuario u1 = new Usuario("Pedro", NivelAcesso.BASICO);
        Usuario u2 = new Usuario("Taina", NivelAcesso.INTERMEDIARIO);
        Usuario u3 = new Usuario("Rafael", NivelAcesso.ADMIN);

        u1.exibirMensagem();
        u2.exibirMensagem();
        u3.exibirMensagem();
    }
}

