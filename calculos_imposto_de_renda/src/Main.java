import java.util.Scanner;

void main(String[] args) {
    Scanner input = new Scanner(System.in);

    Contribuinte contribuinte = new Contribuinte();

    System.out.println("======== Bem vindo à calculadora de imposto de renda progressivo ========");
    System.out.println("Digite o seu nome:");
    contribuinte.setNome(input.nextLine());
    System.out.println("Digite a sua idade");
    contribuinte.setIdade(input.nextInt());
    System.out.println("Digite o seu salário bruto mensal: ");
    contribuinte.setSalario(input.nextDouble());
    System.out.println("Digite o número de dependentes: ");
    contribuinte.setNumeroDependentes(input.nextInt());
    System.out.println("Possui deficiência?");
    System.out.println("1 - Sim");
    System.out.println("2 - Não");
    contribuinte.setIsDeficiente(input.nextInt());
    System.out.println("Contruibui com a previdência privada?");
    System.out.println("1 - Sim");
    System.out.println("2 - Não");
    contribuinte.setIsPrevidencia(input.nextInt());



    if(contribuinte.getNome().isBlank()){
        System.out.println("Digite o seu nome corretamente");
        return;
    } else if (contribuinte.getIdade() <= 0) {
        System.out.println("Digite uma idade válida");
        return;
    } else if (contribuinte.getSalario() <= 0) {
        System.out.println("O salário bruto mensal deve ser maior que zero");
        return;
    } else if (contribuinte.getNumeroDependentes() < 0) {
        System.out.println("Digite um número de dependentes válido");
        return;
    } switch (contribuinte.getIsDeficiente()) {
        case 1:
            break;
        case 2:
            break;
        default:
            System.out.println("digite uma opção válida ao informar se possui deficiência");
            return;
    } switch (contribuinte.getIsPrevidencia()) {
        case 1:
            System.out.println("Valor mensal da previdência privada ");
            contribuinte.setValorPrevidencia(input.nextDouble());
            break;
        case 2:
            break;
        default:
            System.out.println("digite uma opção válida ao informar se contribui para a previdência privada");
            return;
    }



    if (contribuinte.getIsPrevidencia() == 1) {
        contribuinte.setSalario(contribuinte.getSalario() - contribuinte.getValorPrevidencia());
    }
    if (contribuinte.getIsDeficiente() == 1) {
        contribuinte.setSalario(contribuinte.getSalario() - 500.00);
    }
    if (contribuinte.getNumeroDependentes() > 0) {
        contribuinte.setSalario(contribuinte.getSalario() - (contribuinte.getNumeroDependentes() * 250));
    }
    if (contribuinte.getSalario() < 0) {
        contribuinte.setSalario(0);
    } else if (contribuinte.getSalario() <= 2500) {
        contribuinte.setValorTributo(0);
    } else if (contribuinte.getSalario() <= 5000.00){
        contribuinte.setValorTributo(0.10);
    } else if (contribuinte.getSalario() <= 8000.00) {
        contribuinte.setValorTributo(0.20);
    } else if (contribuinte.getSalario() > 8000.00) {
        contribuinte.setValorTributo(0.275);
    }

    System.out.println("Nome do contribuinte: " + contribuinte.getNome());
    System.out.println("Renda tributável: " + contribuinte.getSalario());
    System.out.println("Alíquota aplicada: " + contribuinte.getValorTributo() + "%");
    System.out.println("Valor do imposto: " + contribuinte.getSalario() * contribuinte.getValorTributo() + "R$");
    if (contribuinte.getSalario() <= 2500.00) {
        System.out.println("Situação: isento");
    } else System.out.println("Situação: Tributado");
}