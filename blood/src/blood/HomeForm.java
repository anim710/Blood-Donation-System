package blood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomeForm extends JFrame {
    public HomeForm() {
        setTitle("BloodBank Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setContentPane(new JPanel() {
            private Image background = new ImageIcon(getClass().getResource("home.jpg")).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }

            private static final long serialVersionUID = 1L;
        });

        createMenuBar();
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu donorsMenu = new JMenu("Donors");
        donorsMenu.setForeground(Color.RED);
        donorsMenu.setIcon(new ImageIcon(getClass().getResource("donors.png")));

        JMenuItem updateItem = new JMenuItem("Update");
        JMenuItem deleteItem = new JMenuItem("Delete");
        JMenuItem addItem = new JMenuItem("Add");
        JMenuItem detailsItem = new JMenuItem("Details");

        updateItem.setForeground(Color.CYAN);
        deleteItem.setForeground(Color.CYAN);
        addItem.setForeground(Color.CYAN);
        detailsItem.setForeground(Color.CYAN);

        updateItem.setIcon(new ImageIcon(getClass().getResource("update.png")));
        deleteItem.setIcon(new ImageIcon(getClass().getResource("delete.png")));
        addItem.setIcon(new ImageIcon(getClass().getResource("add.png")));
        detailsItem.setIcon(new ImageIcon(getClass().getResource("details.png")));

        updateItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new UpdateDonorForm().setVisible(true);
            }
        });

        deleteItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new DeleteDonorForm().setVisible(true);
            }
        });

        addItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddDonorForm().setVisible(true);
            }
        });
        detailsItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new DonorDetailsForm().setVisible(true);
            }
        });

        donorsMenu.add(updateItem);
        donorsMenu.add(deleteItem);
        donorsMenu.add(addItem);
        donorsMenu.add(detailsItem);

        JMenu searchMenu = new JMenu("Search");
        searchMenu.setForeground(Color.RED);
        searchMenu.setIcon(new ImageIcon(getClass().getResource("search.png")));

        JMenuItem searchByGroupItem = new JMenuItem("SearchByGroup");
        JMenuItem availableDonorsItem = new JMenuItem("AvailableDonors");

        searchByGroupItem.setForeground(Color.CYAN);
        availableDonorsItem.setForeground(Color.CYAN);

        searchByGroupItem.setIcon(new ImageIcon(getClass().getResource("searchg.png")));
        availableDonorsItem.setIcon(new ImageIcon(getClass().getResource("avdonor.png")));

        searchByGroupItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SearchBloodForm().setVisible(true);
            }
        });

        availableDonorsItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AvailableDonorsForm().setVisible(true);
            }
        });

        searchMenu.add(searchByGroupItem);
        searchMenu.add(availableDonorsItem);

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setForeground(Color.RED);
        exitItem.setIcon(new ImageIcon(getClass().getResource("exit.png")));

        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(null, "Do you really want to exit the application?", "Exit", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        menuBar.add(donorsMenu);
        menuBar.add(searchMenu);
        menuBar.add(exitItem);

        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HomeForm().setVisible(true);
        });
    }
    private static final long serialVersionUID = 1L;
}
