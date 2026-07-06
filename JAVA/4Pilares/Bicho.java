public abstract class Bicho {
    private String nome;
    private int nivelDeFome;
    private int nivelFelicidade;
    private int nivelDeCansaco;
    private int nivelVontadeBanheiro;
    private int nivelSujeira;
    private int idade;

    public Bicho(String nome) {
        setNome(nome);
        this.nivelDeFome = 50;
        this.nivelFelicidade = 50;
        this.nivelDeCansaco = 0;
        this.nivelVontadeBanheiro = 0;
        this.nivelSujeira = 0;
        this.idade = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNivelDeFome() {
        return nivelDeFome;
    }

    public int getNivelFelicidade() {
        return nivelFelicidade;
    }

    public int getNivelDeCansaco() {
        return nivelDeCansaco;
    }

    public int getNivelVontadeBanheiro() {
        return nivelVontadeBanheiro;
    }

    public int getNivelSujeira() {
        return nivelSujeira;
    }

    public int getIdade() {
        return idade;
    }

    public final void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do bicho não pode ser vazio.");
        }

        this.nome = nome.trim();
    }

    public void alimentar() {
        alterarFome(-10);
        alterarVontadeBanheiro(20);
        System.out.println(nome + " foi alimentado. O nível de fome diminuiu.");
    }

    public void brincar() {
        alterarFelicidade(10);
        alterarCansaco(10);
        alterarSujeira(15);
        System.out.println(nome + " brincou e ficou mais feliz.");
    }

    public void descansar() {
        alterarCansaco(-15);
        System.out.println(nome + " descansou e está menos cansado.");
    }

    public void descansar(int horas) {
        if (horas <= 0) {
            System.out.println("Quantidade de horas inválida.");
            return;
        }

        if (horas >= 8) {
            nivelDeCansaco = 0;
            System.out.println(nome + " descansou por " + horas + " horas e está totalmente descansado.");
        } else {
            alterarCansaco(-(horas * 12));
            System.out.println(nome + " descansou por " + horas + " horas.");
        }
    }

    public void irAoBanheiro() {
        alterarVontadeBanheiro(-30);
        System.out.println(nome + " foi ao banheiro e se aliviou.");
    }

    public void limpar() {
        alterarSujeira(-40);
        System.out.println(nome + " foi limpo e está cheiroso.");
    }

    public void verificarStatus() {
        System.out.println("\n=== Status de " + nome + " ===");
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Fome: " + nivelDeFome + "/100");
        System.out.println("Felicidade: " + nivelFelicidade + "/100");
        System.out.println("Cansaço: " + nivelDeCansaco + "/100");
        System.out.println("Banheiro: " + nivelVontadeBanheiro + "/100");
        System.out.println("Sujeira: " + nivelSujeira + "/100\n");
    }

    public boolean verificarDerrota() {
        if (nivelDeFome >= 100) {
            System.out.println("\n" + nome + " morreu de fome! Você perdeu!");
            return true;
        }

        if (nivelDeCansaco >= 100) {
            System.out.println("\n" + nome + " morreu de cansaço! Você perdeu!");
            return true;
        }

        if (nivelFelicidade <= 0) {
            System.out.println("\n" + nome + " morreu de tristeza! Você perdeu!");
            return true;
        }

        if (nivelVontadeBanheiro >= 100) {
            System.out.println("\n" + nome + " não aguentou e fez cocô no chão! Você perdeu!");
            return true;
        }

        if (nivelSujeira >= 100) {
            System.out.println("\n" + nome + " ficou doente de tão sujo! Você perdeu!");
            return true;
        }

        return false;
    }

    public void passarTempo() {
        alterarFome(3);
        alterarFelicidade(-3);
        alterarCansaco(10);
        alterarVontadeBanheiro(2);
        alterarSujeira(1);
        idade++;
    }

    protected void alterarFome(int valor) {
        nivelDeFome = limitarEntre0e100(nivelDeFome + valor);
    }

    protected void alterarFelicidade(int valor) {
        nivelFelicidade = limitarEntre0e100(nivelFelicidade + valor);
    }

    protected void alterarCansaco(int valor) {
        nivelDeCansaco = limitarEntre0e100(nivelDeCansaco + valor);
    }

    protected void alterarVontadeBanheiro(int valor) {
        nivelVontadeBanheiro = limitarEntre0e100(nivelVontadeBanheiro + valor);
    }

    protected void alterarSujeira(int valor) {
        nivelSujeira = limitarEntre0e100(nivelSujeira + valor);
    }

    private int limitarEntre0e100(int valor) {
        return Math.max(0, Math.min(100, valor));
    }

    public abstract String emitirSom();

    public abstract void habilidadeEspecial();

    public void interagir() {
        System.out.println(nome + " diz: " + emitirSom());
    }
}
