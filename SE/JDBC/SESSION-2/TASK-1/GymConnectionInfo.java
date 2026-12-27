public class GymConnectionInfo {
	
	static final String USER = "root";
    static final String PASSWORD = "";
    
	static String buildUrl(String host,int port,String dbName) {
		return "jdbc:mysql://" + host + ":" + port + "/" + dbName;
	}
	
	public static void main(String[] args) {
		String url1 = buildUrl("localhost", 3306, "gym_db");
		String url2 = buildUrl("127.0.0.1", 3307, "gym_test");
		System.out.println(url1);
		System.out.println(url2);
	}
}
