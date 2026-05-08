package Exemplo2;

import Exemplo2.cliente.CalculadoraCliente;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculadoraGUI extends JFrame
        implements ActionListener, KeyListener {

    private JTextField visor;

    private JTextArea historico;

    private String numero1 = "";

    private String operacao = "";

    private CalculadoraCliente cliente;

    public CalculadoraGUI() {

        cliente = new CalculadoraCliente();

        setTitle("Calculadora Científica XML-RPC");

        setSize(420, 720);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout(10,10));

        getContentPane().setBackground(
                new Color(10,10,10)
        );

        visor = new JTextField();

        visor.setFont(
                new Font("JetBrains Mono", Font.BOLD, 42)
        );

        visor.setBackground(Color.BLACK);

        visor.setForeground(
                new Color(0,255,140)
        );

        visor.setCaretColor(Color.GREEN);

        visor.setHorizontalAlignment(JTextField.RIGHT);

        visor.setEditable(false);

        visor.addKeyListener(this);

        visor.setBorder(
                BorderFactory.createEmptyBorder(
                        20,20,20,20
                )
        );

        visor.setPreferredSize(
                new Dimension(400,110)
        );

        add(visor, BorderLayout.NORTH);

        historico = new JTextArea();

        historico.setEditable(false);

        historico.setFont(
                new Font("JetBrains Mono",
                        Font.PLAIN,
                        14)
        );

        historico.setBackground(
                new Color(20,20,20)
        );

        historico.setForeground(
                new Color(0,255,140)
        );

        historico.setBorder(
                BorderFactory.createEmptyBorder(
                        10,10,10,10
                )
        );

        JScrollPane scroll =
                new JScrollPane(historico);

        scroll.setPreferredSize(
                new Dimension(400,120)
        );

        add(scroll, BorderLayout.SOUTH);

        JPanel painel = new JPanel();

        painel.setLayout(
                new GridLayout(7,4,8,8)
        );

        painel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,10,10,10
                )
        );

        painel.setBackground(
                new Color(10,10,10)
        );

        String[] botoes = {

                "sin","cos","tan","log",

                "√","^","π","DEL",

                "7","8","9","/",

                "4","5","6","*",

                "1","2","3","-",

                "0",".","=","+",

                "C","","",""
        };

        for(String txt : botoes) {

            if(txt.equals("")) {

                painel.add(new JLabel());

                continue;
            }

            JButton botao = new JButton(txt);

            botao.setFocusPainted(false);

            botao.setFont(
                    new Font(
                            "JetBrains Mono",
                            Font.BOLD,
                            22
                    )
            );

            botao.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            botao.addActionListener(this);

            estilizarBotao(botao, txt);

            painel.add(botao);
        }

        add(painel, BorderLayout.CENTER);

        addKeyListener(this);

        setFocusable(true);
    }

    private void estilizarBotao(
            JButton b,
            String txt
    ) {

        b.setForeground(Color.WHITE);

        b.setBorder(
                BorderFactory.createLineBorder(
                        new Color(60,60,60),
                        1
                )
        );

        if("+-*/=^".contains(txt)) {

            b.setBackground(
                    new Color(255,0,128)
            );
        }

        else if(txt.equals("C")) {

            b.setBackground(
                    new Color(255,60,60)
            );
        }

        else if(txt.equals("DEL")) {

            b.setBackground(
                    new Color(120,120,120)
            );
        }

        else if(
                txt.equals("sin") ||
                txt.equals("cos") ||
                txt.equals("tan") ||
                txt.equals("log") ||
                txt.equals("√") ||
                txt.equals("π")
        ) {

            b.setBackground(
                    new Color(0,180,255)
            );
        }

        else {

            b.setBackground(
                    new Color(35,35,35)
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        processarComando(
                e.getActionCommand()
        );
    }

    private void processarComando(String cmd) {

        if("0123456789.".contains(cmd)) {

            visor.setText(
                    visor.getText() + cmd
            );
        }

        else if("+-*/^".contains(cmd)) {

            numero1 = visor.getText();

            operacao = cmd;

            visor.setText("");
        }

        else if(cmd.equals("=")) {

            calcular();
        }

        else if(cmd.equals("C")) {

            limpar();
        }

        else if(cmd.equals("DEL")) {

            apagar();
        }

        else if(cmd.equals("π")) {

            visor.setText(
                    visor.getText() + Math.PI
            );
        }

        else {

            calcularCientifica(cmd);
        }
    }

    private void calcular() {

        try {

            double x =
                    Double.parseDouble(numero1);

            double y =
                    Double.parseDouble(
                            visor.getText()
                    );

            double r = 0;

            switch (operacao) {

                case "+":
                    r = cliente.soma(x,y);
                    break;

                case "-":
                    r = cliente.subtracao(x,y);
                    break;

                case "*":
                    r = cliente.multiplicacao(x,y);
                    break;

                case "/":
                    r = cliente.divisao(x,y);
                    break;

                case "^":
                    r = cliente.potencia(x,y);
                    break;
            }

            mostrarResultado(
                    x + " " + operacao + " " + y,
                    r
            );

        } catch(Exception ex) {

            mostrarErro(ex);
        }
    }

    private void calcularCientifica(String op) {

        try {

            double x =
                    Double.parseDouble(
                            visor.getText()
                    );

            double r = 0;

            switch(op) {

                case "sin":
                    r = cliente.seno(x);
                    break;

                case "cos":
                    r = cliente.cosseno(x);
                    break;

                case "tan":
                    r = cliente.tangente(x);
                    break;

                case "log":
                    r = cliente.log(x);
                    break;

                case "√":
                    r = cliente.raiz(x);
                    break;
            }

            mostrarResultado(
                    op + "(" + x + ")",
                    r
            );

        } catch(Exception ex) {

            mostrarErro(ex);
        }
    }

    private void mostrarResultado(
            String conta,
            double resultado
    ) {

        historico.append(
                conta + " = " + resultado + "\n"
        );

        visor.setText(
                String.valueOf(resultado)
        );
    }

    private void mostrarErro(Exception ex) {

        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE
        );
    }

    private void limpar() {

        visor.setText("");

        numero1 = "";

        operacao = "";
    }

    private void apagar() {

        String txt = visor.getText();

        if(!txt.isEmpty()) {

            visor.setText(
                    txt.substring(0,
                            txt.length()-1)
            );
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {

        char c = e.getKeyChar();

        if(Character.isDigit(c) || c == '.') {

            processarComando(
                    String.valueOf(c)
            );
        }

        else if(
                c == '+' ||
                c == '-' ||
                c == '*' ||
                c == '/' ||
                c == '^'
        ) {

            processarComando(
                    String.valueOf(c)
            );
        }

        else if(
                e.getKeyCode() ==
                        KeyEvent.VK_ENTER
        ) {

            processarComando("=");
        }

        else if(
                e.getKeyCode() ==
                        KeyEvent.VK_BACK_SPACE
        ) {

            processarComando("DEL");
        }

        else if(
                e.getKeyCode() ==
                        KeyEvent.VK_ESCAPE
        ) {

            processarComando("C");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new CalculadoraGUI()
                    .setVisible(true);
        });
    }
}