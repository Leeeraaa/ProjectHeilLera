import io.github.leeeraaa.airbooking.*;
import java.time.LocalDate;
import javax.swing.*;
import java.awt.*;

public class Demo {
    final FlightSearch search;
    final BookingService service = new BookingService();
    final JComboBox<String> route = new JComboBox<>(new String[]{"Москва — Сочи","Москва — Казань","Казань — Москва"});
    final JComboBox<String> date = new JComboBox<>(new String[]{"2026-12-15","2026-12-16","2026-12-17"});
    final JComboBox<String> order = new JComboBox<>(new String[]{"По цене","По номеру"});
    final JComboBox<String> seat = new JComboBox<>();
    final DefaultListModel<String> rows = new DefaultListModel<>();
    final JList<String> list = new JList<>(rows);
    final JLabel status = new JLabel();
    final JButton reserve = new JButton("Забронировать");
    final JTextArea history = new JTextArea(5,42);
    java.util.List<Flight> flights;
    final JPanel panel = new JPanel();
    Demo() throws Exception {
        search = new FlightSearch(new CsvFlightCatalog());
        for(int i=1;i<=30;i++) for(char c='A';c<='F';c++) seat.addItem(""+i+c);
        seat.setSelectedItem("3B");
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20,24,20,24));
        var title = new JLabel("AirBooking   /   Выбор рейса");
        title.setFont(new Font("Segoe UI",1,25));
        title.setForeground(new Color(20,65,115));
        line(title);
        line(route,date,order);
        list.setFixedCellHeight(40);
        list.setVisibleRowCount(3);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(list));
        line(new JLabel("Место"),seat,reserve);
        line(status);
        line(new JLabel("Бронирования за этот сеанс"));
        history.setEditable(false);
        panel.add(new JScrollPane(history));
        for(var box:new JComboBox[]{route,date,order}) box.addActionListener(e->refresh());
        reserve.addActionListener(e->book());
        refresh();
    }
    void line(JComponent... parts){
        JPanel row=new JPanel(new FlowLayout(FlowLayout.LEFT,9,7));
        for(var part:parts) row.add(part);
        panel.add(row);
    }
    void refresh(){
        String[] cities=route.getSelectedItem().toString().split(" — ");
        flights=search.find(cities[0],cities[1],LocalDate.parse(date.getSelectedItem().toString()),order.getSelectedIndex()==0?"price":"number");
        rows.clear();
        for(var f:flights) rows.addElement("    "+f.number()+"         "+route.getSelectedItem()+"         "+f.price()+" ₽");
        reserve.setEnabled(!flights.isEmpty());
        if(!flights.isEmpty()) list.setSelectedIndex(0);
        status.setForeground(Color.DARK_GRAY);
        status.setText(flights.isEmpty()?"Рейсы не найдены. Измените дату.":"Выберите рейс и место.");
    }
    void book(){
        if(list.getSelectedIndex()<0)return;
        try{
            var f=flights.get(list.getSelectedIndex());
            var b=service.reserve(f,seat.getSelectedItem().toString());
            history.append(b.pnr()+"   "+f.date()+"   "+f.number()+"   "+route.getSelectedItem()+"   "+b.seat()+"\n");
            status.setForeground(new Color(0,110,65));
            status.setText("Бронь создана • "+b.pnr()+" • "+f.number()+" • "+b.seat());
        }catch(IllegalStateException ex){
            status.setForeground(new Color(175,35,30));
            status.setText(ex.getMessage()+". Выберите другое место.");
        }
    }
    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(()->{
            try{
                for(String key:new String[]{"Button.font","Label.font","List.font","ComboBox.font","TextArea.font"})
                    UIManager.put(key,new Font("Segoe UI",0,17));
                Demo d=new Demo();
                if(args.length>0){
                    d.reserve.doClick();d.reserve.doClick();
                    if(!d.status.getText().contains("занято")) throw new AssertionError();
                    d.order.setSelectedIndex(1);d.reserve.doClick();
                    if(!d.history.getText().contains("PNR2   2026-12-15   HL303"))throw new AssertionError();
                    d.date.setSelectedIndex(2);
                    if(d.reserve.isEnabled())throw new AssertionError();
                    System.out.println(d.history.getText()+"OK");return;
                }
                JFrame frame=new JFrame("AirBooking • Мазур Валерия • ЭПБО-02-25");
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setContentPane(d.panel);frame.pack();frame.setLocationRelativeTo(null);frame.setVisible(true);
            }catch(Exception e){throw new RuntimeException(e);}
        });
    }
}
