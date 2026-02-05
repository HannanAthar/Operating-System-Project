import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.util.concurrent.LinkedBlockingQueue;

class StyledButtonUI extends BasicButtonUI {
    @Override
    public void installUI(JComponent c) {
        super.installUI(c);
        AbstractButton button = (AbstractButton) c;
        button.setOpaque(false);
        button.setBorder(new EmptyBorder(15, 30, 15, 30));
    }

    @Override
    public void paint(Graphics g, JComponent c) {
        AbstractButton b = (AbstractButton) c;
        paintBackground(g, b, b.getModel().isPressed() ? 2 : 0);
        super.paint(g, c);
    }

    private void paintBackground(Graphics g, JComponent c, int yOffset) {
        Dimension size = c.getSize();
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(c.getBackground().darker());
        g.fillRoundRect(0, yOffset, size.width, size.height - yOffset, 10, 10);
        g.setColor(c.getBackground());
        g.fillRoundRect(0, yOffset, size.width, size.height + yOffset - 5, 10, 10);
    }
}

class Scheduler {
    private Queue<PCB> jobQueue;
    private Queue<PCB> readyQueue;
    private Queue<PCB> suspendedQueue;

    public Scheduler() {
        jobQueue = new LinkedList<>();
        readyQueue = new LinkedBlockingQueue<>();
        suspendedQueue = new LinkedList<>();
    }

    // High-Level Scheduler
    public void jobScheduling() {
        while (!jobQueue.isEmpty()) {
            PCB process = jobQueue.poll();
            if (process != null) {
                readyQueue.add(process);
                process.setState("Ready");
                log("Job Scheduled to Ready Queue: " + process);
            }
        }
    }

    // Medium-Level Scheduler
    public void manageSuspendedProcesses() {
        while (!suspendedQueue.isEmpty()) {
            PCB process = suspendedQueue.poll();
            if (process != null) {
                readyQueue.add(process);
                process.setState("Ready");
                log("Process moved from Suspended to Ready: " + process);
            }
        }
    }

    // Low-Level Scheduler (Dispatcher)
    public void dispatchProcess() {
        PCB process = readyQueue.poll();
        if (process != null) {
            process.setState("Running");
            log("Process Dispatched to CPU: " + process);
            // Simulate process execution (for demonstration purposes only)
            simulateProcessExecution(process);
        } else {
            log("No process in Ready Queue to Dispatch.");
        }
    }

    private void simulateProcessExecution(PCB process) {
        try {
            Thread.sleep(1000); // Simulate process execution with a 1-second delay
            process.setState("Terminated");
            log("Process Execution Completed: " + process);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log("Process Execution Interrupted: " + process);
        }
    }

    public void addJob(PCB process) {
        jobQueue.add(process);
        log("New Job Added to Job Queue: " + process);
    }

    public void suspendProcess(PCB process) {
        suspendedQueue.add(process);
        process.setState("Suspended");
        log("Process Suspended: " + process);
    }

    private void log(String message) {
        System.out.println(message); // Replace with logArea in GUI if needed
    }
}

class PCB {
    private static int processCounter = 0;

    private int processID;
    private String state;
    private String owner;
    private int priority;
    private int memoryRequirements;
    private int arrivalTime;
    private int burstTime;
    private int completionTime;
    private int turnaroundTime;
    private int waitingTime;
    private int responseTime;

    public PCB(String owner, int priority, int memoryRequirements, int arrivalTime, int burstTime) {
        this.processID = ++processCounter;
        this.state = "New";
        this.owner = owner;
        this.priority = priority;
        this.memoryRequirements = memoryRequirements;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
    }

