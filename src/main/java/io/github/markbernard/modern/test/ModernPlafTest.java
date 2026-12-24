/**
 * The MIT License (MIT)
 * Copyright (c) 2026 Mark Bernard
 * 
 * Permission is hereby granted, free of charge, to any person obtaining a copy of 
 * this software and associated documentation files (the "Software"), to deal in the 
 * Software without restriction, including without limitation the rights to use, copy, 
 * modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, 
 * and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 * 
 * The above copyright notice and this permission notice shall be included in all copies or 
 * substantial portions of the Software.
 * 
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, 
 * INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR 
 * PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE 
 * FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR 
 * OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.markbernard.modern.test;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.Date;

import javax.imageio.ImageIO;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JEditorPane;
import javax.swing.JFileChooser;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JPopupMenu;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.JTree;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;

import io.github.markbernard.modern.ModernLookAndFeel;

/**
 * 
 * @author Mark Bernard
 */
public class ModernPlafTest {
    private JPopupMenu filePopup;
    
    /**
     * @param parent
     * @throws IOException 
     */
    public ModernPlafTest(final JFrame parent) throws IOException {
        JMenuBar bar = new JMenuBar();
        parent.setJMenuBar(bar);
        
        JMenu file = new JMenu("File");
        bar.add(file);
        file.setMnemonic(KeyEvent.VK_F);
        JMenuItem fileNew = new JMenuItem("New");
        file.add(fileNew);
        fileNew.setMnemonic(KeyEvent.VK_N);
        JMenuItem fileSave = new JMenuItem("Save");
        file.add(fileSave);
        fileSave.setMnemonic(KeyEvent.VK_S);
        file.addSeparator();
        JCheckBoxMenuItem fileWordWrap = new JCheckBoxMenuItem("Word Wrap");
        file.add(fileWordWrap);
        fileWordWrap.setMnemonic(KeyEvent.VK_W);
        file.addSeparator();
        JRadioButtonMenuItem fileRadio1 = new JRadioButtonMenuItem("Radio 1");
        file.add(fileRadio1);
        fileRadio1.setMnemonic(KeyEvent.VK_1);
        JRadioButtonMenuItem fileRadio2 = new JRadioButtonMenuItem("Radio 2");
        file.add(fileRadio2);
        fileRadio2.setMnemonic(KeyEvent.VK_2);
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(fileRadio1);
        buttonGroup.add(fileRadio2);
        file.addSeparator();
        JMenuItem fileExit = new JMenuItem("Exit");
        file.add(fileExit);
        fileExit.setMnemonic(KeyEvent.VK_X);
        fileExit.addActionListener((ActionEvent e) -> System.exit(0) );

        JPanel mainPanel = new JPanel(new BorderLayout());
        parent.setContentPane(mainPanel);

        JToolBar toolBar = new JToolBar();
        mainPanel.add(toolBar, BorderLayout.NORTH);
        JButton fileOpen = new JButton(new ImageIcon(ImageIO.read(getClass().getResourceAsStream("/io/github/markbernard/modern/icons/folder-24.png"))));
        fileOpen.addActionListener((ActionEvent e) -> {
            new Thread(() -> {
                JFileChooser fv = new JFileChooser("C:/Users/mark/Documents");
                fv.showOpenDialog(parent);
            }).start();
        });
        toolBar.add(fileOpen);
        JButton color = new JButton(new ImageIcon(ImageIO.read(getClass().getResourceAsStream("/io/github/markbernard/modern/icons/downloads-24.png"))));
        color.addActionListener((ActionEvent e) -> {
            JColorChooser.showDialog(parent, "Select Color", Color.RED);
        });
        toolBar.add(color);
        toolBar.addSeparator();
        JButton optionMessage = new JButton(new ImageIcon(ImageIO.read(getClass().getResourceAsStream("/io/github/markbernard/modern/icons/documents-24.png"))));
        optionMessage.addActionListener((ActionEvent e) -> {
            JOptionPane.showConfirmDialog(parent, "This is a test of the option pane.", "Test Option Pane", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.ERROR_MESSAGE);
        });
        toolBar.add(optionMessage);
        toolBar.add(new JButton(new ImageIcon(ImageIO.read(getClass().getResourceAsStream("/io/github/markbernard/modern/icons/home-24.png")))));
        
        filePopup = new JPopupMenu("File Popup");
        bar.add(filePopup);
        JMenuItem fileNewPopup = new JMenuItem("New");
        filePopup.add(fileNewPopup);
        fileNewPopup.setMnemonic(KeyEvent.VK_N);
        JMenuItem fileSavePopup = new JMenuItem("Save");
        filePopup.add(fileSavePopup);
        fileSavePopup.setMnemonic(KeyEvent.VK_S);
        filePopup.addSeparator();
        JCheckBoxMenuItem fileWordWrapPopup = new JCheckBoxMenuItem("Word Wrap");
        filePopup.add(fileWordWrapPopup);
        fileWordWrapPopup.setMnemonic(KeyEvent.VK_W);
        toolBar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON3) {
                    filePopup.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        JTabbedPane tabPane = new JTabbedPane();
        mainPanel.add(tabPane, BorderLayout.CENTER);
        
        tabPane.addTab("Tab 1", createTab1());
        tabPane.addTab("Tab 2", createTab2());
        tabPane.addTab("Tab 3", createTab3());
        tabPane.addTab("Tab 4", createTab4());
        tabPane.addTab("Tab 5", createTab5());
        tabPane.addTab("Tab 6", createTab6());
        tabPane.addTab("Tab 7", createTab7());
    }
    
