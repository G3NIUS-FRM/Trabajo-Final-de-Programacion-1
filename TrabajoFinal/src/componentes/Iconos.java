package componentes;

import javax.swing.Icon;
import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

public final class Iconos {

  private Iconos() {
  }

  public static Icon guardar(int tamano, Color color) {
    return new Icon() {
      public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = preparar(g);
        float s = tamano;
        g2.setColor(color);
        g2.fill(new RoundRectangle2D.Float(x + s * 0.10f, y + s * 0.10f, s * 0.80f, s * 0.80f, s * 0.12f, s * 0.12f));
        g2.setColor(Tema.BLANCO);
        g2.fill(new Rectangle2D.Float(x + s * 0.28f, y + s * 0.10f, s * 0.44f, s * 0.26f));
        g2.fill(new Rectangle2D.Float(x + s * 0.28f, y + s * 0.48f, s * 0.44f, s * 0.42f));
        g2.setColor(color);
        g2.fill(new Rectangle2D.Float(x + s * 0.55f, y + s * 0.16f, s * 0.14f, s * 0.14f));
        g2.dispose();
      }

      public int getIconWidth() {
        return tamano;
      }

      public int getIconHeight() {
        return tamano;
      }
    };
  }

  public static Icon eliminar(int tamano, Color color) {
    return new Icon() {
      public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = preparar(g);
        float s = tamano;
        g2.setColor(color);
        g2.setStroke(new BasicStroke(s * 0.13f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(new Line2D.Float(x + s * 0.24f, y + s * 0.24f, x + s * 0.76f, y + s * 0.76f));
        g2.draw(new Line2D.Float(x + s * 0.76f, y + s * 0.24f, x + s * 0.24f, y + s * 0.76f));
        g2.dispose();
      }

      public int getIconWidth() {
        return tamano;
      }

      public int getIconHeight() {
        return tamano;
      }
    };
  }

  private static Graphics2D preparar(Graphics g) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
    return g2;
  }
}
