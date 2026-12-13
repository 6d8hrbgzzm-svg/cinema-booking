package kz.cinema.view;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingWorker;
import javax.swing.border.LineBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/** Loads remote film artwork off the Swing event thread and keeps a small in-memory cache. */
final class PosterView extends JPanel {
    private static final ConcurrentMap<String, ImageIcon> CACHE = new ConcurrentHashMap<>();
    private final JLabel artwork = new JLabel("CINÉMA", JLabel.CENTER);
    private final int posterWidth, posterHeight;

    PosterView(String imageUrl, String fallbackTitle, int width, int height) {
        super(new BorderLayout());
        posterWidth = width; posterHeight = height;
        setPreferredSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setBackground(Ui.CARD);
        setBorder(new LineBorder(new Color(54, 66, 89)));
        artwork.setForeground(Ui.MUTED);
        artwork.setFont(artwork.getFont().deriveFont(12f));
        add(artwork, BorderLayout.CENTER);
        if (imageUrl == null || imageUrl.isBlank()) {
            artwork.setText("CINÉMA\n" + fallbackTitle);
            return;
        }
        ImageIcon cached = CACHE.get(imageUrl);
        if (cached != null) { setPoster(cached); return; }
        new SwingWorker<ImageIcon, Void>() {
            @Override protected ImageIcon doInBackground() throws Exception {
                URLConnection connection = new URL(imageUrl).openConnection();
                connection.setConnectTimeout(3500);
                connection.setReadTimeout(5000);
                try (var input = connection.getInputStream()) {
                    byte[] bytes = input.readNBytes(3_000_001);
                    if (bytes.length > 3_000_000) return null;
                    ImageIcon icon = new ImageIcon(bytes);
                    return icon.getIconWidth() > 0 ? icon : null;
                }
            }
            @Override protected void done() {
                try {
                    ImageIcon icon = get();
                    if (icon != null) { CACHE.putIfAbsent(imageUrl, icon); setPoster(icon); }
                    else artwork.setText("CINÉMA\n" + fallbackTitle);
                } catch (Exception ignored) { artwork.setText("CINÉMA\n" + fallbackTitle); }
            }
        }.execute();
    }

    private void setPoster(ImageIcon source) {
        Image image = source.getImage().getScaledInstance(posterWidth, posterHeight, Image.SCALE_SMOOTH);
        artwork.setText("");
        artwork.setIcon(new ImageIcon(image));
    }
}