    public int getProcessID() {
        return processID;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getOwner() {
        return owner;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getMemoryRequirements() {
        return memoryRequirements;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getBurstTime() {
        return burstTime;
    }

    public void setBurstTime(int burstTime) {
        this.burstTime = burstTime;
    }

    public int getCompletionTime() {
        return completionTime;
    }

    public void setCompletionTime(int completionTime) {
        this.completionTime = completionTime;
    }

    public int getTurnaroundTime() {
        return turnaroundTime;
    }

    public void setTurnaroundTime(int turnaroundTime) {
        this.turnaroundTime = turnaroundTime;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }

    public int getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(int responseTime) {
        this.responseTime = responseTime;
    }

    @Override
    public String toString() {
        return "PCB{" +
                "processID=" + processID +
                ", state='" + state + '\'' +
                ", owner='" + owner + '\'' +
                ", priority=" + priority +
                ", memoryRequirements=" + memoryRequirements +
                ", arrivalTime=" + arrivalTime +
                ", burstTime=" + burstTime +
                '}';
    }
}

class BackgroundPanel extends JPanel {
    private Image backgroundImage;
    private Color backgroundColor;

    public BackgroundPanel(String imagePath) {
        backgroundImage = new ImageIcon(imagePath).getImage();
        backgroundColor = null;
    }

    public void setBackgroundImage(String imagePath) {
        this.backgroundImage = new ImageIcon(imagePath).getImage();
        this.backgroundColor = null;
        repaint();
    }

    public void setBackgroundColor(Color color) {
        this.backgroundColor = color;
        this.backgroundImage = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            int x = (getWidth() - backgroundImage.getWidth(this)) / 2;
            int y = (getHeight() - backgroundImage.getHeight(this)) / 2;
            g.drawImage(backgroundImage, x, y, this);
        } else if (backgroundColor != null) {
            g.setColor(backgroundColor);
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}

class OSDashboard extends JFrame {

    private CardLayout cardLayout;
    private JPanel stackedPanel;
    private JPanel mainDashboard;
    private JPanel processManager;
    private JPanel memoryManagementPanel;
    private JPanel configurationMenu;
    private JTextArea logArea;
    private JTextField framesField, referenceStringField;
    private JTextArea outputArea;
    private BackgroundPanel backgroundPanel;

    private List<PCB> processes;

    public OSDashboard() {
        processes = new ArrayList<>();

        // Initialize CardLayout and StackedPanel ONCE
        cardLayout = new CardLayout();
        stackedPanel = new JPanel(cardLayout);
        stackedPanel.setOpaque(false); // Ensure transparency for background

        // Setup all panels
        setupMainDashboard();
        setupProcessManager();
        setupMemoryManagement();
        setupSystemInfo();
        setupIOManagement();
        setupSettings();
        setupConfigurationMenu();
        setupScheduledProcessesPanel();

        // Add panels that don't add themselves (based on previous observations)
        stackedPanel.add(mainDashboard, "MainDashboard");
        stackedPanel.add(processManager, "ProcessManager");
        // memoryManagementPanel adds itself in setupMemoryManagement
        // scheduledProcessesPanel adds itself in setupScheduledProcessesPanel
        // systemInfo adds itself
        // io adds itself
        // settings adds itself
        stackedPanel.add(configurationMenu, "ConfigurationMenu");

        // Background setup
        backgroundPanel = new BackgroundPanel("src/resources/1.jpg");
        backgroundPanel.setLayout(new BorderLayout());
        backgroundPanel.add(stackedPanel, BorderLayout.CENTER);

        add(backgroundPanel);

        // Explicitly show MainDashboard
        cardLayout.show(stackedPanel, "MainDashboard");

        setTitle("OS Dashboard");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void applyTheme(String theme) {
        Color bgColor;
        Color textColor;
        Color buttonColor;

        switch (theme) {
            case "Dark":
                bgColor = new Color(45, 45, 45);
                textColor = Color.WHITE;
                buttonColor = new Color(70, 70, 70);
                break;
            case "Blue":
                bgColor = new Color(25, 25, 112); // Midnight Blue
                textColor = Color.WHITE;
                buttonColor = new Color(0, 0, 139); // Dark Blue
                break;
            case "Light":
            default:
                bgColor = Color.WHITE;
                textColor = Color.BLACK;
                buttonColor = new Color(70, 130, 180); // Steel Blue
                break;
        }

        backgroundPanel.setBackgroundColor(bgColor);
        updateComponentColors(stackedPanel, textColor, buttonColor);
        stackedPanel.repaint();
    }

    private void updateComponentColors(Container container, Color textColor, Color buttonColor) {
        for (Component c : container.getComponents()) {
            if (c instanceof JLabel) {
                ((JLabel) c).setForeground(textColor);
            } else if (c instanceof JCheckBox) {
                ((JCheckBox) c).setForeground(textColor);
            } else if (c instanceof JButton) {
                c.setBackground(buttonColor);
                c.setForeground(Color.WHITE); // Buttons always white text for contrast
            } else if (c instanceof Container) {
                updateComponentColors((Container) c, textColor, buttonColor);
            }
        }
    }

    private void setupMainDashboard() {
        mainDashboard = new JPanel(new BorderLayout());
        mainDashboard.setOpaque(false);

        // Header
        JLabel titleLabel = new JLabel("OS Simulator");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48)); // Large title
        titleLabel.setForeground(Color.WHITE); // Default to white, theme will override
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setBorder(new EmptyBorder(40, 0, 40, 0)); // Top/Bottom padding
        mainDashboard.add(titleLabel, BorderLayout.NORTH);

        // Buttons Grid
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 30, 30)); // 2 rows, 3 cols, 30px gap
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(new EmptyBorder(20, 50, 50, 50)); // Padding around the grid

        JButton systemInfoBtn = createStyledButton("System Info");
        systemInfoBtn.setFont(new Font("Arial", Font.BOLD, 18));
        systemInfoBtn.addActionListener(e -> showSystemInfo());
        buttonPanel.add(systemInfoBtn);

        JButton processManagerBtn = createStyledButton("Process Manager");
        processManagerBtn.setFont(new Font("Arial", Font.BOLD, 18));
        processManagerBtn.addActionListener(e -> showProcessManager());
        buttonPanel.add(processManagerBtn);

        JButton memoryManagementBtn = createStyledButton("Memory Management");
        memoryManagementBtn.setFont(new Font("Arial", Font.BOLD, 18));
        memoryManagementBtn.addActionListener(e -> showMemoryManagement());
        buttonPanel.add(memoryManagementBtn);

        JButton ioManagementBtn = createStyledButton("I/O Management");
        ioManagementBtn.setFont(new Font("Arial", Font.BOLD, 18));
        ioManagementBtn.addActionListener(e -> showIOManagement());
        buttonPanel.add(ioManagementBtn);

        JButton settingsBtn = createStyledButton("Settings");
        settingsBtn.setFont(new Font("Arial", Font.BOLD, 18));
        settingsBtn.addActionListener(e -> showSettings());
        buttonPanel.add(settingsBtn);

        JButton exitBtn = createStyledButton("Exit");
        exitBtn.setFont(new Font("Arial", Font.BOLD, 18));
        exitBtn.addActionListener(e -> dispose());
        buttonPanel.add(exitBtn);

        mainDashboard.add(buttonPanel, BorderLayout.CENTER);
    }

    private void setupMemoryManagement() {
        memoryManagementPanel = new JPanel(new BorderLayout(10, 10));
        memoryManagementPanel.setOpaque(false);

        // Title panel at the top
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("Memory Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(titleLabel);

        // Buttons panel in the center
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20); // Add padding between buttons
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;

        JButton configButton = createStyledButton("Paging");
        configButton.addActionListener(e -> showPagingPanel());
        buttonPanel.add(configButton, gbc);

        JButton lruButton = createStyledButton("Implement LRU");
        lruButton.addActionListener(e -> showLRUInputFields());
        buttonPanel.add(lruButton, gbc);

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> showMainDashboard());
        buttonPanel.add(backButton, gbc);

        // Add title and buttons to the memoryManagementPanel
        memoryManagementPanel.add(titlePanel, BorderLayout.NORTH);
        memoryManagementPanel.add(buttonPanel, BorderLayout.CENTER);

        // Add memoryManagementPanel to the stackedPanel
        stackedPanel.add(memoryManagementPanel, "MemoryManagement");
    }

