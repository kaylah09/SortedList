import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SortedList extends JFrame {
    private ArrayList<String> data  = new ArrayList<>();


    private JLabel searchLbl;
    private JLabel addLbl;

    private JTextField searchField;
    private JTextField addField;

    private JTextArea displayTA;
    private JScrollPane displayScroller;

    private JButton searchBtn;
    private JButton addBtn;

    private JPanel displayPnl;
    private JPanel searchPnl;
    private JPanel addPnl;



    public SortedList() {
        setTitle("Sorted List");
        setSize(700,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);


        addPnl = new JPanel();

        addBtn = new JButton("Add");
        addBtn.addActionListener(e -> addTarget());

        addLbl = new JLabel("Add: ");
        addField = new JTextField(20);
        addField.setEditable(true);

        addPnl.add(addLbl);
        addPnl.add(addField);
        addPnl.add(addBtn);


        searchPnl = new JPanel();
        searchLbl = new JLabel("Search: ");
        searchField = new JTextField(20);
        searchField.setEditable(true);
        searchBtn = new JButton("Search");
        searchBtn.addActionListener(e -> searchTarget());
        searchPnl.add(searchLbl);
        searchPnl.add(searchField);
        searchPnl.add(searchBtn);


        displayPnl = new JPanel();
        displayTA = new JTextArea(20,20);
        displayScroller = new JScrollPane(displayTA);
        displayTA.setEditable(false);
        displayPnl.add(displayScroller);



    add(addPnl, BorderLayout.NORTH);
    add(searchPnl, BorderLayout.CENTER);
    add(displayScroller, BorderLayout.SOUTH);
    }







    public void addTarget() {
        String target = addField.getText().trim();
        if(target.isEmpty()){
            JOptionPane.showMessageDialog(this,"Please type a word to add");
            return;
        }

        int existingIndex = binarySearch(target);
        if (existingIndex >= 0) {
            JOptionPane.showMessageDialog(this,
                    "That word is already in the list (case-insensitive).");
            return;
        }


        int index = findInsertPosition(target);
        data.add(index,target);

        displayTA.append("added: " +  target + "\n");
        displayTA.append("List: " + data + "\n");
        addField.setText("");

    }

    public int binarySearch(String target){
        int low = 0;
        int high = data.size()-1;

        while (low <= high ) {
            int midPosition = (low + high) / 2;
            String midString = data.get(midPosition);

            int comp = target.compareToIgnoreCase(midString);

            if (comp == 0) {
                return midPosition;//found

            } else if (comp > 0)  //target is greater, so search the right half
            {
                low = midPosition + 1;

            } else {
                high = midPosition - 1; // target is less, so search the left half
            }
        }

        return -1;
        }
    public int findInsertPosition(String target) {

        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int midPosition = (low + high) / 2;
            String midString = data.get(midPosition);
            int cmp = target.compareToIgnoreCase(midString);

            if (cmp == 0) {
                return midPosition;          // same spot
            } else if (cmp > 0) {
                low = midPosition + 1;       // go right
            } else {
                high = midPosition - 1;      // go left
            }
        }


        return low;
    }







    public void searchTarget(){
        String target = searchField.getText().trim();
        if (target.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Please type a word to search");
            return;
        }

        int index = binarySearch(target);

        if (index >= 0) {
            displayTA.append("Search\"" + target + "\" : Found at index " + index + "\n");
        }
        else {
          int insertPosition = findInsertPosition(target);
            displayTA.append("Search \"" + target + "\": NOT FOUND\n");
            displayTA.append("It would be at index " + insertPosition + " if inserted. \n");

        }
        displayTA.append("List: " + data + "\n\n");
        searchField.setText("");
        }


public static void main (String[] args){
        new SortedList().setVisible(true);
}



    }









