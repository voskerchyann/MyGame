import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Players1DAO {
    List<Players1> list=new ArrayList<>();

    public Players1DAO() throws SQLException {
    }

    public List<Players1> getList() {
        return list;
    }

    public void setList(List<Players1> list) {
        this.list = list;
    }

    Statement statement=ConnectionDB.connect().createStatement();

    public void fillPlayers() throws SQLException {
        ResultSet resultSet = statement.executeQuery("select * from players1");
        while (resultSet.next()) {
            int id = resultSet.getInt(1);
            String login = resultSet.getString(2);
            String password = resultSet.getString(3);
            Players1 player = new Players1(id,login,password);
            list.add(player);
        }
    }

    public boolean play(Players1 player) throws SQLException {
        fillPlayers();
        boolean  t=false;
        String login=player.getLogin();
        String password=player.getPassword();
        for (int i = 0; i < list.size(); i++) {
            if(login.equalsIgnoreCase(list.get(i).getLogin()) && password.equalsIgnoreCase(list.get(i).getPassword())){
                t=true;
            }
        }
      return t;
    }

}