    private void showLRUInputFields() {
        JPanel lruPanel = new JPanel(new BorderLayout(10, 10)); // Create a new panel for LRU

        // Create a panel for input fields
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Add padding between components
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = GridBagConstraints.RELATIVE;

        // Add Number of Frames field
        gbc.gridx = 0; // Reset to column 0
        gbc.gridy++; // Move to the next row
        inputPanel.add(new JLabel("Number of Frames:"), gbc);

        gbc.gridx = 1; // Move to column 1 for the text field
        framesField = new JTextField(15);
        inputPanel.add(framesField, gbc);

        // Add Reference String field
        gbc.gridx = 0; // Reset to column 0
        gbc.gridy++; // Move to the next row
        inputPanel.add(new JLabel("Reference String (e.g., 1,2,3,5,0,2):"), gbc);

        gbc.gridx = 1; // Move to column 1 for the text field
        referenceStringField = new JTextField(15);
        inputPanel.add(referenceStringField, gbc);

        // Add Calculate button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JButton calculateButton = createStyledButton("Calculate LRU");
        calculateButton.addActionListener(e -> calculateLRU());
        inputPanel.add(calculateButton, gbc);

        // Add inputPanel to the top of the lruPanel
        lruPanel.add(inputPanel, BorderLayout.NORTH);

        // Add output area in the center
        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        lruPanel.add(scrollPane, BorderLayout.CENTER);

        // Add Back button at the bottom
        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> showMemoryManagement());
        JPanel backPanel = new JPanel();
        backPanel.add(backButton);
        lruPanel.add(backPanel, BorderLayout.SOUTH);

        // Add the new LRU panel to the stackedPanel
        stackedPanel.add(lruPanel, "LRUInputFields");

