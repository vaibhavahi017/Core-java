import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

class PropertiesDemo2
{
    // Added IOException because FileInputStream and p.load() throw it
	public static void main(String[] args) throws SQLException, IOException
	{
		Properties p = new Properties();
		FileInputStream fis = new
		FileInputStream("db.properties");
		p.load(fis);
		String url=p.getProperty("url");
		String user=p.getProperty("user");
		String pwd=p.getProperty("pwd");
		Connection con=
		DriverManager.getConnection(url,user,pwd);
		
		System.out.println("Connection Successful: " + con);
		////////////
	}
}