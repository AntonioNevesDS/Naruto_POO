public class Uchiha extends Ninja {
   
    String nivelDoSharigan = "Sharigan 2";

    public void shariganAtivado(){
        System.out.println("Sharigan ativado.");
 }
 
 @Override
 public void ataqueBase() {
        System.out.println("Jogou uma Kunai de fogo.");
    }

}
