/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tools;

<<<<<<< HEAD
import java.util.Date;
=======
>>>>>>> c6386f16cb6bfa13b2abb380234eaadfb6058d91
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author admin
 */
public class Util {
    public static void habilitar(boolean valor, JComponent... componentes) {
        for (int i = 0; i < componentes.length; i++) {
            componentes[i].setEnabled(valor);
        }
    }

    public static void Limpar(JComponent... componentes) {
        for (int i = 0; i < componentes.length; i++) {
            if (componentes[i] instanceof JTextField) {
                ((JTextField) componentes[i]).setText("");
            }
            if (componentes[i] instanceof JComboBox) {
                ((JTextField) componentes[i]).setText("");
            }

        }
    }

    public static void mensagem(String cad) {
        JOptionPane.showMessageDialog(null, cad);
    }

    public static boolean perguntar(String cad) {
        JOptionPane.showConfirmDialog(null, cad);
        return true;
    }
<<<<<<< HEAD
     public static int strToInt(String num) {
        return Integer.valueOf(num); 
       
    }
    public static String intToStr(int num) {
        return String.valueOf(num); 
       
    }
    public static double strToDouble(String num) {
        return 0; 
       
    }
    public static String doubleToStr(double num) {
        return ""; 
       
    }
    public static Date strDate(String data) {
        return null;
    }
     public static String dateToStr(Date data) {
        return "";
    }
=======
>>>>>>> c6386f16cb6bfa13b2abb380234eaadfb6058d91
}
