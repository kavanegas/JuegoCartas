import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Carta {

    private int indice;


    public Carta(Random r){  //al hacer esto estoy haciendo un metodo constructor

        indice = r.nextInt(52)+1;  //indice es la variable que dice el numero de la carta, por lo cual es random

    }

    public void mostrar(JPanel pnl, int x, int y){   //dentro del parentesis siempre va lo que necesito y lo que voy a usar

        String archivoCarta = "imagenes/CARTA"+indice+".JPG";
        ImageIcon imgCarta = new ImageIcon(getClass().getResource(archivoCarta));  //con esto estoy mostrando las cartas/iamgenes siempre debe ser asi
        JLabel lblCarta = new JLabel();
        lblCarta.setIcon(imgCarta);  //para poder mostrar la imagen de la carta debe ser en un label y montarle la imagen
        lblCarta.setBounds(x,y,imgCarta.getIconWidth(),imgCarta.getIconHeight());

        pnl.add(lblCarta);  //la agrego al panel porque la quiero ver en el panel, no en el entorno principal
    }


}
