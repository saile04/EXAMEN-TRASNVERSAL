package sistemaenvios;

import java.util.Scanner;

public class SistemaEnvios {

    public static void main(String[] args) {
        
        // Scanner
        Scanner teclado = new Scanner(System.in);
        
        // variables
        int opc = 0;
        String codigo = "", destinatario = "";
        double peso = 0;
        String region ="", pais= "";
        
        // POLIMORFISMO
        Envio envio = null;
        
        do{
            System.out.println("-------------------");
            System.out.println("       MENU");
            System.out.println("-------------------");
            System.out.println("1. Registrar envío nacional. ");
            System.out.println("2. Registrar envío internacional. ");
            System.out.println("3. Consultar último envío registrado. ");
            System.out.println("4. Salir");
            System.out.println("--------------------");
            
            System.out.println("Ingrese la opcion: ");
            opc = teclado.nextInt();
            teclado.nextLine();
            
            switch (opc) {
                case 1:
                    // String regionDestino, String codigo, String destinatario, double peso
                    System.out.println("Ingrese la region: ");
                    region = teclado.nextLine();
                    
                    System.out.println("Ingrese el codigo: ");
                    codigo = teclado.nextLine();
                    
                    System.out.println("Ingrese el distinatario: ");
                    destinatario = teclado.nextLine();
                    
                    System.out.println("Ingrese el peso: ");
                    peso = teclado.nextDouble();
                    
                    // crear el objeto
                    envio = new EnvioNacional(region, codigo, destinatario, peso);
                    System.out.println("Envio nacional registrado!!");
                    
                    break;
                    
                case 2:
                    System.out.println("Ingrese la pais: ");
                    pais = teclado.nextLine();
                    
                    System.out.println("Ingrese el codigo: ");
                    codigo = teclado.nextLine();
                    
                    System.out.println("Ingrese el distinatario: ");
                    destinatario = teclado.nextLine();
                    
                    System.out.println("Ingrese el peso: ");
                    peso = teclado.nextDouble();
                    
                    // crear el objeto
                    envio = new EnvioInternacional(pais, codigo, destinatario, peso);
                    System.out.println("Envio internacional registrado!!");
                    break;
                    
                case 3:
                    if(envio == null){
                        System.out.println("No hay un envio registrado!");
                    }else{
                        envio.mostrarDatos();
                        ((Rastreable)envio).mostrarEstado();
                    }
                    break;
                    
                case 4:
                    System.out.println("Hasta pronto!");
                    break;
                    
                default:
                    System.out.println("Opcion invalida!");
            }
            
            
        }while(opc != 4);
        
    }
    
}
