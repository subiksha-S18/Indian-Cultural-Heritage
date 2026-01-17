import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class IndiaCulturalHeritageApp extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private Color primaryColor = new Color(155, 153, 51);
    private Color secondaryColor = new Color(19, 136, 8);
    private Color accentColor = new Color(0, 0, 128);
    
    public IndiaCulturalHeritageApp() {
        setTitle("India's Cultural Heritage Explorer");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        mainPanel.add(createHomePanel(), "HOME");
        mainPanel.add(createMonumentsPanel(), "MONUMENTS");
        mainPanel.add(createFestivalsPanel(), "FESTIVALS");
        mainPanel.add(createArtFormsPanel(), "ARTFORMS");
        mainPanel.add(createTraditionsPanel(), "TRADITIONS");
        
        add(mainPanel);
        setVisible(true);
    }
    
    private JPanel createHomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel title = new JLabel("Incredible India - Cultural Heritage", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 42));
        title.setForeground(primaryColor);
        title.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));
        panel.add(title, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 40, 40));
        
        centerPanel.add(createCategoryCard("🏛️ Monuments", "Explore India's magnificent historical monuments", "MONUMENTS"));
        centerPanel.add(createCategoryCard("🎉 Festivals", "Discover vibrant festivals and celebrations", "FESTIVALS"));
        centerPanel.add(createCategoryCard("🎨 Art Forms", "Experience traditional art and crafts", "ARTFORMS"));
        centerPanel.add(createCategoryCard("🕉️ Traditions", "Learn about cultural traditions", "TRADITIONS"));
        
        panel.add(centerPanel, BorderLayout.CENTER);
        
        JLabel footer = new JLabel("Unity in Diversity - The Spirit of India", SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.ITALIC, 16));
        footer.setForeground(secondaryColor);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        panel.add(footer, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createCategoryCard(String title, String description, String cardName) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(255, 248, 240));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(primaryColor, 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(accentColor);
        
        JLabel descLabel = new JLabel("<html><center>" + description + "</center></html>", SwingConstants.CENTER);
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(descLabel, BorderLayout.CENTER);
        
        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                cardLayout.show(mainPanel, cardName);
            }
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(255, 235, 205));
            }
            public void mouseExited(MouseEvent e) {
                card.setBackground(new Color(255, 248, 240));
            }
        });
        
        return card;
    }
    
    private JPanel createMonumentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        panel.add(createHeader("Historic Monuments of India", "HOME"), BorderLayout.NORTH);
        
        Monument[] monuments = {
            new Monument("Taj Mahal", "Agra, Uttar Pradesh", "Built by Shah Jahan in memory of his wife Mumtaz Mahal. One of the Seven Wonders of the World.", "1632-1653", "Mughal Architecture"),
            new Monument("Red Fort", "Delhi", "A historic fort and UNESCO World Heritage Site. Symbol of India's sovereignty.", "1638-1648", "Mughal Architecture"),
            new Monument("Qutub Minar", "Delhi", "The tallest brick minaret in the world, built in 1193 by Qutb-ud-din Aibak.", "1193", "Indo-Islamic Architecture"),
            new Monument("Gateway of India", "Mumbai, Maharashtra", "Built to commemorate the visit of King George V and Queen Mary.", "1924", "Indo-Saracenic Architecture"),
            new Monument("Hawa Mahal", "Jaipur, Rajasthan", "Palace of Winds with 953 small windows, built for royal ladies to observe street festivals.", "1799", "Rajputana Architecture"),
            new Monument("Konark Sun Temple", "Odisha", "Magnificent temple dedicated to Sun God, designed as a giant chariot.", "13th Century", "Kalinga Architecture")
        };
        
        JPanel contentPanel = new JPanel(new GridLayout(0, 2, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));
        
        for (Monument monument : monuments) {
            contentPanel.add(createMonumentCard(monument));
        }
        
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createMonumentCard(Monument monument) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(new Color(250, 250, 250));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(primaryColor, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel name = new JLabel(monument.name);
        name.setFont(new Font("SansSerif", Font.BOLD, 20));
        name.setForeground(accentColor);
        
        JLabel location = new JLabel("📍 " + monument.location);
        location.setFont(new Font("SansSerif", Font.ITALIC, 14));
        location.setForeground(new Color(100, 100, 100));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(250, 250, 250));
        topPanel.add(name, BorderLayout.NORTH);
        topPanel.add(location, BorderLayout.CENTER);
        
        JTextArea description = new JTextArea(monument.description);
        description.setFont(new Font("SansSerif", Font.PLAIN, 13));
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);
        description.setBackground(new Color(250, 250, 250));
        description.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        JLabel period = new JLabel("Built: " + monument.period + " | Style: " + monument.style);
        period.setFont(new Font("SansSerif", Font.PLAIN, 12));
        period.setForeground(secondaryColor);
        
        card.add(topPanel, BorderLayout.NORTH);
        card.add(description, BorderLayout.CENTER);
        card.add(period, BorderLayout.SOUTH);
        
        return card;
    }
    
    private JPanel createFestivalsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        panel.add(createHeader("Festivals of India", "HOME"), BorderLayout.NORTH);
        
        Festival[] festivals = {
            new Festival("Diwali", "October-November", "Festival of Lights celebrating the victory of light over darkness", "Pan-India", "🪔"),
            new Festival("Holi", "March", "Festival of Colors celebrating spring and the victory of good over evil", "North India", "🎨"),
            new Festival("Durga Puja", "September-October", "Celebration of Goddess Durga's victory over evil", "West Bengal, Eastern India", "🙏"),
            new Festival("Onam", "August-September", "Harvest festival celebrating King Mahabali's return", "Kerala", "🌾"),
            new Festival("Pongal", "January", "Tamil harvest festival thanking the Sun God", "Tamil Nadu", "☀️"),
            new Festival("Eid ul-Fitr", "Varies", "Celebration marking the end of Ramadan", "Pan-India", "🌙"),
            new Festival("Christmas", "December", "Celebration of the birth of Jesus Christ", "Pan-India", "🎄"),
            new Festival("Ganesh Chaturthi", "August-September", "Celebration of Lord Ganesha's birthday", "Maharashtra, Karnataka", "🐘")
        };
        
        JPanel contentPanel = new JPanel(new GridLayout(0, 1, 15, 15));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));
        
        for (Festival festival : festivals) {
            contentPanel.add(createFestivalCard(festival));
        }
        
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createFestivalCard(Festival festival) {
        JPanel card = new JPanel(new BorderLayout(15, 10));
        card.setBackground(new Color(255, 250, 240));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(secondaryColor, 2),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        
        JLabel icon = new JLabel(festival.icon);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        infoPanel.setBackground(new Color(255, 250, 240));
        
        JLabel name = new JLabel(festival.name);
        name.setFont(new Font("SansSerif", Font.BOLD, 22));
        name.setForeground(accentColor);
        
        JLabel time = new JLabel("📅 " + festival.time + " | 📍 " + festival.region);
        time.setFont(new Font("SansSerif", Font.PLAIN, 14));
        time.setForeground(new Color(80, 80, 80));
        
        JLabel description = new JLabel("<html>" + festival.description + "</html>");
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        infoPanel.add(name);
        infoPanel.add(time);
        infoPanel.add(description);
        
        card.add(icon, BorderLayout.WEST);
        card.add(infoPanel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createArtFormsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        panel.add(createHeader("Traditional Art Forms", "HOME"), BorderLayout.NORTH);
        
        ArtForm[] artForms = {
            new ArtForm("Madhubani Painting", "Bihar", "Ancient art form featuring geometric patterns and mythological themes", "Painting", "Natural dyes on paper/cloth"),
            new ArtForm("Warli Art", "Maharashtra", "Tribal art using basic shapes to depict daily life and nature", "Painting", "Rice paste on mud walls"),
            new ArtForm("Kathakali", "Kerala", "Classical dance-drama known for elaborate costumes and makeup", "Dance", "Storytelling through gestures"),
            new ArtForm("Bharatanatyam", "Tamil Nadu", "Ancient classical dance form expressing Hindu religious themes", "Dance", "Precise movements and expressions"),
            new ArtForm("Pattachitra", "Odisha", "Traditional cloth-based scroll painting with mythological narratives", "Painting", "Natural colors on cloth"),
            new ArtForm("Blue Pottery", "Rajasthan", "Distinctive pottery decorated with blue dye", "Craft", "Quartz stone powder"),
            new ArtForm("Kalamkari", "Andhra Pradesh", "Hand-painted or block-printed cotton textile", "Textile Art", "Natural dyes and pen work"),
            new ArtForm("Tanjore Painting", "Tamil Nadu", "Classical South Indian art with rich colors and gold foiling", "Painting", "Gold leaf and gems")
        };
        
        JPanel contentPanel = new JPanel(new GridLayout(0, 2, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));
        
        for (ArtForm art : artForms) {
            contentPanel.add(createArtFormCard(art));
        }
        
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createArtFormCard(ArtForm art) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(new Color(245, 255, 250));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(secondaryColor, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel name = new JLabel(art.name);
        name.setFont(new Font("SansSerif", Font.BOLD, 18));
        name.setForeground(accentColor);
        
        JLabel region = new JLabel("📍 " + art.region + " | Type: " + art.type);
        region.setFont(new Font("SansSerif", Font.ITALIC, 13));
        region.setForeground(new Color(100, 100, 100));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(245, 255, 250));
        topPanel.add(name, BorderLayout.NORTH);
        topPanel.add(region, BorderLayout.CENTER);
        
        JTextArea description = new JTextArea(art.description + "\n\nMedium: " + art.medium);
        description.setFont(new Font("SansSerif", Font.PLAIN, 13));
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);
        description.setBackground(new Color(245, 255, 250));
        description.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        card.add(topPanel, BorderLayout.NORTH);
        card.add(description, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createTraditionsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        panel.add(createHeader("Cultural Traditions", "HOME"), BorderLayout.NORTH);
        
        Tradition[] traditions = {
            new Tradition("Yoga", "Ancient practice of physical, mental, and spiritual discipline", "Health & Wellness", "5000+ years old"),
            new Tradition("Ayurveda", "Traditional system of medicine using natural herbs and lifestyle", "Medicine", "3000+ years old"),
            new Tradition("Namaste", "Traditional greeting with folded hands showing respect", "Greeting", "Ancient"),
            new Tradition("Joint Family System", "Multi-generational families living together sharing resources", "Social", "Traditional"),
            new Tradition("Mehendi (Henna)", "Decorative art applied on hands and feet during celebrations", "Body Art", "Ancient"),
            new Tradition("Rangoli", "Colorful patterns created on floor using colored powder or flowers", "Decoration", "Ancient"),
            new Tradition("Guru-Shishya Parampara", "Teacher-student tradition of knowledge transfer", "Education", "Vedic period"),
            new Tradition("Atithi Devo Bhava", "Guest is God - hospitality towards guests", "Hospitality", "Ancient Vedic")
        };
        
        JPanel contentPanel = new JPanel(new GridLayout(0, 1, 15, 15));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));
        
        for (Tradition tradition : traditions) {
            contentPanel.add(createTraditionCard(tradition));
        }
        
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createTraditionCard(Tradition tradition) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(new Color(255, 245, 238));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(primaryColor, 2),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        
        JLabel name = new JLabel(tradition.name);
        name.setFont(new Font("SansSerif", Font.BOLD, 20));
        name.setForeground(accentColor);
        
        JLabel category = new JLabel("Category: " + tradition.category + " | Age: " + tradition.age);
        category.setFont(new Font("SansSerif", Font.ITALIC, 13));
        category.setForeground(new Color(100, 100, 100));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(255, 245, 238));
        topPanel.add(name, BorderLayout.NORTH);
        topPanel.add(category, BorderLayout.CENTER);
        
        JTextArea description = new JTextArea(tradition.description);
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);
        description.setBackground(new Color(255, 245, 238));
        description.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        card.add(topPanel, BorderLayout.NORTH);
        card.add(description, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createHeader(String title, String backCard) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(primaryColor);
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JButton backButton = new JButton("← Back");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(accentColor);
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> cardLayout.show(mainPanel, backCard));
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        
        header.add(backButton, BorderLayout.WEST);
        header.add(titleLabel, BorderLayout.CENTER);
        
        return header;
    }
    
    static class Monument {
        String name, location, description, period, style;
        Monument(String n, String l, String d, String p, String s) {
            name = n; location = l; description = d; period = p; style = s;
        }
    }
    
    static class Festival {
        String name, time, description, region, icon;
        Festival(String n, String t, String d, String r, String i) {
            name = n; time = t; description = d; region = r; icon = i;
        }
    }
    
    static class ArtForm {
        String name, region, description, type, medium;
        ArtForm(String n, String r, String d, String t, String m) {
            name = n; region = r; description = d; type = t; medium = m;
        }
    }
    
    static class Tradition {
        String name, description, category, age;
        Tradition(String n, String d, String c, String a) {
            name = n; description = d; category = c; age = a;
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new IndiaCulturalHeritageApp();
        });
    }
}


