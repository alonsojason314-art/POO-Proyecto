package gui;

import control.Cancion;
import control.DatosCosmos;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Vector;
import javax.swing.*;

public class VistaUsuario extends JFrame {

    private static final Color FONDO = Color.BLACK;
    private static final Color ROSA = new Color(0xD6, 0x24, 0x9F);
    private static final Color ROSA_HOVER = new Color(0xE8, 0x4F, 0xB8);
    private static final Color CAMPO = new Color(0x1A, 0x1A, 0x1A);
    private static final Color GRIS = new Color(0xB3, 0xB3, 0xB3);

    private final String nombreUsuario;
    private final Vector<JButton> botonesNav = new Vector<>();
    private JPanel contenedorDinamicoScroll;
    private JTextField txtBuscar;
    private PanelReproductorDerecho panelDerecho;
    private String vistaActual = "CANCIONES";

    public VistaUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
        configurarVentana();
        inicializarComponentes();
        mostrarVistaCanciones("");
    }

    private void configurarVentana() {
        setTitle("Cosmos - Reproductor");
        setSize(1220, 720);
        setMinimumSize(new Dimension(1050, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(FONDO);
        setLayout(new BorderLayout());
    }

    private void inicializarComponentes() {
        panelDerecho = new PanelReproductorDerecho();
        add(crearBarraIzquierda(), BorderLayout.WEST);
        add(crearPanelCentral(), BorderLayout.CENTER);
        add(panelDerecho, BorderLayout.EAST);
    }

    private JPanel crearBarraIzquierda() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(240, 720));
        sidebar.setBackground(FONDO);
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(0x2C, 0x2C, 0x2C)));

        JPanel nav = new JPanel();
        nav.setBackground(FONDO);
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        // Esquina superior izquierda: CL.png a un lado de cosmos_letras.png
        JPanel panelMarca = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panelMarca.setBackground(FONDO);
        panelMarca.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelMarca.add(new JLabel(DatosCosmos.cargarIcono("/recursos/CL.png", 42, 42)));
        panelMarca.add(new JLabel(DatosCosmos.cargarIcono("/recursos/cosmos_letras.png", 145, 38)));

        nav.add(panelMarca);
        nav.add(Box.createVerticalStrut(28));

        final JButton btnCanciones = crearBotonNav("Canciones", null);
        final JButton btnArtista = crearBotonNav("Artista", null);
        final JButton btnAlbum = crearBotonNav("Album", null);
        final JButton btnPlaylist = crearBotonNav("Lista de reproducción", null);
        final JButton btnCrearPlaylist = crearBotonNav("Crear Playlist", "/recursos/agregar_32.png");

        btnCanciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vistaActual = "CANCIONES";
                marcarBotonActivo(btnCanciones);
                mostrarVistaCanciones(txtBuscar.getText().trim());
            }
        });

        btnArtista.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vistaActual = "ARTISTA";
                marcarBotonActivo(btnArtista);
                mostrarVistaArtistas(txtBuscar.getText().trim());
            }
        });

        btnAlbum.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vistaActual = "ALBUM";
                marcarBotonActivo(btnAlbum);
                mostrarVistaAlbumes(txtBuscar.getText().trim());
            }
        });

        btnPlaylist.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vistaActual = "PLAYLIST";
                marcarBotonActivo(btnPlaylist);
                mostrarVistaPlaylists(txtBuscar.getText().trim());
            }
        });

        btnCrearPlaylist.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                marcarBotonActivo(btnCrearPlaylist);
                new CrearPlaylist(VistaUsuario.this).setVisible(true);
                vistaActual = "PLAYLIST";
                marcarBotonActivo(btnPlaylist);
                mostrarVistaPlaylists("");
            }
        });

        nav.add(btnCanciones);
        nav.add(Box.createVerticalStrut(10));
        nav.add(btnArtista);
        nav.add(Box.createVerticalStrut(10));
        nav.add(btnAlbum);
        nav.add(Box.createVerticalStrut(10));
        nav.add(btnPlaylist);
        nav.add(Box.createVerticalStrut(22));
        nav.add(btnCrearPlaylist);

        marcarBotonActivo(btnCanciones);
        sidebar.add(nav, BorderLayout.NORTH);

        // Footer Usuario
        JPanel panelPerfil = new JPanel(new BorderLayout(10, 0));
        panelPerfil.setBackground(CAMPO);
        panelPerfil.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        panelPerfil.add(new JLabel(DatosCosmos.cargarIcono("/recursos/LogoCos.png", 36, 36)), BorderLayout.WEST);

        JPanel textosPerfil = new JPanel(new GridLayout(2, 1));
        textosPerfil.setBackground(CAMPO);
        textosPerfil.add(crearEtiqueta(nombreUsuario, Color.WHITE, Font.BOLD, 13));
        textosPerfil.add(crearEtiqueta("Primer Version", ROSA, Font.PLAIN, 11));
        panelPerfil.add(textosPerfil, BorderLayout.CENTER);

        JButton btnSalir = new JButton("Salir");
        btnSalir.setBackground(ROSA);
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        btnSalir.setBorderPainted(false);
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new MenuPrincipal().setVisible(true);
            }
        });
        panelPerfil.add(btnSalir, BorderLayout.EAST);

        sidebar.add(panelPerfil, BorderLayout.SOUTH);
        return sidebar;
    }

    private JLabel crearEtiqueta(String texto, Color color, int estilo, int tamano) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(color);
        lbl.setFont(new Font("SansSerif", estilo, tamano));
        return lbl;
    }

    private JButton crearBotonNav(String texto, String rutaIcono) {
        final JButton btn = new JButton(texto);
        btn.setMaximumSize(new Dimension(210, 44));
        btn.setPreferredSize(new Dimension(210, 44));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBackground(CAMPO);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (rutaIcono != null) {
            ImageIcon ic = DatosCosmos.cargarIcono(rutaIcono, 22, 22);
            if (ic != null) {
                btn.setIcon(ic);
                btn.setIconTextGap(10);
            }
        }

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (btn.getBackground() != ROSA) btn.setBackground(ROSA_HOVER);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if (btn.getBackground() != ROSA) btn.setBackground(CAMPO);
            }
        });

        botonesNav.add(btn);
        return btn;
    }

    private void marcarBotonActivo(JButton activo) {
        for (JButton b : botonesNav) {
            b.setBackground(b == activo ? ROSA : CAMPO);
        }
    }

    private JPanel crearPanelCentral() {
        JPanel central = new JPanel(new BorderLayout(0, 15));
        central.setBackground(FONDO);
        central.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JPanel topBar = new JPanel(new BorderLayout(10, 0));
        topBar.setBackground(CAMPO);
        topBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROSA, 1),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));
        topBar.add(new JLabel(DatosCosmos.cargarIcono("/recursos/buscar_32.png", 20, 20)), BorderLayout.WEST);

        ActionListener buscar = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ejecutarBusqueda();
            }
        };

        txtBuscar = new JTextField();
        txtBuscar.setBackground(CAMPO);
        txtBuscar.setForeground(Color.WHITE);
        txtBuscar.setCaretColor(Color.WHITE);
        txtBuscar.setBorder(null);
        txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtBuscar.addActionListener(buscar);
        topBar.add(txtBuscar, BorderLayout.CENTER);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(ROSA);
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBorderPainted(false);
        btnBuscar.addActionListener(buscar);
        topBar.add(btnBuscar, BorderLayout.EAST);

        central.add(topBar, BorderLayout.NORTH);

        contenedorDinamicoScroll = new JPanel(new BorderLayout());
        contenedorDinamicoScroll.setBackground(FONDO);

        JScrollPane scrollCentral = new JScrollPane(contenedorDinamicoScroll);
        scrollCentral.setBackground(FONDO);
        scrollCentral.getViewport().setBackground(FONDO);
        scrollCentral.setBorder(null);
        scrollCentral.getVerticalScrollBar().setUnitIncrement(16);

        central.add(scrollCentral, BorderLayout.CENTER);
        return central;
    }

    private void ejecutarBusqueda() {
        String filtro = txtBuscar.getText().trim();
        switch (vistaActual) {
            case "ARTISTA": mostrarVistaArtistas(filtro); break;
            case "ALBUM": mostrarVistaAlbumes(filtro); break;
            case "PLAYLIST": mostrarVistaPlaylists(filtro); break;
            default: mostrarVistaCanciones(filtro); break;
        }
    }

    private JPanel crearGrid() {
        JPanel grid = new JPanel(new GridLayout(0, 2, 18, 18));
        grid.setBackground(FONDO);
        return grid;
    }

    private void mostrarContenido(JPanel panel) {
        contenedorDinamicoScroll.removeAll();
        contenedorDinamicoScroll.add(panel, BorderLayout.NORTH);
        contenedorDinamicoScroll.revalidate();
        contenedorDinamicoScroll.repaint();
    }

    // PÁGINA 2: Canciones
    private void mostrarVistaCanciones(String filtro) {
        JPanel grid = crearGrid();
        String q = filtro.toLowerCase();
        for (Cancion c : DatosCosmos.CANCIONES) {
            if (q.isEmpty() || c.getTitulo().toLowerCase().contains(q) || c.getArtista().toLowerCase().contains(q)) {
                grid.add(crearTarjetaCancion(c));
            }
        }
        mostrarContenido(grid);
    }

    // PÁGINA 3: Álbumes
    private void mostrarVistaAlbumes(String filtro) {
        JPanel grid = crearGrid();

        Map<String, Vector<Cancion>> porAlbum = new LinkedHashMap<>();
        for (Cancion c : DatosCosmos.CANCIONES) {
            if (filtro.isEmpty() || c.getAlbum().toLowerCase().contains(filtro.toLowerCase())) {
                if (!porAlbum.containsKey(c.getAlbum())) porAlbum.put(c.getAlbum(), new Vector<Cancion>());
                porAlbum.get(c.getAlbum()).add(c);
            }
        }

        for (Map.Entry<String, Vector<Cancion>> entry : porAlbum.entrySet()) {
            String album = entry.getKey();
            Vector<Cancion> pistas = entry.getValue();
            Cancion ref = pistas.get(0);

            JPanel card = crearTarjetaAgrupada(album, ref.getArtista(), pistas.size() + " canciones", ref.getRutaImagen());
            abrirDetalleAlClic(card, "Album", album, ref.getArtista(), ref.getRutaImagen(), pistas);
            grid.add(card);
        }
        mostrarContenido(grid);
    }

    // PÁGINA 5 y 6: Artistas
    private void mostrarVistaArtistas(String filtro) {
        JPanel grid = crearGrid();

        Map<String, Vector<Cancion>> porArtista = new LinkedHashMap<>();
        for (Cancion c : DatosCosmos.CANCIONES) {
            if (filtro.isEmpty() || c.getArtista().toLowerCase().contains(filtro.toLowerCase())) {
                if (!porArtista.containsKey(c.getArtista())) porArtista.put(c.getArtista(), new Vector<Cancion>());
                porArtista.get(c.getArtista()).add(c);
            }
        }

        for (Map.Entry<String, Vector<Cancion>> entry : porArtista.entrySet()) {
            String artista = entry.getKey();
            Vector<Cancion> pistas = entry.getValue();
            Cancion ref = pistas.get(0);

            JPanel card = crearTarjetaAgrupada(artista, "Artista verificado", pistas.size() + " pistas", ref.getRutaImagen());
            abrirDetalleAlClic(card, "Artista", artista, "Discografía en Cosmos", ref.getRutaImagen(), pistas);
            grid.add(card);
        }
        mostrarContenido(grid);
    }

    // PÁGINA 8: Playlists
    private void mostrarVistaPlaylists(String filtro) {
        JPanel grid = crearGrid();

        for (Map.Entry<String, Vector<Cancion>> entry : DatosCosmos.PLAYLISTS.entrySet()) {
            String nombrePl = entry.getKey();
            if (!filtro.isEmpty() && !nombrePl.toLowerCase().contains(filtro.toLowerCase())) continue;

            Vector<Cancion> pistas = entry.getValue();
            String rutaImg = pistas.isEmpty()
                    ? "COVER:" + nombrePl + ":#D6249F:#1A1A1A"
                    : pistas.get(0).getRutaImagen();

            JPanel card = crearTarjetaAgrupada(nombrePl, "Creada por " + nombreUsuario, pistas.size() + " canciones", rutaImg);
            abrirDetalleAlClic(card, "Playlist", nombrePl, nombreUsuario, rutaImg, pistas);
            grid.add(card);
        }
        mostrarContenido(grid);
    }

    private void abrirDetalleAlClic(JPanel card, final String tipo, final String titulo,
            final String subtitulo, final String rutaImg, final Vector<Cancion> pistas) {
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mostrarDetalleColeccion(tipo, titulo, subtitulo, rutaImg, pistas);
            }
        });
    }

    // PÁGINAS 4, 7, 9 y 10: Detalle de Álbum, Artista o Playlist
    private void mostrarDetalleColeccion(String tipo, String titulo, String subtitulo, String rutaImg, Vector<Cancion> canciones) {
        JPanel panelDetalle = new JPanel(new BorderLayout(0, 20));
        panelDetalle.setBackground(FONDO);

        JPanel header = new JPanel(new BorderLayout(20, 0));
        header.setBackground(CAMPO);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ROSA, 1),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        header.add(new JLabel(DatosCosmos.cargarIcono(rutaImg, 120, 120)), BorderLayout.WEST);

        JPanel infoHeader = new JPanel();
        infoHeader.setBackground(CAMPO);
        infoHeader.setLayout(new BoxLayout(infoHeader, BoxLayout.Y_AXIS));
        infoHeader.add(crearEtiqueta(tipo.toUpperCase(), ROSA, Font.BOLD, 13));
        infoHeader.add(Box.createVerticalStrut(6));
        infoHeader.add(crearEtiqueta(titulo, Color.WHITE, Font.BOLD, 26));
        infoHeader.add(Box.createVerticalStrut(6));
        infoHeader.add(crearEtiqueta(subtitulo + " • " + canciones.size() + " canciones", GRIS, Font.PLAIN, 14));

        header.add(infoHeader, BorderLayout.CENTER);
        panelDetalle.add(header, BorderLayout.NORTH);

        JPanel listaPistas = new JPanel();
        listaPistas.setBackground(FONDO);
        listaPistas.setLayout(new BoxLayout(listaPistas, BoxLayout.Y_AXIS));

        int index = 1;
        for (final Cancion c : canciones) {
            final JPanel fila = new JPanel(new BorderLayout(15, 0));
            fila.setBackground(CAMPO);
            fila.setMaximumSize(new Dimension(2000, 62));
            fila.setPreferredSize(new Dimension(600, 62));
            fila.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            fila.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JPanel izq = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
            izq.setOpaque(false);

            JPanel textos = new JPanel(new GridLayout(2, 1));
            textos.setOpaque(false);
            textos.add(crearEtiqueta(c.getTitulo(), Color.WHITE, Font.BOLD, 14));
            textos.add(crearEtiqueta(c.getArtista(), GRIS, Font.PLAIN, 12));

            izq.add(crearEtiqueta(String.valueOf(index++), ROSA, Font.BOLD, 15));
            izq.add(new JLabel(DatosCosmos.cargarIcono(c.getRutaImagen(), 40, 40)));
            izq.add(textos);

            fila.add(izq, BorderLayout.WEST);
            fila.add(crearEtiqueta(c.getDuracion(), ROSA, Font.BOLD, 13), BorderLayout.EAST);

            fila.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) { panelDerecho.cargarCancion(c); }
                @Override
                public void mouseEntered(MouseEvent e) { fila.setBackground(new Color(0x2A, 0x2A, 0x2A)); }
                @Override
                public void mouseExited(MouseEvent e) { fila.setBackground(CAMPO); }
            });

            listaPistas.add(fila);
            listaPistas.add(Box.createVerticalStrut(8));
        }

        panelDetalle.add(listaPistas, BorderLayout.CENTER);
        mostrarContenido(panelDetalle);
    }

    private JPanel crearTarjetaCancion(final Cancion c) {
        JPanel card = crearTarjetaAgrupada(c.getTitulo(), c.getArtista(), "Duración: " + c.getDuracion(), c.getRutaImagen());
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                panelDerecho.cargarCancion(c);
            }
        });
        return card;
    }

    private JPanel crearTarjetaAgrupada(String linea1, String linea2, String linea3, String rutaImagen) {
        final JPanel card = new JPanel(new BorderLayout(12, 0));
        card.setBackground(CAMPO);
        card.setPreferredSize(new Dimension(280, 95));
        card.setBorder(crearBorde(new Color(0x2E, 0x2E, 0x2E)));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.add(new JLabel(DatosCosmos.cargarIcono(rutaImagen, 70, 70)), BorderLayout.WEST);

        JPanel info = new JPanel(new GridLayout(3, 1, 0, 2));
        info.setOpaque(false);
        info.add(crearEtiqueta(linea1, Color.WHITE, Font.BOLD, 14));
        info.add(crearEtiqueta(linea2, GRIS, Font.PLAIN, 12));
        info.add(crearEtiqueta(linea3, ROSA, Font.BOLD, 12));
        card.add(info, BorderLayout.CENTER);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { card.setBorder(crearBorde(ROSA)); }
            @Override
            public void mouseExited(MouseEvent e) { card.setBorder(crearBorde(new Color(0x2E, 0x2E, 0x2E))); }
        });

        return card;
    }

    private javax.swing.border.Border crearBorde(Color color) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 1),
                BorderFactory.createEmptyBorder(10, 12, 10, 12));
    }
}