        // Switch to the LRU panel
        cardLayout.show(stackedPanel, "LRUInputFields");
    }

    private void calculateLRU() {
        try {
            int numFrames = Integer.parseInt(framesField.getText());
            String[] referenceStringInput = referenceStringField.getText().split(",");
            int[] referenceString = new int[referenceStringInput.length];
            for (int i = 0; i < referenceStringInput.length; i++) {
                referenceString[i] = Integer.parseInt(referenceStringInput[i].trim());
            }

            // Call LRU Algorithm
            String result = performLRU(referenceString, numFrames);
            outputArea.setText(result);
        } catch (NumberFormatException ex) {
            outputArea.setText("Invalid input. Please enter valid numbers.");
        }
    }

    private String performLRU(int[] referenceString, int numFrames) {
        int[] frames = new int[numFrames];
        int[] fcount = new int[numFrames];
        int pageHits = 0, pageFaults = 0;
        StringBuilder logBuilder = new StringBuilder();

        // Initialize frames and fcount
        for (int i = 0; i < numFrames; i++) {
            frames[i] = -1;
            fcount[i] = 0;
        }

        logBuilder.append("LRU Process Log:\n");
        logBuilder.append(String.format("%-10s%-20s%-10s\n", "Step", "Frames", "Status"));

        for (int i = 0; i < referenceString.length; i++) {
            int currentPage = referenceString[i];
            boolean pageFound = false;

            // Check if page is already in frame
            for (int j = 0; j < numFrames; j++) {
                if (frames[j] == currentPage) {
                    pageFound = true;
                    fcount[j] = i + 1; // Update last used
                    break;
                }
            }

            if (!pageFound) {
                // Find least recently used frame
                int lruIndex = 0;
                for (int j = 1; j < numFrames; j++) {
                    if (fcount[j] < fcount[lruIndex]) {
                        lruIndex = j;
                    }
                }

                frames[lruIndex] = currentPage; // Replace LRU frame
                fcount[lruIndex] = i + 1; // Update last used
                pageFaults++;
                logBuilder.append(String.format("%-10d%-20s%-10s\n", i + 1, Arrays.toString(frames), "Miss"));
            } else {
                pageHits++;
                logBuilder.append(String.format("%-10d%-20s%-10s\n", i + 1, Arrays.toString(frames), "Hit"));
            }
        }

        logBuilder.append("\nTotal Page Hits: ").append(pageHits).append("\n");
        logBuilder.append("Total Page Faults: ").append(pageFaults).append("\n");

        return logBuilder.toString();
    }

    private void showPagingPanel() {
        // Create a new panel for the Paging section
        JPanel pagingPanel = new JPanel(new BorderLayout(10, 10));
        pagingPanel.setOpaque(false);

        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("Paging");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(titleLabel);

        // Input and Button Panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Default Page Size Display
        JLabel pageSizeLabel = new JLabel("Default Page Size: " + getDefaultPageSize() + " KB");
        pageSizeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        inputPanel.add(pageSizeLabel, gbc);

        // Configure Page Size Button
        gbc.gridy++;
        JButton configurePageSizeButton = createStyledButton("Configure Page Size");
        configurePageSizeButton.addActionListener(e -> configurePageSize(pageSizeLabel));
        inputPanel.add(configurePageSizeButton, gbc);

        // Select Process ID Field
        gbc.gridy++;
        inputPanel.add(new JLabel("Enter Process ID for Paging:"), gbc);

        gbc.gridy++;
        JTextField processIdField = new JTextField(15);
        inputPanel.add(processIdField, gbc);

        // Perform Paging Button
        gbc.gridy++;
        JButton performPagingButton = createStyledButton("Perform Paging");
        performPagingButton.addActionListener(e -> performPaging(processIdField.getText()));
        inputPanel.add(performPagingButton, gbc);

        // Back Button
        gbc.gridy++;
        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> showMemoryManagement());
        inputPanel.add(backButton, gbc);

        // Add panels to the pagingPanel
        pagingPanel.add(titlePanel, BorderLayout.NORTH);
        pagingPanel.add(inputPanel, BorderLayout.CENTER);

        // Add the pagingPanel to the stackedPanel with a unique card name
        stackedPanel.add(pagingPanel, "Paging");

        // Show the Paging panel
        CardLayout cl = (CardLayout) stackedPanel.getLayout();
        cl.show(stackedPanel, "Paging");
    }

    private int getDefaultPageSize() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src/pagesize.txt"))) {
            return Integer.parseInt(reader.readLine().trim());
        } catch (IOException | NumberFormatException e) {
            return 4; // Default to 4 KB if file not found or invalid
        }
    }

    private void configurePageSize(JLabel pageSizeLabel) {
        String input = JOptionPane.showInputDialog("Enter new page size (KB):");
        try {
            int newSize = Integer.parseInt(input);
            if (newSize > 0) {
                try (PrintWriter writer = new PrintWriter("pagesize.txt")) {
                    writer.println(newSize);
                    pageSizeLabel.setText("Default Page Size: " + newSize + " KB");
                    JOptionPane.showMessageDialog(this, "Page size updated successfully.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Page size must be greater than 0.");
            }
        } catch (NumberFormatException | IOException e) {
            JOptionPane.showMessageDialog(this, "Invalid input. Please enter a valid number.");
        }
    }

    private void performPaging(String processId) {
        try {
            int id = Integer.parseInt(processId);
            PCB process = processes.stream()
                    .filter(p -> p.getProcessID() == id)
                    .findFirst()
                    .orElse(null);

            if (process == null) {
                JOptionPane.showMessageDialog(this, "Process not found.");
                return;
            }

            int pageSize = getDefaultPageSize();
            int memory = process.getMemoryRequirements();
            int pagesRequired = (int) Math.ceil((double) memory / pageSize);

            StringBuilder pagingInfo = new StringBuilder();
            pagingInfo.append("Process ID: ").append(process.getProcessID()).append("\n")
                    .append("Memory Required: ").append(memory).append(" KB\n")
                    .append("Page Size: ").append(pageSize).append(" KB\n")
                    .append("Pages Required: ").append(pagesRequired).append("\n");

            JOptionPane.showMessageDialog(this, pagingInfo.toString(), "Paging Result",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid Process ID.");
        }
    }

    private void setupProcessManager() {
        processManager = new JPanel(new BorderLayout());
        processManager.setOpaque(false);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        buttonPanel.setOpaque(false);

        // Create a Process button
        JButton createProcessButton = createStyledButton("Create a Process");
        createProcessButton.addActionListener(e -> {
            String owner = JOptionPane.showInputDialog("Enter Owner:");
            int priority = promptForInteger("Enter Priority:");
            int memory = promptForInteger("Enter Memory Requirements (KB):");
            int arrivalTime = promptForInteger("Enter Arrival Time:");
            int burstTime = promptForInteger("Enter Burst Time:");
            PCB newProcess = new PCB(owner, priority, memory, arrivalTime, burstTime);
            processes.add(newProcess);
            log("Created Process: " + newProcess);
        });
        buttonPanel.add(createProcessButton);

        // Destroy a Process button
        JButton deleteProcessButton = createStyledButton("Destroy a Process");
        deleteProcessButton.addActionListener(e -> destroyProcess());
        buttonPanel.add(deleteProcessButton);

        // Suspend a Process button
        JButton suspendProcessButton = createStyledButton("Suspend a Process");
        suspendProcessButton.addActionListener(e -> suspendProcess());
        buttonPanel.add(suspendProcessButton);

        // Resume a Process button
        JButton resumeProcessButton = createStyledButton("Resume a Process");
        resumeProcessButton.addActionListener(e -> resumeProcess());
        buttonPanel.add(resumeProcessButton);

        // Block a Process button
        JButton blockProcessButton = createStyledButton("Block a Process");
        blockProcessButton.addActionListener(e -> blockProcess());
        buttonPanel.add(blockProcessButton);

        // Wakeup a Process button
        JButton wakeupProcessButton = createStyledButton("Wakeup a Process");
        wakeupProcessButton.addActionListener(e -> wakeupProcess());
        buttonPanel.add(wakeupProcessButton);

        // Dispatch a Process button
        JButton dispatchProcessButton = createStyledButton("Dispatch a Process");
        dispatchProcessButton.addActionListener(e -> dispatchProcess());
        buttonPanel.add(dispatchProcessButton);

        // Change Process Priority button
        JButton changePriorityButton = createStyledButton("Change Process Priority");
        changePriorityButton.addActionListener(e -> changeProcessPriority());
        buttonPanel.add(changePriorityButton);

        // Process Communication button
        JButton processCommButton = createStyledButton("Process Communication");
        processCommButton.addActionListener(e -> processCommunication());
        buttonPanel.add(processCommButton);

        JButton editBurstTimeButton = createStyledButton("Edit Burst Time");
        editBurstTimeButton.addActionListener(e -> {
            int processID = promptForProcessID("Enter Process ID to Edit Burst Time:");
            Optional<PCB> process = findProcessByID(processID);
            process.ifPresentOrElse(p -> {
                int newBurstTime = promptForInteger("Enter new Burst Time:");
                p.setBurstTime(newBurstTime);
                log("Updated Burst Time: " + p);
            }, () -> log("Process ID " + processID + " not found."));
        });
        buttonPanel.add(editBurstTimeButton);

        // Configuration button
        JButton configButton = createStyledButton("Configuration");
        configButton.addActionListener(e -> cardLayout.show(stackedPanel, "ConfigurationMenu"));
        buttonPanel.add(configButton);

        // Back button
        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> showMainDashboard());
        buttonPanel.add(backButton);

        processManager.add(buttonPanel, BorderLayout.NORTH);

        logArea = new JTextArea(10, 30);
        logArea.setEditable(false);
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);
        JScrollPane logScrollPane = new JScrollPane(logArea);
        logScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        processManager.add(logScrollPane, BorderLayout.CENTER);
    }

    private void setupConfigurationMenu() {
        configurationMenu = new JPanel(new GridLayout(7, 2, 10, 10));
        configurationMenu.setOpaque(false);

        JLabel schedulingLabel = new JLabel("Scheduling Policy:");
        JComboBox<String> schedulingCombo = new JComboBox<>(new String[] { "Priority Scheduling", "FCFS", "SJF" });
        configurationMenu.add(schedulingLabel);
        configurationMenu.add(schedulingCombo);

        JLabel maxProcessLabel = new JLabel("Max Processes:");
        JTextField maxProcessField = new JTextField("10");
        configurationMenu.add(maxProcessLabel);
        configurationMenu.add(maxProcessField);

        JLabel timeQuantumLabel = new JLabel("Time Quantum (ms):");
        JTextField timeQuantumField = new JTextField("100");
        configurationMenu.add(timeQuantumLabel);
        configurationMenu.add(timeQuantumField);

        JButton saveButton = createStyledButton("Save");
        saveButton.addActionListener(e -> logOperation("Configurations Saved"));

        JButton scheduleButton = createStyledButton("Schedule Processes");
        scheduleButton.addActionListener(e -> {
            String selectedPolicy = (String) schedulingCombo.getSelectedItem();
            int timeQuantum = Integer.parseInt(timeQuantumField.getText());
            scheduleProcesses(selectedPolicy, timeQuantum);
        });

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> showProcessManager());

        configurationMenu.add(saveButton);
        configurationMenu.add(scheduleButton);
        configurationMenu.add(backButton);
    }

    private void setupScheduledProcessesPanel() {
        JPanel scheduledProcessesPanel = new JPanel(new BorderLayout());
        scheduledProcessesPanel.setOpaque(false);

        String[] columnNames = { "Process ID", "Owner", "Priority", "State", "Memory" };
        Object[][] data = {}; // Placeholder, will be filled dynamically

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);
        scheduledProcessesPanel.add(scrollPane, BorderLayout.CENTER);

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> cardLayout.show(stackedPanel, "ConfigurationMenu"));
        scheduledProcessesPanel.add(backButton, BorderLayout.SOUTH);

        stackedPanel.add(scheduledProcessesPanel, "ScheduledProcesses");
    }

    private void scheduleProcesses(String policy, int timeQuantum) {
        if ("FCFS".equalsIgnoreCase(policy)) {
            List<PCB> fcfsProcesses = calculateFCFSScheduling(processes);
            displayScheduledProcesses(fcfsProcesses);
        } else if ("SJF".equalsIgnoreCase(policy)) {
            List<PCB> sjfProcesses = calculateSJFScheduling(processes);
            displayScheduledProcesses(sjfProcesses);
        } else if ("Priority Scheduling".equalsIgnoreCase(policy)) {
            List<PCB> priorityProcesses = calculatePriorityScheduling(processes);
            displayScheduledProcesses(priorityProcesses);
        } else {
            log("Scheduling policy not implemented: " + policy);
        }
    }

    private List<PCB> calculateFCFSScheduling(List<PCB> processList) {
        // Sort processes by Arrival Time
        processList.sort(Comparator.comparingInt(PCB::getArrivalTime));

        int currentTime = 0;
        for (PCB process : processList) {
            // Completion Time is the current time + burst time
            currentTime = Math.max(currentTime, process.getArrivalTime()) + process.getBurstTime();
            process.setCompletionTime(currentTime);

            // Turnaround Time = Completion Time - Arrival Time
            process.setTurnaroundTime(process.getCompletionTime() - process.getArrivalTime());

            // Waiting Time = Turnaround Time - Burst Time
            process.setWaitingTime(process.getTurnaroundTime() - process.getBurstTime());
        }
        return processList;
    }

    private List<PCB> calculateSJFScheduling(List<PCB> processList) {
        // Sort processes by Arrival Time initially
        processList.sort(Comparator.comparingInt(PCB::getArrivalTime));

        List<PCB> scheduledProcesses = new ArrayList<>();
        List<PCB> readyQueue = new ArrayList<>();

        int currentTime = 0;
        while (!processList.isEmpty() || !readyQueue.isEmpty()) {
            // Add processes to ready queue if they have arrived
            while (!processList.isEmpty() && processList.get(0).getArrivalTime() <= currentTime) {
                readyQueue.add(processList.remove(0));
            }

            if (!readyQueue.isEmpty()) {
                // Sort ready queue by Burst Time (Shortest Job First)
                readyQueue.sort(Comparator.comparingInt(PCB::getBurstTime));

                PCB selectedProcess = readyQueue.remove(0);

                // Response Time = Current Time - Arrival Time (if not already set)
                selectedProcess.setResponseTime(Math.max(0, currentTime - selectedProcess.getArrivalTime()));

                // Update current time and calculate metrics
                currentTime = Math.max(currentTime, selectedProcess.getArrivalTime()) + selectedProcess.getBurstTime();
                selectedProcess.setCompletionTime(currentTime);
                selectedProcess
                        .setTurnaroundTime(selectedProcess.getCompletionTime() - selectedProcess.getArrivalTime());
                selectedProcess.setWaitingTime(selectedProcess.getTurnaroundTime() - selectedProcess.getBurstTime());

                scheduledProcesses.add(selectedProcess);
            } else {
                // If no process is ready, increment time
                currentTime++;
            }
        }
        return scheduledProcesses;
    }

    private List<PCB> calculatePriorityScheduling(List<PCB> processList) {
        // Sort processes by Priority first, then by Arrival Time in case of ties
        processList.sort(Comparator.comparingInt(PCB::getPriority).thenComparingInt(PCB::getArrivalTime));

        int currentTime = 0;
        for (PCB process : processList) {
            // Start execution when the process arrives or after the previous process
            // finishes
            currentTime = Math.max(currentTime, process.getArrivalTime()) + process.getBurstTime();
            process.setCompletionTime(currentTime);

            // Turnaround Time = Completion Time - Arrival Time
            process.setTurnaroundTime(process.getCompletionTime() - process.getArrivalTime());

            // Waiting Time = Turnaround Time - Burst Time
            process.setWaitingTime(process.getTurnaroundTime() - process.getBurstTime());

            // Response Time = Waiting Time (non-preemptive scheduling)
            process.setResponseTime(process.getWaitingTime());
        }

        return processList;
    }

    private void displayScheduledProcesses(List<PCB> scheduledProcesses) {
        String[] columnNames = { "Process ID", "Owner", "Arrival Time", "Burst Time", "Completion Time",
                "Turnaround Time", "Waiting Time", "Respomse Time" };
        String[][] tableData = new String[scheduledProcesses.size()][8];

        int totalCompletionTime = 0, totalTurnaroundTime = 0, totalWaitingTime = 0, totalResponseTime = 0;

        for (int i = 0; i < scheduledProcesses.size(); i++) {
            PCB process = scheduledProcesses.get(i);
            tableData[i][0] = String.valueOf(process.getProcessID());
            tableData[i][1] = process.getOwner();
            tableData[i][2] = String.valueOf(process.getArrivalTime());
            tableData[i][3] = String.valueOf(process.getBurstTime());
            tableData[i][4] = String.valueOf(process.getCompletionTime());
            tableData[i][5] = String.valueOf(process.getTurnaroundTime());
            tableData[i][6] = String.valueOf(process.getWaitingTime());
            tableData[i][7] = String.valueOf(process.getResponseTime());

            totalCompletionTime += process.getCompletionTime();
            totalTurnaroundTime += process.getTurnaroundTime();
            totalWaitingTime += process.getWaitingTime();
            totalResponseTime += process.getResponseTime();

        }

        JTable table = new JTable(tableData, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        double avgCompletionTime = (double) totalCompletionTime / scheduledProcesses.size();
        double avgTurnaroundTime = (double) totalTurnaroundTime / scheduledProcesses.size();
        double avgWaitingTime = (double) totalWaitingTime / scheduledProcesses.size();
        double avgResponseTime = (double) totalResponseTime / scheduledProcesses.size();

        JPanel scheduledProcessesPanel = new JPanel(new BorderLayout());
        scheduledProcessesPanel.add(scrollPane, BorderLayout.CENTER);

        JLabel avgLabel = new JLabel(
                String.format(
                        "Averages -> Completion Time: %.2f, Turnaround Time: %.2f, Waiting Time: %.2f, Response Time: %.2f",
                        avgCompletionTime, avgTurnaroundTime, avgWaitingTime, avgResponseTime));
        avgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        scheduledProcessesPanel.add(avgLabel, BorderLayout.NORTH);

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> cardLayout.show(stackedPanel, "ConfigurationMenu"));
        scheduledProcessesPanel.add(backButton, BorderLayout.SOUTH);

        stackedPanel.add(scheduledProcessesPanel, "ScheduledProcesses");
        cardLayout.show(stackedPanel, "ScheduledProcesses");
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setUI(new StyledButtonUI());
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }

    // private JButton createActionButton(String text, ActionListener action) {
    // JButton button = new JButton(text);
    // button.addActionListener(action);
    // return button;
    // }
    //
    // private void createProcess(String owner, int priority, int memory, int
    // arrivalTime, int burstTime) {
    // PCB process = new PCB(owner, priority, memory, arrivalTime, burstTime);
    // processes.add(process);
    // log("Created: " + process);
    // }

    private void destroyProcess() {
        int processID = promptForProcessID("Enter Process ID to Destroy:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            processes.remove(p);
            log("Destroyed: " + p);
        }, () -> log("Process ID " + processID + " not found."));
    }

    private void suspendProcess() {
        int processID = promptForProcessID("Enter Process ID to Suspend:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            p.setState("Suspended");
            log("Suspended: " + p);
        }, () -> log("Process ID " + processID + " not found."));
    }

    private void resumeProcess() {
        int processID = promptForProcessID("Enter Process ID to Resume:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            p.setState("Running");
            log("Resumed: " + p);
        }, () -> log("Process ID " + processID + " not found."));
    }

    private void blockProcess() {
        int processID = promptForProcessID("Enter Process ID to Block:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            p.setState("Blocked");
            log("Blocked: " + p);
        }, () -> log("Process ID " + processID + " not found."));
    }

    private void wakeupProcess() {
        int processID = promptForProcessID("Enter Process ID to Wakeup:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            p.setState("Ready");
            log("Woke up: " + p);
        }, () -> log("Process ID " + processID + " not found."));
    }

    private void dispatchProcess() {
        int processID = promptForProcessID("Enter Process ID to Dispatch:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            p.setState("Running");
            log("Dispatched: " + p);
        }, () -> log("Process ID " + processID + " not found."));
    }

    private void changeProcessPriority() {
        int processID = promptForProcessID("Enter Process ID to Change Priority:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            int newPriority = promptForInteger("Enter new Priority:");
            p.setPriority(newPriority);
            log("Changed Priority: " + p);
        }, () -> log("Process ID " + processID + " not found."));
    }

    private void processCommunication() {
        int senderID = promptForProcessID("Enter Sender Process ID:");
        Optional<PCB> sender = findProcessByID(senderID);

        if (sender.isEmpty()) {
            log("Sender Process ID " + senderID + " not found.");
            return;
        }

        int receiverID = promptForProcessID("Enter Receiver Process ID:");
        Optional<PCB> receiver = findProcessByID(receiverID);

        if (receiver.isEmpty()) {
            log("Receiver Process ID " + receiverID + " not found.");
            return;
        }

        String message = JOptionPane.showInputDialog(this, "Enter Message:");
        if (message != null && !message.trim().isEmpty()) {
            log(String.format("IPC: Process %d (%s) sent message to Process %d (%s): \"%s\"",
                    senderID, sender.get().getOwner(), receiverID, receiver.get().getOwner(), message));
        } else {
            log("IPC: Message cannot be empty.");
        }
    }

    private int promptForProcessID(String message) {
        String input = JOptionPane.showInputDialog(this, message);
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            log("Invalid Process ID entered.");
            return -1;
        }
    }

    private int promptForInteger(String message) {
        String input = JOptionPane.showInputDialog(this, message);
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            log("Invalid number entered.");
            return -1;
        }
    }

    private Optional<PCB> findProcessByID(int processID) {
        return processes.stream().filter(p -> p.getProcessID() == processID).findFirst();
    }

    private void log(String message) {
        logArea.append(message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void logOperation(String operation) {
        log(operation);
    }

    private void showMainDashboard() {
        cardLayout.show(stackedPanel, "MainDashboard");
    }

    private void showProcessManager() {
        cardLayout.show(stackedPanel, "ProcessManager");
    }

    private void showMemoryManagement() {
        cardLayout.show(stackedPanel, "MemoryManagement");
    }

    private void setupSystemInfo() {
        JPanel systemInfoPanel = new JPanel(new BorderLayout(10, 10));
        systemInfoPanel.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("System Information");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(titleLabel);
        systemInfoPanel.add(titlePanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(new EmptyBorder(20, 50, 20, 50));

        // Simulated OS Information
        contentPanel.add(new JLabel("OS Name: OS Simulator"));
        contentPanel.add(new JLabel("OS Version: 1.0.0 Alpha"));
        contentPanel.add(new JLabel("Architecture: Virtual Machine (JVM)"));
        contentPanel.add(new JLabel("Kernel: Swing Microkernel"));
        contentPanel.add(new JLabel("Developer: User"));
        contentPanel.add(new JLabel("File System: Virtual FS"));

        systemInfoPanel.add(contentPanel, BorderLayout.CENTER);

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> showMainDashboard());
        JPanel backPanel = new JPanel();
        backPanel.setOpaque(false);
        backPanel.add(backButton);
        systemInfoPanel.add(backPanel, BorderLayout.SOUTH);

        stackedPanel.add(systemInfoPanel, "SystemInfo");
    }

    private void showSystemInfo() {
        cardLayout.show(stackedPanel, "SystemInfo");
    }

    private JTextArea ioLog; // Moved to class level or kept local if final

    private void setupIOManagement() {
        JPanel ioPanel = new JPanel(new BorderLayout(10, 10));
        ioPanel.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("I/O Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(titleLabel);
        ioPanel.add(titlePanel, BorderLayout.NORTH);

        ioLog = new JTextArea("Initializing I/O Subsystem...\n");
        ioLog.append("System Ready for I/O Operations.\n");
        ioLog.setEditable(false);
        ioLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        ioPanel.add(new JScrollPane(ioLog), BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.setOpaque(false);

        JButton performIOBtn = createStyledButton("Perform I/O");
        performIOBtn.addActionListener(e -> performIO());
        controlPanel.add(performIOBtn);

        JButton completeIOBtn = createStyledButton("Complete I/O");
        completeIOBtn.addActionListener(e -> completeIO());
        controlPanel.add(completeIOBtn);

        JButton deviceStatusBtn = createStyledButton("Device Status");
        deviceStatusBtn.addActionListener(e -> showDeviceStatus());
        controlPanel.add(deviceStatusBtn);

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> showMainDashboard());
        controlPanel.add(backButton);

        ioPanel.add(controlPanel, BorderLayout.SOUTH);

        stackedPanel.add(ioPanel, "IOManagement");
    }

    private void performIO() {
        int processID = promptForProcessID("Enter Process ID requesting I/O:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            String device = JOptionPane.showInputDialog(this, "Enter Device Name (e.g., Disk, Printer):");
            if (device != null && !device.isEmpty()) {
                p.setState("Blocked");
                appendIOLog("Process " + processID + " blocked. waiting for " + device);
                log("Process " + processID + " blocked for I/O (" + device + ").");
            }
        }, () -> appendIOLog("Process ID " + processID + " not found."));
    }

    private void completeIO() {
        int processID = promptForProcessID("Enter Process ID completing I/O:");
        Optional<PCB> process = findProcessByID(processID);
        process.ifPresentOrElse(p -> {
            if ("Blocked".equalsIgnoreCase(p.getState())) {
                p.setState("Ready");
                appendIOLog("Process " + processID + " I/O completed. State -> Ready.");
                log("Process " + processID + " I/O completed.");
            } else {
                appendIOLog("Process " + processID + " is not in Blocked state (Current: " + p.getState() + ").");
            }
        }, () -> appendIOLog("Process ID " + processID + " not found."));
    }

    private void showDeviceStatus() {
        appendIOLog("--- Device Status ---");
        appendIOLog("Keyboard: Idle");
        appendIOLog("Mouse: Active");
        appendIOLog("Disk: Busy (Writing)");
        appendIOLog("Network: Idle");
        appendIOLog("---------------------");
    }

    private void appendIOLog(String message) {
        if (ioLog != null) {
            ioLog.append(message + "\n");
            ioLog.setCaretPosition(ioLog.getDocument().getLength());
        }
    }

    private void showIOManagement() {
        cardLayout.show(stackedPanel, "IOManagement");
    }

    private void setupSettings() {
        JPanel settingsPanel = new JPanel(new BorderLayout(10, 10));
        settingsPanel.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("Global Settings");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(titleLabel);
        settingsPanel.add(titlePanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        contentPanel.add(new JLabel("Theme:"), gbc);
        gbc.gridx = 1;
        String[] themes = { "Light", "Dark", "Blue" };
        JComboBox<String> themeBox = new JComboBox<>(themes);
        themeBox.addActionListener(e -> applyTheme((String) themeBox.getSelectedItem()));
        contentPanel.add(themeBox, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        contentPanel.add(new JLabel("Language:"), gbc);
        gbc.gridx = 1;
        String[] languages = { "English", "Spanish", "French" };
        JComboBox<String> langBox = new JComboBox<>(languages);
        langBox.addActionListener(
                e -> JOptionPane.showMessageDialog(this, "Language changed to " + langBox.getSelectedItem()));
        contentPanel.add(langBox, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        contentPanel.add(new JLabel("Options:"), gbc);
        gbc.gridx = 1;

        JPanel checkPanel = new JPanel(new GridLayout(2, 1));
        checkPanel.setOpaque(false);
        JCheckBox logCheck = new JCheckBox("Enable Logging");
        logCheck.setOpaque(false);
        logCheck.setSelected(true);
        JCheckBox hintsCheck = new JCheckBox("Show Hints");
        hintsCheck.setOpaque(false);
        hintsCheck.setSelected(true);

        checkPanel.add(logCheck);
        checkPanel.add(hintsCheck);
        contentPanel.add(checkPanel, gbc);

        settingsPanel.add(contentPanel, BorderLayout.CENTER);

        JButton backButton = createStyledButton("Back");
        backButton.addActionListener(e -> showMainDashboard());
        JPanel backPanel = new JPanel();
        backPanel.setOpaque(false);
        backPanel.add(backButton);
        settingsPanel.add(backPanel, BorderLayout.SOUTH);

        stackedPanel.add(settingsPanel, "Settings");
    }

    private void showSettings() {
        cardLayout.show(stackedPanel, "Settings");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            OSDashboard dashboard = new OSDashboard();
            dashboard.setVisible(true);
        });
    }
}