
import java.awt.Color;
import java.awt.Component;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import static javax.management.Query.value;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author ivan
 */
public class MainFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());

    private DefaultTableModel menuTableModel;
    private DefaultTableModel orderTableModel;
    private List<Product> products;
    private boolean hasDiscount;
    double discount;
    
    /**
     * Creates new form MainFrame
     */
    public MainFrame() throws FileNotFoundException {
        initComponents();
        
        hasDiscount = false;
        
        menuTableModel = new DefaultTableModel(
            new Object[]{"Dish", "Name", "Price"}, 0) {

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) {
                    return ImageIcon.class;
                }
                return String.class;
            }
        };
        menuTable.setModel(menuTableModel);
        menuTable.setRowHeight(120);
        orderTableModel = new DefaultTableModel(
            new Object[]{"Dish", "Name", "Price", "Amount", "Cost"}, 0) {

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) {
                    return ImageIcon.class;
                }
                return String.class;
            }
            @Override
            public void setValueAt(Object value, int row, int column) {
                if(Integer.parseInt(value.toString())<0){
                    super.setValueAt(0, row, column);
                    value = 0;
                }
                else
                    super.setValueAt(value, row, column);
                if (column == 3) {
                    try {
                        int quantity = Integer.parseInt(value.toString());
                        double price = (double) getValueAt(row, 2);
                        double total = quantity * price;

                        super.setValueAt(total, row, 4);
                    } catch (NumberFormatException e) {
                        super.setValueAt(0, row, 4);
                    }
                
                    double sum = 0;
                    for(int i = 0; i < orderTableModel.getRowCount(); ++i)
                        sum+=Double.parseDouble(orderTableModel.getValueAt(i, 4).toString());
                    scamProgressBar.setValue(Math.min(scamProgressBar.getMaximum(), (int)sum));
                    scamProgressBar.setString(String.valueOf((int)(100*scamProgressBar.getValue()/scamProgressBar.getMaximum())));
                    scamProgressBar.setStringPainted(true);
                }
            }
        };
        orderTable.setModel(orderTableModel);
        orderTable.setRowHeight(120);
        menuTable.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                JLabel label = (JLabel) super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);

                if (value instanceof ImageIcon) {
                    label.setIcon((ImageIcon) value);
                    label.setText(""); 
                    label.setHorizontalAlignment(JLabel.CENTER);
                } else {
                    label.setIcon(null);
                    label.setText(value != null ? value.toString() : "");
                }

                return label;
            }
        });
        
        orderTable.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                JLabel label = (JLabel) super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);

                if (value instanceof ImageIcon) {
                    label.setIcon((ImageIcon) value);
                    label.setText(""); 
                    label.setHorizontalAlignment(JLabel.CENTER);
                } else {
                    label.setIcon(null);
                    label.setText(value != null ? value.toString() : "");
                }

                return label;
            }
        });
        
        products = new ArrayList<Product>();
        
        try(FileReader fr = new FileReader("./resources/tables/menu.txt");
                BufferedReader br = new BufferedReader(fr)){
            int recordsCount = Integer.parseInt(br.readLine());
            for(int i = 0; i < recordsCount; ++i){
                int id = Integer.parseInt(br.readLine());
                String imagePath = br.readLine(), name = br.readLine();
                double price = Double.parseDouble(br.readLine());
                boolean hasAdditionalIngridients = Boolean.parseBoolean(br.readLine());
                String[] additionalIngridients;
                if(hasAdditionalIngridients)
                    additionalIngridients = (br.readLine()).split(",");
                else
                    additionalIngridients = null;
                products.add(new Product(id, imagePath, name, price, hasAdditionalIngridients, additionalIngridients));                
                menuTableModel.addRow(new Object[]{new ImageIcon(getClass().getResource("."+imagePath)), name, price});
            }
        }
        catch(IOException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        deliveryButtonGroup = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        menuTable = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        orderTable = new javax.swing.JTable();
        addToOrderButton = new javax.swing.JButton();
        deleteFromOrderButton = new javax.swing.JButton();
        orderSettingsButton = new javax.swing.JButton();
        createOrderButton = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        deliveryRadioButton = new javax.swing.JRadioButton();
        pickupRadioButton = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        scamProgressBar = new javax.swing.JProgressBar();
        jLabel3 = new javax.swing.JLabel();
        modeToggleButton = new javax.swing.JToggleButton();
        addToOrderErrorLabel = new javax.swing.JLabel();
        deleteOrderErrorLabel = new javax.swing.JLabel();
        orderSettingsErrorLabel = new javax.swing.JLabel();
        createOrderErrorLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(450, 550));

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 1, 20)); // NOI18N
        jLabel1.setText("Form order");

        menuTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Dish", "Name", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        menuTable.setColumnSelectionAllowed(true);
        menuTable.setShowGrid(false);
        menuTable.setShowVerticalLines(true);
        jScrollPane1.setViewportView(menuTable);
        menuTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        if (menuTable.getColumnModel().getColumnCount() > 0) {
            menuTable.getColumnModel().getColumn(2).setResizable(false);
        }

        jLabel2.setFont(new java.awt.Font("Liberation Sans", 1, 16)); // NOI18N
        jLabel2.setText("Menu");

        orderTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Dish", "Name", "Price", "Amount", "Cost"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.Double.class, java.lang.Integer.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, true, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        orderTable.setShowVerticalLines(true);
        orderTable.addPropertyChangeListener(this::orderTablePropertyChange);
        jScrollPane2.setViewportView(orderTable);

        addToOrderButton.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        addToOrderButton.setText("Add to order");
        addToOrderButton.addActionListener(this::addToOrderButtonActionPerformed);

        deleteFromOrderButton.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        deleteFromOrderButton.setText("Delete");
        deleteFromOrderButton.addActionListener(this::deleteFromOrderButtonActionPerformed);

        orderSettingsButton.setFont(new java.awt.Font("Liberation Sans", 1, 14)); // NOI18N
        orderSettingsButton.setText("Set up order");
        orderSettingsButton.addActionListener(this::orderSettingsButtonActionPerformed);

        createOrderButton.setFont(new java.awt.Font("Liberation Sans", 1, 18)); // NOI18N
        createOrderButton.setText("Create order");
        createOrderButton.addActionListener(this::createOrderButtonActionPerformed);

        jLabel4.setFont(new java.awt.Font("Liberation Sans", 1, 16)); // NOI18N
        jLabel4.setText("How to deliver");

        deliveryButtonGroup.add(deliveryRadioButton);
        deliveryRadioButton.setSelected(true);
        deliveryRadioButton.setText("Delivery");

        deliveryButtonGroup.add(pickupRadioButton);
        pickupRadioButton.setText("Pickup");
        pickupRadioButton.addItemListener(this::pickupRadioButtonItemStateChanged);

        jLabel5.setFont(new java.awt.Font("Liberation Sans", 1, 16)); // NOI18N
        jLabel5.setText("Free delivery from 50$");

        scamProgressBar.setMaximum(50);
        scamProgressBar.setToolTipText("Продукт за 1 рубль от 500 рублей");
        scamProgressBar.setName(""); // NOI18N

        jLabel3.setFont(new java.awt.Font("Liberation Sans", 1, 16)); // NOI18N
        jLabel3.setText("Order");

        modeToggleButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/resources/images/mode1.png"))); // NOI18N
        modeToggleButton.addActionListener(this::modeToggleButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(createOrderButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(createOrderErrorLabel)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 888, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(addToOrderErrorLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(addToOrderButton))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(modeToggleButton))
                            .addComponent(jScrollPane2)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(deliveryRadioButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(pickupRadioButton))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(orderSettingsButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(orderSettingsErrorLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(deleteOrderErrorLabel)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(deleteFromOrderButton))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(scamProgressBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(modeToggleButton))
                .addGap(0, 0, 0)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(addToOrderButton)
                            .addComponent(addToOrderErrorLabel)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(deleteFromOrderButton)
                    .addComponent(orderSettingsButton)
                    .addComponent(deleteOrderErrorLabel)
                    .addComponent(orderSettingsErrorLabel))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(deliveryRadioButton)
                    .addComponent(pickupRadioButton))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(scamProgressBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(createOrderButton)
                    .addComponent(createOrderErrorLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addToOrderButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addToOrderButtonActionPerformed
        int[] selectedIndexes = menuTable.getSelectedRows();
        if (selectedIndexes.length != 0)
        {
            for(int i : selectedIndexes)
            {
                if(products.get(i).HasAdditionalIngridients()){
                    switch(products.get(i).Id()/10){
                        case 1 -> new BurgerFrame(products.get(i)).setVisible(true);
                        case 3 -> new ColdDrinkFrame(products.get(i)).setVisible(true);
                        case 4 -> new CoffeeFrame(products.get(i)).setVisible(true);
                    }
                }
                orderTableModel.addRow(new Object[]{menuTable.getValueAt(i, 0), menuTable.getValueAt(i, 1), menuTable.getValueAt(i, 2), 1, menuTable.getValueAt(i, 2)});
            }
        }
        double sum = 0;
        for(int i = 0; i < orderTableModel.getRowCount(); ++i)
            sum+=Double.parseDouble(orderTableModel.getValueAt(i, 4).toString());
        scamProgressBar.setValue(Math.min(scamProgressBar.getMaximum(), (int)sum));
        scamProgressBar.setString(String.valueOf((int)(100*scamProgressBar.getValue()/scamProgressBar.getMaximum())));
        scamProgressBar.setStringPainted(true);
    }//GEN-LAST:event_addToOrderButtonActionPerformed

    private void deleteFromOrderButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteFromOrderButtonActionPerformed
        int[] selectedIndexes = orderTable.getSelectedRows();
        if (selectedIndexes.length != 0)
        {
            for(int i : selectedIndexes)
            {
                orderTableModel.removeRow(i);
            }
        }
        double sum = 0;
        for(int i = 0; i < orderTableModel.getRowCount(); ++i)
            sum+=Double.parseDouble(orderTableModel.getValueAt(i, 4).toString());
        scamProgressBar.setValue(Math.min(scamProgressBar.getMaximum(), (int)sum));
        scamProgressBar.setString(String.valueOf((int)(100*scamProgressBar.getValue()/scamProgressBar.getMaximum())));
        scamProgressBar.setStringPainted(true);
    }//GEN-LAST:event_deleteFromOrderButtonActionPerformed

    private void orderSettingsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderSettingsButtonActionPerformed
        int[] selectedIndexes = orderTable.getSelectedRows();
        if (selectedIndexes.length != 0)
        {
            for(int i : selectedIndexes)
            {
                String name = orderTableModel.getValueAt(i, 1).toString();
                int ind = -1;
                for(int j = 0; j < products.size() && ind < 0; ++j)
                    if(products.get(j).name() == name)
                        ind = j;
                if(products.get(ind).HasAdditionalIngridients()){
                    switch(products.get(ind).Id()/10){
                        case 1 -> new BurgerFrame(products.get(ind)).setVisible(true);
                        case 3 -> new ColdDrinkFrame(products.get(ind)).setVisible(true);
                        case 4 -> new CoffeeFrame(products.get(ind)).setVisible(true);
                    }
                }
            }
        }
    }//GEN-LAST:event_orderSettingsButtonActionPerformed

    private void modeToggleButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modeToggleButtonActionPerformed
        if (modeToggleButton.isSelected())
        {
            jLabel1.setForeground(Color.white);
            jLabel2.setForeground(Color.white);
            jLabel3.setForeground(Color.white);
            jLabel4.setForeground(Color.white);
            jLabel5.setForeground(Color.white);
            menuTable.setForeground(Color.white);
            orderTable.setForeground(Color.white);
            addToOrderButton.setForeground(Color.white);
            orderSettingsButton.setForeground(Color.white);
            deleteFromOrderButton.setForeground(Color.white);
            deliveryRadioButton.setForeground(Color.white);
            pickupRadioButton.setForeground(Color.white);
            createOrderButton.setForeground(Color.white);
            getContentPane().setBackground(new Color(60, 63, 65));
            modeToggleButton.setBackground(new Color(78, 80, 82));
            modeToggleButton.setIcon(new ImageIcon(getClass().getResource("./resources/images/mode2.png")));
            menuTable.setBackground(new Color(70,73,75));
            orderTable.setBackground(new Color(70,73,75));
//            JTableHeader header = menuTable.getTableHeader();
//
//            header.setDefaultRenderer(new DefaultTableCellRenderer() {
//                @Override
//                public Component getTableCellRendererComponent(JTable table, Object value,
//                        boolean isSelected, boolean hasFocus, int row, int column) {
//
//                    JLabel label = (JLabel) super.getTableCellRendererComponent(
//                        table, value, isSelected, hasFocus, row, column);
//
//                    label.setBackground(new Color(78, 80, 82));
//                    label.setForeground(Color.white);
//
//                    label.setOpaque(true);   
////                    label.setHorizontalAlignment(JLabel.CENTER);
//                    return label;
//                }
//            });
            jScrollPane1.getViewport().setBackground(new Color(60, 63, 65));
//
//            header = orderTable.getTableHeader();
//            header.setDefaultRenderer(new DefaultTableCellRenderer() {
//                @Override
//                public Component getTableCellRendererComponent(JTable table, Object value,
//                        boolean isSelected, boolean hasFocus, int row, int column) {
//
//                    JLabel label = (JLabel) super.getTableCellRendererComponent(
//                        table, value, isSelected, hasFocus, row, column);
//
//                    label.setBackground(new Color(78, 80, 82));
//                    label.setForeground(Color.white);
//
//                    label.setOpaque(true);   
////                    label.setHorizontalAlignment(JLabel.CENTER);
//                    return label;
//                }
//            });
            jScrollPane2.getViewport().setBackground(new Color(60, 63, 65));
            
            addToOrderButton.setBackground(new Color(78, 80, 82));
            orderSettingsButton.setBackground(new Color(78, 80, 82));
            deleteFromOrderButton.setBackground(new Color(78, 80, 82));
            createOrderButton.setBackground(new Color(78, 80, 82));
        }
        else
        {
            jLabel1.setForeground(Color.black);
            jLabel2.setForeground(Color.black);
            jLabel3.setForeground(Color.black);
            jLabel4.setForeground(Color.black);
            jLabel5.setForeground(Color.black);
            menuTable.setForeground(Color.black);
            orderTable.setForeground(Color.black);
            addToOrderButton.setForeground(Color.black);
            orderSettingsButton.setForeground(Color.black);
            deleteFromOrderButton.setForeground(Color.black);
            deliveryRadioButton.setForeground(Color.black);
            pickupRadioButton.setForeground(Color.black);
            createOrderButton.setForeground(Color.black);
            getContentPane().setBackground(new Color(242, 242, 242));
            modeToggleButton.setBackground(new Color(255,255,255));
            modeToggleButton.setIcon(new ImageIcon(getClass().getResource("./resources/images/mode1.png")));
            menuTable.setBackground(new Color(255,255,255));
            orderTable.setBackground(new Color(255,255,255));
//            JTableHeader header = menuTable.getTableHeader();
//
//            header.setDefaultRenderer(new DefaultTableCellRenderer() {
//                @Override
//                public Component getTableCellRendererComponent(JTable table, Object value,
//                        boolean isSelected, boolean hasFocus, int row, int column) {
//
//                    JLabel label = (JLabel) super.getTableCellRendererComponent(
//                        table, value, isSelected, hasFocus, row, column);
//
//                    label.setBackground(new Color(255,255,255));
//                    label.setForeground(Color.black);
//
//                    label.setOpaque(true);   
////                    label.setHorizontalAlignment(JLabel.CENTER);
//                    return label;
//                }
//            });
            jScrollPane1.getViewport().setBackground(new Color(255,255,255));
//
//            header = orderTable.getTableHeader();
//            header.setDefaultRenderer(new DefaultTableCellRenderer() {
//                @Override
//                public Component getTableCellRendererComponent(JTable table, Object value,
//                        boolean isSelected, boolean hasFocus, int row, int column) {
//
//                    JLabel label = (JLabel) super.getTableCellRendererComponent(
//                        table, value, isSelected, hasFocus, row, column);
//
//                    label.setBackground(new Color(255,255,255));
//                    label.setForeground(Color.black);
//
//                    label.setOpaque(true);   
////                    label.setHorizontalAlignment(JLabel.CENTER);
//                    return label;
//                }
//            });
            jScrollPane2.getViewport().setBackground(new Color(255,255,255));
            
            addToOrderButton.setBackground(new Color(255,255,255));
            orderSettingsButton.setBackground(new Color(255,255,255));
            deleteFromOrderButton.setBackground(new Color(255,255,255));
            createOrderButton.setBackground(new Color(255,255,255));
        }
    }//GEN-LAST:event_modeToggleButtonActionPerformed

    private void pickupRadioButtonItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_pickupRadioButtonItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_pickupRadioButtonItemStateChanged

    private void orderTablePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_orderTablePropertyChange
        System.out.println("logged");
    }//GEN-LAST:event_orderTablePropertyChange

    private void createOrderButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createOrderButtonActionPerformed
        String order_id = UUID.randomUUID().toString();
        try(FileWriter fw = new FileWriter("./resources/orders/"+order_id+"_order.txt")){
            fw.write(orderTable.getRowCount()+"\n");
            for(int i = 0; i < orderTable.getRowCount(); ++i)
            {
                int ind = -1;
                for(int j = 0; j < products.size() && ind < 0; ++j)
                    if(products.get(j).name() == orderTableModel.getValueAt(i, 1).toString())
                        ind = j;
                fw.write(products.get(ind).name()+"\n");
//                fw.write(orderTableModelgetValueAt(i, 3).toString()+"\n");
                if(products.get(ind).HasAdditionalIngridients())
                {
                    Boolean[] additionalIngridiesntsChecked = products.get(ind).AdditionalIngridientsChecked();
                    String[] additionalIngridients = products.get(ind).AdditionalIngridients();
                    for(int j = 0; j < additionalIngridiesntsChecked.length; ++j)
                    {
                        if(additionalIngridiesntsChecked[j]){
                            fw.write(additionalIngridients[j]+"\n");
                        }
                    }
                }
                fw.write(orderTableModel.getValueAt(i, 3).toString()+"\n");
            }
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
    }//GEN-LAST:event_createOrderButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            try {
                new MainFrame().setVisible(true);
            } catch (FileNotFoundException ex) {
                System.getLogger(MainFrame.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addToOrderButton;
    private javax.swing.JLabel addToOrderErrorLabel;
    private javax.swing.JButton createOrderButton;
    private javax.swing.JLabel createOrderErrorLabel;
    private javax.swing.JButton deleteFromOrderButton;
    private javax.swing.JLabel deleteOrderErrorLabel;
    private javax.swing.ButtonGroup deliveryButtonGroup;
    private javax.swing.JRadioButton deliveryRadioButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable menuTable;
    private javax.swing.JToggleButton modeToggleButton;
    private javax.swing.JButton orderSettingsButton;
    private javax.swing.JLabel orderSettingsErrorLabel;
    private javax.swing.JTable orderTable;
    private javax.swing.JRadioButton pickupRadioButton;
    private javax.swing.JProgressBar scamProgressBar;
    // End of variables declaration//GEN-END:variables
}