    private JPanel createTab1() {
        JPanel topPanel = new JPanel(new GridLayout(0, 1));
        
        JPanel labelPanel = new JPanel(new FlowLayout());
        topPanel.add(labelPanel);
        JLabel l1 = new JLabel("Test Label 1");
        labelPanel.add(l1);
        JLabel l2 = new JLabel("Test Label 2");
        l2.setEnabled(false);
        labelPanel.add(l2);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        topPanel.add(buttonPanel);
        final JButton b1 = new JButton("Test Button 1");
        buttonPanel.add(b1);
        b1.setToolTipText("lorem ipsum dolor sit amet consectetur adipiscing elit occaecat non tempore optio id est enim nisi omnis corrupti temporibus facere");
        JButton b2 = new JButton("Test Button 2");
        b2.setEnabled(false);
        buttonPanel.add(b2);
        final JToggleButton tb = new JToggleButton("Test Toggle Button");
        tb.setEnabled(true);
        buttonPanel.add(tb);
        
        JPanel checkboxPanel = new JPanel(new FlowLayout());
        topPanel.add(checkboxPanel);
        JCheckBox c1 = new JCheckBox("Checkbox 1");
        checkboxPanel.add(c1);
        JCheckBox c2 = new JCheckBox("Checkbox 2");
        c2.setSelected(true);
        checkboxPanel.add(c2);
        JCheckBox c3 = new JCheckBox("Checkbox 3");
        c3.setEnabled(false);
        checkboxPanel.add(c3);
        JCheckBox c4 = new JCheckBox("Checkbox 4");
        c4.setSelected(true);
        c4.setEnabled(false);
        checkboxPanel.add(c4);

        JPanel radioButtonPanel = new JPanel(new FlowLayout());
        topPanel.add(radioButtonPanel);
        ButtonGroup bg1 = new ButtonGroup();
        JRadioButton r1 = new JRadioButton("Radio button 1");
        bg1.add(r1);
        radioButtonPanel.add(r1);
        JRadioButton r2 = new JRadioButton("Radio button 2");
        bg1.add(r2);
        r2.setSelected(true);
        radioButtonPanel.add(r2);
        ButtonGroup bg2 = new ButtonGroup();
        JRadioButton r3 = new JRadioButton("Radio button 3");
        bg2.add(r3);
        r3.setEnabled(false);
        radioButtonPanel.add(r3);
        JRadioButton r4 = new JRadioButton("Radio button 4");
        bg2.add(r4);
        r4.setSelected(true);
        r4.setEnabled(false);
        radioButtonPanel.add(r4);
        
        JPanel textFieldPanel = new JPanel(new FlowLayout());
        topPanel.add(textFieldPanel);
        textFieldPanel.add(new JTextField(40));

        JPanel passwordFieldPanel = new JPanel(new FlowLayout());
        topPanel.add(passwordFieldPanel);
        passwordFieldPanel.add(new JPasswordField(40));

        JPanel formattedTextFieldPanel = new JPanel(new FlowLayout());
        topPanel.add(formattedTextFieldPanel);
        formattedTextFieldPanel.add(new JFormattedTextField(new Date()));

        return topPanel;
    }
    
