package Model;

public class Filme {

    private String titulo;
    private String genero;
    private int duracao;
    private double preco;

    public Filme() {
        this.titulo = "Sem titulo";
        this.genero = "Sem genero";
        this.duracao = 0;
        this.preco = 0;
    }

    public Filme(String titulo, String genero, int duracao, double preco) {
        this.titulo = titulo;
        this.genero = genero;

        if (duracao > 0) {
            this.duracao = duracao;
        } else {
            this.duracao = 0;
        }

        if (preco >= 0) {
            this.preco = preco;
        } else {
            this.preco = 0;
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        if (duracao > 0) {
            this.duracao = duracao;
        } else {
            System.out.println("duracao invalida");
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("preco invalido");
        }
    }

    public void aplicarDesconto(double porcentagem) {
        preco = preco - (preco * porcentagem / 100);
    }

    public String verDuracao() {
        if (duracao < 90) {
            return "Curto";
        } else if (duracao <= 150) {
            return "Medio";
        } else {
            return "Longo";
        }
    }

    public String toString() {
        return "Titulo: " + titulo +
               "\nGenero: " + genero +
               "\nDuracao: " + duracao +
               "\nPreco: " + preco +
               "\nTipo: " + verDuracao();
    }
}