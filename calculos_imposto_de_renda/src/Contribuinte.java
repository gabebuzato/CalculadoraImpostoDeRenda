import java.text.Normalizer;

public class Contribuinte {
    private String nome;
    private int idade;
    private double salario;
    private int numeroDependentes;
    private int isDeficiente;
    private int isPrevidencia;
    private double valorPrevidencia;
    private double valorTributo;

    public Contribuinte() {}

    public Contribuinte(String nome, int idade, double salario, int numeroDependentes, double valorPrevidencia, int isDeficiente, int isPrevidencia) {
        this.nome = nome;
        this.idade = idade;
        this.salario = salario;
        this.numeroDependentes = numeroDependentes;
        this.valorPrevidencia = valorPrevidencia;
        this.isDeficiente = isDeficiente;
        this.isPrevidencia = isPrevidencia;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }
    public int getNumeroDependentes() {
        return numeroDependentes;
    }
    public void setNumeroDependentes(int numeroDependentes) {
        this.numeroDependentes = numeroDependentes;
    }
    public void setValorPrevidencia(double valorPrevidencia) {
        this.valorPrevidencia = valorPrevidencia;
    }
    public double getValorPrevidencia() {
        return valorPrevidencia;
    }
    public void setIsDeficiente(int isDeficiente) {
        this.isDeficiente = isDeficiente;
    }
    public int getIsDeficiente() {
        return isDeficiente;
    }
    public void setIsPrevidencia(int isPrevidencia) {
        this.isPrevidencia = isPrevidencia;
    }
    public int getIsPrevidencia() {
        return isPrevidencia;
    }
    public void setValorTributo(double valorTributo) {
        this.valorTributo = valorTributo;
    }
    public double getValorTributo() {
        return valorTributo;
    }
}