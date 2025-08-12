//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // Metodo que da Bom dia!;
    // funcao sem retorno - VOID
    public static void darBomDia() {
        System.out.println("Bom dia!");
    }


    static void subtrair(int num1, int num2) {
        System.out.println(num1 - num2);
    }

    // funcao com retorno
    public static int somar(int num1, int num2) {
        int resultado = num1 + num2;
        return resultado;
    }


    // funcao com parametro
    // recebe um nome
    public static void saudar(String nome) {
        System.out.println("Bom dia! " + nome);
    }


    public static int mostrarDobro(int numero) {
        int resultado = numero * 2;
        System.out.println(resultado);


        public static void main (String[]args){

            // Public static RETORNO NOME (PARAMETROS)
            // {CODIGO DA FUNCAO}
//        darBomDia();
//        saudar("Will");

            mostrarMensagem();

        }

        public static void mostrarMensagem () {
            System.out.println("bem vindo ao programa");

        }


        public static int mostrarDobro ( int numero){
            int resultado = numero * 2;
            System.out.println(resultado);

        }
    }

}


