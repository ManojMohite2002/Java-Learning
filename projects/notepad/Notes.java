public class Notes {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            var window = new javax.swing.JFrame("Notes · UTF-8");
            var area = new javax.swing.JTextArea(24,64);
            var controls = new javax.swing.JPanel();
            for (String label : new String[]{"Open","Save as"}) {
                var button = new javax.swing.JButton(label);
                controls.add(button);
                button.addActionListener(event -> {
                    var chooser = new javax.swing.JFileChooser();
                    boolean open = label.equals("Open");
                    if (open && !area.getText().isEmpty() && javax.swing.JOptionPane.showConfirmDialog(
                            window,"Replace the current text?","Open",javax.swing.JOptionPane.YES_NO_OPTION) != 0) return;
                    int result = open ? chooser.showOpenDialog(window) : chooser.showSaveDialog(window);
                    if (result != javax.swing.JFileChooser.APPROVE_OPTION) return;
                    var path = chooser.getSelectedFile().toPath();
                    try {
                        if (open) area.setText(java.nio.file.Files.readString(path));
                        else java.nio.file.Files.writeString(path, area.getText(), java.nio.file.StandardOpenOption.CREATE_NEW);
                    } catch (java.io.IOException error) {
                        javax.swing.JOptionPane.showMessageDialog(window,error.toString());
                    }
                });
            }
            window.add(controls,"North");
            window.add(new javax.swing.JScrollPane(area));
            window.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
            window.pack();
            window.setVisible(true);
        });
    }
}
