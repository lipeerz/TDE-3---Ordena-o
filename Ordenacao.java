public class Ordenacao {

    
    public static void bubbleSortFlag(int[] vetor) {
        int n = vetor.length;
        boolean trocou;
        int trocas = 0, iteracoes = 0;

        do {
            trocou = false;
            for (int i = 0; i < n - 1; i++) {
                iteracoes++;
                if (vetor[i] > vetor[i + 1]) {
                    int temp = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = temp;
                    trocou = true;
                    trocas++;
                }
            }
            n--;
        } while (trocou);

        System.out.println("Bubble Sort - Trocas: " + trocas + " | Iterações: " + iteracoes);
    }

  
    public static void selectionSort(int[] vetor) {
        int n = vetor.length;
        int trocas = 0, iteracoes = 0;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                iteracoes++;
                if (vetor[j] < vetor[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = vetor[i];
                vetor[i] = vetor[minIndex];
                vetor[minIndex] = temp;
                trocas++;
            }
        }

        System.out.println("Selection Sort - Trocas: " + trocas + " | Iterações: " + iteracoes);
    }

    
    public static void cocktailSort(int[] vetor) {
        boolean trocou = true;
        int inicio = 0, fim = vetor.length - 1;
        int trocas = 0, iteracoes = 0;

        while (trocou) {
            trocou = false;

            for (int i = inicio; i < fim; i++) {
                iteracoes++;
                if (vetor[i] > vetor[i + 1]) {
                    int temp = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = temp;
                    trocou = true;
                    trocas++;
                }
            }

            if (!trocou) break;
            trocou = false;
            fim--;

            for (int i = fim - 1; i >= inicio; i--) {
                iteracoes++;
                if (vetor[i] > vetor[i + 1]) {
                    int temp = vetor[i];
                    vetor[i] = vetor[i + 1];
                    vetor[i + 1] = temp;
                    trocou = true;
                    trocas++;
                }
            }
            inicio++;
        }

        System.out.println("Cocktail Sort - Trocas: " + trocas + " | Iterações: " + iteracoes);
    }

    
    public static void combSort(int[] vetor) {
        int n = vetor.length;
        int gap = n;
        boolean trocou = true;
        int trocas = 0, iteracoes = 0;
        double fator = 1.3;

        while (gap > 1 || trocou) {
            gap = (int) (gap / fator);
            if (gap < 1) gap = 1;
            trocou = false;

            for (int i = 0; i + gap < n; i++) {
                iteracoes++;
                if (vetor[i] > vetor[i + gap]) {
                    int temp = vetor[i];
                    vetor[i] = vetor[i + gap];
                    vetor[i + gap] = temp;
                    trocou = true;
                    trocas++;
                }
            }
        }

        System.out.println("Comb Sort - Trocas: " + trocas + " | Iterações: " + iteracoes);
    }

    
    public static void gnomeSort(int[] vetor) {
        int i = 0;
        int trocas = 0, iteracoes = 0;

        while (i < vetor.length) {
            iteracoes++;
            if (i == 0 || vetor[i] >= vetor[i - 1]) {
                i++;
            } else {
                int temp = vetor[i];
                vetor[i] = vetor[i - 1];
                vetor[i - 1] = temp;
                trocas++;
                i--;
            }
        }

        System.out.println("Gnome Sort - Trocas: " + trocas + " | Iterações: " + iteracoes);
    }

    
    public static void bucketSort(int[] vetor) {
        int n = vetor.length;
        int trocas = 0, iteracoes = 0;

        int max = vetor[0];
        int min = vetor[0];
        for (int i = 1; i < n; i++) {
            if (vetor[i] > max) max = vetor[i];
            if (vetor[i] < min) min = vetor[i];
        }

        int numBuckets = (int) Math.sqrt(n);
        int intervalo = (max - min + 1) / numBuckets + 1;

        java.util.ArrayList<Integer>[] buckets = new java.util.ArrayList[numBuckets];
        for (int i = 0; i < numBuckets; i++) {
            buckets[i] = new java.util.ArrayList<>();
        }

        for (int v : vetor) {
            int index = (v - min) / intervalo;
            buckets[index].add(v);
            iteracoes++;
        }

        int pos = 0;
        for (java.util.ArrayList<Integer> bucket : buckets) {
            for (int i = 1; i < bucket.size(); i++) {
                int chave = bucket.get(i);
                int j = i - 1;
                while (j >= 0 && bucket.get(j) > chave) {
                    bucket.set(j + 1, bucket.get(j));
                    j--;
                    trocas++;
                    iteracoes++;
                }
                bucket.set(j + 1, chave);
            }
            for (int v : bucket) {
                vetor[pos++] = v;
            }
        }

        System.out.println("Bucket Sort - Trocas: " + trocas + " | Iterações: " + iteracoes);
    }

    
    public static void main(String[] args) {
        int[] vetor1 = {12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28};
        int[] vetor2 = {5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32};
        int[] vetor3 = {99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6};

        int[][] vetores = {vetor1, vetor2, vetor3};
        String[] nomes = {"Vetor 1 (Aleatório)", "Vetor 2 (Ordenado)", "Vetor 3 (Inverso)"};

        for (int i = 0; i < vetores.length; i++) {
            System.out.println("\n===============================");
            System.out.println(nomes[i]);
            System.out.println("===============================");

            bubbleSortFlag(vetores[i].clone());
            selectionSort(vetores[i].clone());
            cocktailSort(vetores[i].clone());
            combSort(vetores[i].clone());
            gnomeSort(vetores[i].clone());
            bucketSort(vetores[i].clone());
        }
    }
}
