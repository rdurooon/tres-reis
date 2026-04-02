import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rng = new Random();

        ArrayList<String> cartas = prencherCartas();
        int totalCartas = cartas.size();

        ArrayList<String> tresCartas = new ArrayList<>();

        boolean tresReis = false;
        int tentativas = 1;
        System.out.print("\n==============\nTENTATIVA Nº: 1\n==============\n");
        while(!tresReis){
            tresCartas.removeAll(tresCartas);
            totalCartas = cartas.size();

            for(int i = 0; i < 3; i++){
                totalCartas = cartas.size();
                int num = rng.nextInt(totalCartas);
                tresCartas.add(cartas.get(num));
                cartas.remove(num);
            }

            for(int i = 0; i < 3; i++){
                if(!tresCartas.get(i).contains("K")){
                    tresReis = false;
                    break;
                } else {
                    tresReis = true;
                }
            }

            int total = 0;
            for(String letraK : cartas){
                for(int i = 0; i < letraK.length(); i++){
                    if(letraK.charAt(i) == 'K'){
                        total++;
                    }
                }
            }
            
            System.out.println(tresCartas.get(0) + " | " + tresCartas.get(1) + " | " + tresCartas.get(2));

            if(tresReis){
                System.out.println("| SUCESSO!");
                break;
            }

            if(total < 3){
                cartas.removeAll(cartas);
                cartas = prencherCartas();
                tentativas++;
                System.out.print("\n==============\nMENOS DE TRÊS REIS! RESETANDO...\nTENTATIVA Nº: " + tentativas + "\n==============\n");
            }
        }
    }

    public static ArrayList<String> prencherCartas(){
        char[] valor = {'2','3','4','5','6','7','8','9','1','J','Q','K','A'};
        char[] naipe = {'c','o','e','p'};

        ArrayList<String> cartas = new ArrayList<>();

        int totalValores = valor.length;
        int totalNaipes = naipe.length;

        for(int i = 0; i < totalValores; i++){
            for(int x = 0; x < totalNaipes; x++){
                if(valor[i] == '1'){
                    cartas.add("" + valor[i] + "0" + naipe[x]);
                } else {
                    cartas.add("" + valor[i] + naipe[x]);
                }
            }
        }
        return cartas;
    }
}
