import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.time.LocalDateTime;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;

public class BookRegistryPanel extends JPanel {
    private JTextField titleField;
    private JTextField authorField;
    private JTextField yearField;
    private JComboBox<String> genreComboBox;
    private JComboBox<String> pageComboBox;
    private JButton saveButton;
    private JButton clearButton;
    private JButton showButton;

    public BookRegistryPanel() {


        setLayout(new GridLayout(7,2,5,5));
        setBackground(Color.lightGray);

JLabel titleLabel = new JLabel("Title:");
add(titleLabel);
titleField=new JTextField();
add(titleField);


JLabel authorLabel = new JLabel("Author:");
add(authorLabel);
authorField=new JTextField();
add(authorField);


JLabel yearLabel=new JLabel("Year:");
add(yearLabel);
yearField=new JTextField();
add(yearField);

JLabel genreLabel = new JLabel("Genre:");
add(genreLabel);
String[] genreOptions={"Fiction","Non-Fiction","Science","History","Action"};
genreComboBox=new JComboBox<>(genreOptions);
add(genreComboBox);

JLabel pageLabel=new JLabel("Pages:");
add(pageLabel);
String[] pageOptions={"<100","100-200","200-300","300-400","400+"};
pageComboBox=new JComboBox<>(pageOptions);
add(pageComboBox);

saveButton=new JButton("Save");
add(saveButton);

clearButton=new JButton("Clear");
add(clearButton);

showButton=new JButton("Show the Books");
add(showButton);

saveButton.addActionListener(new ActionListener(){
    @Override
    public void actionPerformed(ActionEvent e){
        String title=titleField.getText();
        String author=authorField.getText();
        String year=yearField.getText();
        if(title.isEmpty()||author.isEmpty()||year.isEmpty()){
            JOptionPane.showMessageDialog(null,"Please fill all the fields");
            return;
        }
        String genre=(String)genreComboBox.getSelectedItem();
        String page=(String)pageComboBox.getSelectedItem();
        String recordTime= LocalDateTime.now().toString();

        try(FileWriter writer=new FileWriter("book.txt",true)){
writer.write("Title:"+ title+"\n");
writer.write("Author:"+author+"\n");
writer.write("Year: " + year + "\n");
writer.write("Genre: " + genre + "\n");
writer.write("Pages: " + page + "\n");
writer.write("Record Time: " + recordTime + "\n");
writer.write("--------------------\n");
 JOptionPane.showMessageDialog(null,"Book Saved!!");

        }catch (IOException ex){
            JOptionPane.showMessageDialog(null,"Error!!");
        }
    }

        });


clearButton.addActionListener(new ActionListener(){
    @Override
    public void actionPerformed(ActionEvent e){
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreComboBox.setSelectedIndex(0);
        pageComboBox.setSelectedIndex(0);

    }
});


showButton.addActionListener(new ActionListener(){
    @Override
    public void actionPerformed(ActionEvent e){
        JFrame recordsFrame=new JFrame("Saved Books");
        recordsFrame.setSize(400,300);

        JTextArea textArea=new JTextArea();
        textArea.setEditable(false);

        recordsFrame.add(new JScrollPane(textArea));
        recordsFrame.setVisible(true);


try(BufferedReader reader=new BufferedReader(new FileReader("book.txt"))){
String line;
while((line=reader.readLine())!=null){
textArea.append(line+"\n");
}
}catch (IOException ex){
    textArea.setText("Error!\n");
}


        recordsFrame.setVisible(true);
    }
});

    }

}
