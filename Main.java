import java.util.Scanner;



class Main {  
  public static void main(String args[]) { 
    int x;
    String nome;
    int aux=0;
    Scanner ler = new Scanner(System.in);

    System.out.println("Digite seu nome: ");
    nome=ler.nextLine();

    System.out.println("Digite sua idade: ");
    x=ler.nextInt();

    if(x<18){

      System.out.println(nome+" é menor de idade");
    }else{
      System.out.println(nome+" é maior de idade pode sair");
      do{
        
        System.out.println("Boa!!!");
        aux++;

      }while(aux!=x);
    }

    System.out.println("Nome:"+nome );
    System.out.println("idade: "+x );

  } 
}
