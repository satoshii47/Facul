import java.util.Scanner;

/**
 * Sistema para gerenciamento de temperaturas semanais.
 * Permite inserir, visualizar, calcular média e identificar extremos de temperatura.
 */

public class Temperatura {

    // Vetor estático para armazenar as temperaturas dos 7 dias (índices 0 a 6)
    static double[] temperatura = new double[7];

    // Scanner global para ler a entrada do usuário em qualquer método
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        int opcao;

        // Loop do-while garante que o menu seja exibido pelo menos uma vez
        do {
            exibirMenu();
            opcao = scanner.nextInt(); // Lê a escolha do usuário

            // Estrutura de decisão para chamar o método correspondente à opção
            switch (opcao) {
                case 1:
                    inserirTemp();
                    break;
                case 2:
                    mostrarTemp();
                    break;
                case 3:
                    mediaTemp();
                    break;
                case 4:
                    menormaiorTemp();
                    break;
                case 5:
                    System.out.println("Encerrando o sistema. Obrigado por usar!");
                    break;
                default:
                    // Tratamento para caso o usuário digite um número fora de 1 a 5
                    System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println(); // Pula uma linha para organizar a visualização
        }   while (opcao != 5); // O programa continua rodando enquanto a opção não for 5 (Sair)
    }

    /**
     * Exibe as opções do menu no console.
     */
    public static void exibirMenu() {
        System.out.println("====Sistema de temperaturas====");
        System.out.println("1 - Inserir temperaturas");
        System.out.println("2 - Mostrar todas as temperaturas");
        System.out.println("3 - Calcular e exibir media semanal");
        System.out.println("4 - Indicar dia mais quente e frio");
        System.out.println("5 - Sair");
        System.out.print("Escolha uma opção(1 a 5): ");
    }

    /**
     * Solicita ao usuário que digite a temperatura para cada dia da semana.
     * Inclui validação para garantir que os valores estejam entre -20 e 50 graus.
     */
    public static void inserirTemp() {
        // Loop percorre todo o vetor (de 0 a 6)
        for (int i = 0; i < temperatura.length; i++) {

            boolean valorValido = false;

            // Loop de validação: repete a pergunta para o MESMO dia até o usuário digitar um valor válido
            while (!valorValido) {
                System.out.println("Informe a temperatura no dia " + nomeDoDia(i) + ": ");
                double temp = scanner.nextDouble();

                // Regra de negócio: Aceita apenas temperaturas realistas (-20 a 50)
                if (temp >= -20 && temp <= 50) {
                    temperatura[i] = temp; // Armazena no vetor
                    valorValido = true;    // Sai do while e vai para o próximo dia (for)
                } else {
                    System.out.println("Erro: Temperatura deve estar entre -20 e 50 graus!");
                }
            }
        }
    }

    /**
     * Lista todas as temperaturas armazenadas com seus respectivos dias.
     */
    public static void mostrarTemp() {
        System.out.println("====Temperaturas registradas====");
        for (int i = 0; i < temperatura.length; i++){
            // Usa nomeDoDia(i) para converter o índice numérico em texto (ex: 0 -> Domingo)
            System.out.println(nomeDoDia(i) + ": " + temperatura[i] + " graus");
        }
    }

    /**
     * Orquestra o cálculo e a exibição da média.
     */
    public static void mediaTemp() {
        double media = calcularMedia();
        System.out.println("====Temperatura media semanal====");
        System.out.println("A média semanal foi: "+ media + " graus");
    }

    /**
     * Calcula a soma de todas as temperaturas no vetor.
     * @return soma total (double)
     */
    public static double calcularTotal(){
        double soma = 0;
        // "For-each": percorre cada valor dentro do vetor 'temperatura'
        for (double temp : temperatura) {
            soma += temp;
        }
        return soma;
    }

    /**
     * Calcula a média aritmética.
     * @return média (double)
     */
    public static double calcularMedia() {
        // Reutiliza o método calcularTotal para evitar repetição de código
        return calcularTotal() / temperatura.length;
    }

    /**
     * Identifica e exibe o dia com a maior e a menor temperatura.
     */
    public static void menormaiorTemp() {
        System.out.println("====Dia mais quente e frio====");

        int indiceMaior = 0;
        int indiceMenor = 0;

        // Inicializa as variáveis com o primeiro valor do vetor para ter uma base de comparação
        double maior = temperatura[0];
        double menor = temperatura[0];

        // Começa o loop do índice 1, pois o 0 já foi usado na inicialização acima
        for (int i = 1; i < temperatura.length; i++) {
            // Verifica se encontrou uma nova temperatura maior
            if (temperatura[i] > maior) {
                maior = temperatura[i];
                indiceMaior = i; // Guarda a posição (dia)
            }
            // Verifica se encontrou uma nova temperatura menor
            if (temperatura[i] < menor) {
                menor = temperatura[i];
                indiceMenor = i; // Guarda a posição (dia)
            }
        }
        System.out.println("O dia mais quente foi " + nomeDoDia(indiceMaior) + ": "+ maior+ " graus");
        System.out.println("O dia mais frio foi " + nomeDoDia(indiceMenor) + ": "+ menor+ " graus");
    }

    /**
     * Método auxiliar que converte o índice do vetor em nome do dia da semana.
     * @param dia índice do dia (0 a 6)
     * @return String com o nome do dia
     */
    public static String nomeDoDia(int dia) {
        String[] dias = {"Domingo", "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado"};
        return dias[dia]; // Retorna a string correspondente ao índice
    }
}