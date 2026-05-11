package pojo;

public class Credentials {
	
	//POJO class :
		
		// Private Data Variables:
		private String username;
		private String password;
		
	// parameterized constructors	
		public Credentials(String username, String password) {
			this.username = username;
			this.password = password;
		}

	// Public getters and setters
		public String getUsername() {
			return username;
		}


		public void setUsername(String username) {
			this.username = username;
		}


		public String getPassword() {
			return password;
		}


		public void setPassword(String password) {
			this.password = password;
		}


}