    private JPanel createTab2() {
        JPanel tabPanel = new JPanel(new BorderLayout());
        
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        tabPanel.add(split, BorderLayout.CENTER);
        
        JPanel leftPanel = new JPanel(new BorderLayout());
        split.add(leftPanel, JSplitPane.LEFT);
        JScrollPane leftScroll = new JScrollPane(new JTree());
        leftPanel.add(leftScroll, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout());
        split.add(rightPanel, JSplitPane.RIGHT);
        JScrollPane rightScroll = new JScrollPane(new JTable(30, 10));
        rightPanel.add(rightScroll, BorderLayout.CENTER);
        
        return tabPanel;
    }

    private JPanel createTab3() {
        JPanel tabPanel = new JPanel(new BorderLayout());

        JDesktopPane dp = new JDesktopPane();
        tabPanel.add(dp, BorderLayout.CENTER);
        JInternalFrame jif = new JInternalFrame("Test Internal Frame", true, true, true, true);
        dp.add(jif);
        jif.setBounds(0, 0, 400, 300);
        jif.setVisible(true);
        
        return tabPanel;
    }

    private JPanel createTab4() {
        JPanel tabPanel = new JPanel(new BorderLayout());
        
        JPanel widgetPanel = new JPanel(new GridLayout(0, 1));
        tabPanel.add(widgetPanel, BorderLayout.NORTH);

        JPanel comboPanel = new JPanel(new FlowLayout());
        widgetPanel.add(comboPanel);
        JComboBox<String> cb = new JComboBox<>(new String[] {"One", "Two", "Three", "Four", "Five"});
        comboPanel.add(cb);
        cb.setEditable(true);
        
        JPanel spinnerPanel = new JPanel(new FlowLayout());
        widgetPanel.add(spinnerPanel);
        final JSpinner spinner = new JSpinner(new SpinnerNumberModel(10, 0, 100, 1));
        spinnerPanel.add(spinner);

        JPanel sliderPanel = new JPanel(new FlowLayout());
        widgetPanel.add(sliderPanel);
        final JSlider slider = new JSlider(0, 100, 10);
        sliderPanel.add(slider);
        
        JPanel progressPanel = new JPanel(new FlowLayout());
        widgetPanel.add(progressPanel);
        JProgressBar pb = new JProgressBar(0, 100);
        pb.setValue(10);
        progressPanel.add(pb);

        spinner.addChangeListener((ChangeEvent e) -> {
            slider.setValue(Integer.valueOf(((Integer) spinner.getValue()).intValue()));
            pb.setValue(Integer.valueOf(((Integer) spinner.getValue()).intValue()));
        });

        slider.addChangeListener((ChangeEvent e) -> {
            spinner.setValue(Integer.valueOf(((Integer) slider.getValue()).intValue()));
            pb.setValue(Integer.valueOf(((Integer) slider.getValue()).intValue()));
        });

        JPanel listPanel = new JPanel(new FlowLayout());
        tabPanel.add(listPanel, BorderLayout.CENTER);
        JList<String> list = new JList<>(new String[] {"One", "Two", "Three", "Four", "Five"});
        list.setVisibleRowCount(3);
        list.setSelectedIndex(1);
        JScrollPane pane = new JScrollPane(list);
        listPanel.add(pane);
        
        return tabPanel;
    }

    private JPanel createTab5() {
        JPanel tabPanel = new JPanel(new BorderLayout());
        
        JTextArea ta = new JTextArea("Text Area");
        ta.setSize(80, 10);
        JScrollPane scroll = new JScrollPane(ta);
        tabPanel.add(scroll, BorderLayout.CENTER);
        
        return tabPanel;
    }
    
    private JPanel createTab6() {
        JPanel tabPanel = new JPanel(new BorderLayout());
        
        JTextPane tp = new JTextPane();
        tp.setSize(80, 10);
        tp.setText("Text Pane");
        JScrollPane scroll = new JScrollPane(tp);
        tabPanel.add(scroll, BorderLayout.CENTER);
        
        return tabPanel;
    }
    
    private JPanel createTab7() {
        JPanel tabPanel = new JPanel(new BorderLayout());
        
        JEditorPane ep = new JEditorPane("text/plain", "Text Pane");
        ep.setSize(80, 10);
        JScrollPane scroll = new JScrollPane(ep);
        tabPanel.add(scroll, BorderLayout.CENTER);
        
        return tabPanel;
    }
    
    /**
     * @param args
     * @throws Exception 
     */
    public static void main(String... args) throws Exception {
        ModernLookAndFeel.install(ModernLookAndFeel.Theme.LIGHT);
        JFrame f = new JFrame("PLAF Test");
        f.setBounds(0, 0, 800, 600);
        new ModernPlafTest(f);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
