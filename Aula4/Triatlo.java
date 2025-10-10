interface Corredor {
    void correr();
}

interface Nadador {
    void nadar();
}

interface Ciclista {
    void pedalar();
}

class Triatleta implements Corredor, Nadador, Ciclista {
    @Override
    public void correr() {
        System.out.println("O triatleta está correndo!");
    }

    @Override
    public void nadar() {
        System.out.println("O triatleta está nadando!");
    }

    @Override
    public void pedalar() {
        System.out.println("O triatleta está pedalando!");
    }
}

public class Triatlo {
    public static void main(String[] args) {
        Triatleta t = new Triatleta();
        t.correr();
        t.nadar();
        t.pedalar();
    }
}
