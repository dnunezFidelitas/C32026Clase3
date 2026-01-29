/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package c12026clase3;

import javax.swing.JOptionPane;

/**
 *
 * @author viti
 */
public class C12026Clase3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // EL CICLO
//        for (int i = 0; i < 5; i++) {
//            JOptionPane.showMessageDialog(null, "Valor i:"+i);
//            
//        }
//        String temporla ="";
//        int sumas=0;
//        for (int i = 0; i < 10; i++) {
//            temporla+=i+",";
//            sumas+=i;
//        }
//        JOptionPane.showConfirmDialog(null, temporla);
//        JOptionPane.showConfirmDialog(null, "Valor de sumas " + sumas); 
//        
//        for (int i = 10; i > 0; i--) {
//             JOptionPane.showMessageDialog(null, "Valor i:"+i);
//        }
        
        // Encicla
//        for (;;){
//             JOptionPane.showMessageDialog(null, "me encicle");
//            
//        }
        // Encicla
//        while(true){
//            JOptionPane.showMessageDialog(null, "me encicle");
//        }
        int i = 0;
        
  
//        while (i < 5) {
//            JOptionPane.showMessageDialog(null, "Valor i:" + i);
//            i++; // mas eficiente
//            //i=i+1;
//        }
//        
//        i = 5;
//        while (i>=0) {            
//            JOptionPane.showMessageDialog(null, "Valor i: \n" + i);
//            i--; // mas eficiente
//        }
//        i = 0;
//        do {            
//            JOptionPane.showMessageDialog(null, "Valor i:" + i);
//            i++; // mas eficiente
//        } while (i < 5);
//        
//        i=0;
//        do {            
//            JOptionPane.showMessageDialog(null, "Solo una vez Valor i:" + i);
//            i++; // mas eficiente
//        } while (i > 5);
//        
//        
//        int menu=0;
//        do {  
//            menu=Integer.parseInt(JOptionPane.showInputDialog("=======Menu===== \n "
//                    + "1 opcion uno \n "
//                    + "2 opcion dos \n "
//                    + "3 salir"));
//        } while (menu!=3);
        
        int edad = 0;
        String edadString ="";
        edadString = JOptionPane.showInputDialog("Digite la edad");
        int mentira = 5;
        edad= Integer.parseInt(edadString);
        JOptionPane.showMessageDialog(null, "Mi edad de mentira es" +(edad+mentira));
        
        JOptionPane.showMessageDialog(null, "texto" + (Integer.parseInt(JOptionPane.showInputDialog("Digite la edad del profe"))+mentira));       
        
        
    }
    
}
