
import java.util.Scanner;
import javax.swing.JOptionPane;

public class dowhile {
        
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            
            int numeroRandom;
            int numeroJugador = 0;
            int modo , noIntentos = 0;
            char continuar = 'y';
            
            //INICIO DE JUEGO
            JOptionPane.showMessageDialog(null, "Bienvenido Jugador\nEste es un juego de adivinanzas","El numero Perdido",JOptionPane.PLAIN_MESSAGE);
            
           do{
               
            //Selecciona el Modo Presente
            System.out.println("Elige el modo de juego Presente\n1) Facil\n2) Norma\n3) Dificil");
            System.out.print("Modo: ");modo = sc.nextInt();
            
            switch(modo){
                
                case 1 -> {
                    //Seleccion de juego Facil
                    
                    JOptionPane.showMessageDialog(null,"Perfecto, Hemos elegido un numero Random dentro de 0 al 10\nTRATA DE ADIVINAR");
                    
                    // Math.random() * ( max - min + 1 ) * min
                    
                    numeroRandom = (int) (Math.random() * ( 10 - 1 + 1 ) * 1); //obtencion del numero random
                    
                    do {
                        System.out.print("Numero: "); numeroJugador = sc.nextInt();
                        
                        noIntentos ++; //noIntentos += 1 / noIntentos = noIntentos + 1
                        
                        if( numeroJugador < numeroRandom){
                            System.out.println("El numero es muy bajo");
                        }else if( numeroJugador > numeroRandom ){
                            System.out.println("El numero es muy Alto");
                        }else{
                            JOptionPane.showMessageDialog(null,"FELICIDADES\nENCONTRASTE EL NUMERO PERDIDO\nNRO DE INTENTOS: "+noIntentos,"GANASTE",JOptionPane.PLAIN_MESSAGE);
                            break;
                        }
                        
                        
                    }while ( numeroJugador != numeroRandom );
                    }
                    
                    case 2 -> {
                        //Seleccion de juego Normal
                        
                        JOptionPane.showMessageDialog(null,"Perfecto, Hemos elegido un numero Random dentro de 0 al 20\nTRATA DE ADIVINAR");
                        
                        // Math.random() * ( max - min + 1 ) * min
                        
                        numeroRandom = (int) (Math.random() * ( 20 - 1 + 1 ) * 1); //obtencion del numero random
                        
                        do {
                            System.out.print("Numero: "); numeroJugador = sc.nextInt();
                            
                            noIntentos ++; //noIntentos += 1 / noIntentos = noIntentos + 1
                            
                            if( numeroJugador < numeroRandom){
                                System.out.println("El numero es muy bajo");
                            }else if( numeroJugador > numeroRandom ){
                                System.out.println("El numero es muy Alto");
                            }else{
                                JOptionPane.showMessageDialog(null,"FELICIDADES\nENCONTRASTE EL NUMERO PERDIDO\nNRO DE INTENTOS: "+noIntentos,"GANASTE",JOptionPane.PLAIN_MESSAGE);
                                break;
                            }
                            
                            
                        }while ( numeroJugador != numeroRandom );
                    }
                    case 3 -> {
                        //Seleccion de juego Dificil
                        
                        JOptionPane.showMessageDialog(null,"Perfecto, Hemos elegido un numero Random dentro de 0 al 30\nTRATA DE ADIVINAR");
                        
                        // Math.random() * ( max - min + 1 ) * min
                        
                        numeroRandom = (int) (Math.random() * ( 30 - 1 + 1 ) * 1); //obtencion del numero random
                        
                        do {
                            System.out.print("Numero: "); numeroJugador = sc.nextInt();
                            
                            noIntentos ++; //noIntentos += 1 / noIntentos = noIntentos + 1
                            
                            if( numeroJugador < numeroRandom){
                                System.out.println("El numero es muy bajo");
                            }else if( numeroJugador > numeroRandom ){
                                System.out.println("El numero es muy Alto");
                            }else{
                                JOptionPane.showMessageDialog(null,"FELICIDADES\nENCONTRASTE EL NUMERO PERDIDO\nNRO DE INTENTOS: "+noIntentos,"GANASTE",JOptionPane.PLAIN_MESSAGE);
                                break;
                            }
                            
                            
                        }while ( numeroJugador != numeroRandom );
                    }
            }//FIN DEL SWITH-CASE
               
               System.out.println("Deseas volver a jugar?? [Y/n]: "); continuar = sc.next().charAt(0);
               
           }while( continuar == 'y' || continuar =='Y');
            
            
            
    }
}

