public class Estudante {

    private String nomeCompleto;
    private int idade;
    private double[] avaliacoes = new double[4];
    private double media;
    private double presenca;

    public Estudante() {}

    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public double[] getAvaliacoes() { return avaliacoes; }
    public void definirAvaliacoes(double[] valores) {
        this.avaliacoes = valores;
        recalcularMedia();
    }

    public double getMedia() { return media; }

    public double getPresenca() { return presenca; }
    public void setPresenca(double presenca) { this.presenca = presenca; }

    private void recalcularMedia() {
        double soma = 0;
        for (double n : avaliacoes) soma += n;
        media = soma / avaliacoes.length;
    }

    public String situacao() {
        if (presenca < 50) return "Reprovado (Frequência baixa)";
        if (media >= 6) return "Aprovado";
        if (media >= 5) return "Prova Final";
        return "Reprovado (Nota insuficiente)";
    }

    public void imprimirBoletim() {
        System.out.println("\n--- BOLETIM ---");
        System.out.println("Nome: " + nomeCompleto);
        System.out.println("Idade: " + idade);
        System.out.print("Avaliações: ");
        for (double n : avaliacoes) System.out.print(n + " ");
        System.out.println("\nMédia: " + media);
        System.out.println("Frequência: " + presenca + "%");
        System.out.println("Situação: " + situacao());
    }
}