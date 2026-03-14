public class AtualizacaoVariaveis {
    public static void main(String[] args) {

        String nome = "Guilherme";
        int idade = 18;
        float altura = 1.76f;
        boolean status = true;

        System.out.println("Valores iniciais:");
        System.out.println(nome);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(status);

        idade = 19;
        nome = "Guilherme Rocha";
        altura = 1.80f;
        status = false;

        System.out.println("Valores atualizados:");
        System.out.println(nome);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(status);
    }
}
