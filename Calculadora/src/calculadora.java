import java.util.Scanner;
public class calculadora {
    public static void main(String[]args){
    Scanner n1= new Scanner(System.in);    
    
        while (true){
        
        System.out.println("Qual operação deseja ?");
        System.out.println("[0]-Sair\n[1]-Multiplicação\n[2]-Divisão\n[3]-Potenciação\n[4]-Adição\n[5]-Subtração");
        int usuario= n1.nextInt();

        if (usuario>5){
            System.out.println("Numero informado invalido!");
            continue;
        }
        else if (usuario==0){
            System.out.println("Obrigado, tenha um otimo dia");
            break;
        }    

        System.out.println("Digite seu numero: ");
        double numeroUsuario1= n1.nextDouble();
        System.out.println("Digite outro numero: ");
        double numeroUsuario2= n1.nextDouble();

        double ValorMulti= numeroUsuario1*numeroUsuario2;
        double ValorDiv= numeroUsuario1/numeroUsuario2;
        double ValorP= Math.pow( numeroUsuario1, numeroUsuario2);
        double ValorA= numeroUsuario1+numeroUsuario2;
        double ValorS= numeroUsuario1-numeroUsuario2;


        if(usuario==1){
            System.out.println(ValorMulti);
            System.out.println("Deseja continuar ? ");
            String continuar= n1.next();
            if("sim".equalsIgnoreCase(continuar)){
              continue;  
            }
            else{
                break;
            }
            
        }
        else if(usuario==2){
            System.out.println(ValorDiv);
            System.out.println("Deseja continuar ? ");
            String continuar= n1.next();
            if("sim".equalsIgnoreCase(continuar)){
                continue;
                
            }
            else{
                break;
            }
            
        }
        else if(usuario==3){
            System.out.println(ValorP);
            System.out.println("Deseja continuar ? ");
            String continuar= n1.next();
            if("sim".equalsIgnoreCase(continuar)){
                continue;
                
            }
            else{
                break;
            }
        }
        else if(usuario==4){
            System.out.println(ValorA);
            System.out.println("Deseja continuar ? ");
            String continuar= n1.next();
            if("sim".equalsIgnoreCase(continuar)){
                continue;
            }
            else{
                break;
            }
        }
        else if(usuario==5){
            System.out.println(ValorS);
            System.out.println("Deseja continuar ? ");
            String continuar= n1.next();
            if("sim".equalsIgnoreCase(continuar)){
            continue;
            }
            else{
                break;
            }
        }
        if(usuario==0){
            System.out.println("Obrigado!");
            break;
        }

        }
    }
        }