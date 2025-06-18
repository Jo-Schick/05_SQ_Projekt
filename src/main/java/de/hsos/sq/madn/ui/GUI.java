package de.hsos.sq.madn.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GUI {

    private static final Dimension FENSTER_MIN_DIM = new Dimension(800, 600);
    private static GUI singleTon = null;
    private JFrame fenster;
    private final JTextArea spielNachrichten;
    private final JPanel spielfeldContainer;
    private GuiSpielfeld spielfeld;
    private final JTextField namensFeld;
    private final JTextField spielerNamensFeld;

    private GUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        fenster = new JFrame("Mensch ärgere dich nicht - Lokales Spiel");
        fenster.setMinimumSize(FENSTER_MIN_DIM);
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JSplitPane unterteiler = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        unterteiler.setResizeWeight(1d);
        unterteiler.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        unterteiler.setDividerSize(5);

        spielfeldContainer = new JPanel(new BorderLayout());
        spielfeld = new GuiSpielfeld();
        spielfeldContainer.add(spielfeld, BorderLayout.CENTER);

        unterteiler.setLeftComponent(spielfeldContainer);

        JPanel rechteSeite = new JPanel(new BorderLayout());
        rechteSeite.setPreferredSize(new Dimension(200, 1));

        namensFeld = new JTextField("Spiel", 20);
        spielerNamensFeld = new JTextField("Spieler", 20);
        spielerNamensFeld.setFont(spielerNamensFeld.getFont().deriveFont(9f));

        spielNachrichten = new JTextArea();
        spielNachrichten.setEditable(false);
        JScrollPane nachrichtenContainer = new JScrollPane(spielNachrichten);

        rechteSeite.add(namensFeld, BorderLayout.NORTH);
        rechteSeite.add(nachrichtenContainer, BorderLayout.CENTER);

        unterteiler.setRightComponent(rechteSeite);

        fenster.add(unterteiler);
        fenster.pack();
        fenster.setVisible(true);
    }

    public static GUI getGui() {
        if (singleTon == null) {
            singleTon = new GUI();
        }
        return singleTon;
    }

    public void appendToTextPane(String s) {
        spielNachrichten.append(s + "\n");
        spielNachrichten.setCaretPosition(spielNachrichten.getDocument().getLength());
    }

    public void repaintSpielfeld() {
        if (spielfeld != null) {
            spielfeld.repaint();
        }
    }

    public void entferneSpielfeld() {
        spielfeld = null;
        spielfeldContainer.removeAll();
        spielfeldContainer.validate();
        spielfeldContainer.repaint();
    }

    private class GuiSpielfeld extends JPanel {
        private final byte[][] feld;

        public GuiSpielfeld() {
            setBackground(Color.WHITE);
            feld = new byte[][] {
                    {2, 2, 0, 0, 1, 1, 3, 0, 0, 3, 3},
                    {2, 2, 0, 0, 1, 3, 1, 0, 0, 3, 3},
                    {0, 0, 0, 0, 1, 3, 1, 0, 0, 0, 0},
                    {0, 0, 0, 0, 1, 3, 1, 0, 0, 0, 0},
                    {2, 1, 1, 1, 1, 3, 1, 1, 1, 1, 1},
                    {1, 2, 2, 2, 2, 0, 4, 4, 4, 4, 1},
                    {1, 1, 1, 1, 1, 5, 1, 1, 1, 1, 4},
                    {0, 0, 0, 0, 1, 5, 1, 0, 0, 0, 0},
                    {0, 0, 0, 0, 1, 5, 1, 0, 0, 0, 0},
                    {5, 5, 0, 0, 1, 5, 1, 0, 0, 4, 4},
                    {5, 5, 0, 0, 5, 1, 1, 0, 0, 4, 4}
            };

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    int size = getWidth();
                    Point position = new Point(e.getX() * 11 / size, e.getY() * 11 / size);
                    appendToTextPane("Klick auf Feld: " + position);
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int laenge = getWidth() / 11;

            for (int i = 0; i < feld.length; i++) {
                for (int j = 0; j < feld[i].length; j++) {
                    Color farbe = berechneFarbe(feld[i][j]);
                    if (farbe == null) continue;
                    g2.setColor(farbe);
                    g2.fillOval(j * laenge + laenge / 10, i * laenge + laenge / 10, laenge - laenge / 5, laenge - laenge / 5);
                    g2.setColor(Color.BLACK);
                    g2.drawOval(j * laenge + laenge / 10, i * laenge + laenge / 10, laenge - laenge / 5, laenge - laenge / 5);
                }
            }
        }

        private Color berechneFarbe(int code) {
            return switch (code) {
                case 0 -> null; // kein Feld
                case 1 -> Color.WHITE;
                case 2 -> Color.GREEN;
                case 3 -> Color.RED;
                case 4 -> Color.BLUE;
                case 5 -> Color.YELLOW;
                default -> null;
            };
        }
    }
}
