import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class FrmJuego extends JFrame {

    JPanel PnlJugador1,PnlJugador2;
    private Jugador jugador1, jugador2;


        public FrmJuego() {
        setTitle("Juguemos al apuntado");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        getContentPane().add(btnRepartir);

        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        getContentPane().add(btnVerificar);

        PnlJugador1 =  new JPanel();
        PnlJugador1.setBackground(new Color(150,255,50));
        PnlJugador1.setLayout(null);

        PnlJugador2 =  new JPanel();
        PnlJugador2.setBackground(new Color(0,255,255));
        PnlJugador2.setLayout(null);

        JTabbedPane tpJugadores = new JTabbedPane();
        tpJugadores.addTab("martin estrada", PnlJugador1);
        tpJugadores.addTab("Raul vidal", PnlJugador2);


        tpJugadores.setBounds(10,40,550,200);  //no se agregan los paneles, sino los tabbedpane, es como agregar la
        getContentPane().add(tpJugadores);                      //linea para que hayan varios paneles




        btnRepartir.addActionListener(new ActionListener() {  //siempre debo identar los botones de accion. y ademas siempre agrego para la accion

            @Override
            public void actionPerformed(ActionEvent e) {

                repartir();
            }
            
        });




        btnVerificar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                verificar();
            }
            
        });



        //instancias de los jugadores
        jugador1=new Jugador();
        jugador2=new Jugador();






    }
//eventos  //eventos  //eventos

        private void verificar(){   //los eventos siempre deben ser por fuera de el public class



        }

        private void repartir(){

            jugador1.repartir();
            jugador2.repartir();

            //
            jugador1.mostrar(PnlJugador1);
            jugador2.mostrar(PnlJugador2);

        }

}
