package cern.japc.beans;

import java.io.Serializable;

/*
 * Java Bean to store data about one DB.
 *
 * alukashov 2008-05-15
 */
public class DBConfig implements Serializable {
	private static final long serialVersionUID = -4757787748210951176L;

	public DBConfig() {

	}

	public DBConfig(String name, String url, String user, String password) {
		this.name = name;
		this.url = url;
		this.user = user;
		
		this.password = password;
	}

	private int id;
	private String name;
	private String url;
	private String user;
	private String password;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	public String getPublicURL() {
		if(url.length() < 40) {
			return url;
		}
		return url.substring(0, 40) + "...";
	}
	public String getPublicPassword() {
		if(password == null) {
			return "";
		} if(password.length() == 0) {
			return "";
		} if(password.length() == 1) {
			return "*";
		}
		String result = "";
		for(int i = 0 ; i < password.length()-1;i++) {
			result += "*";
		}
		return password.charAt(0) + result;
	}

	class DBURL {
		private String url;
		DBURL(String url) {
			this.url = url;
			getChar();
		}

		private char look;
		private int pos=0;

		private void getChar() {
			if(pos < url.length()) {
				look = url.charAt(pos++);
			} else {
				look = 0;
			}
		}

		public void matchs(char c) {
			while(look != c && look != 0) {
				getChar();
			}
			getChar();
		}

		public void skips() {
			while((look == '\n' || look == '\r' || look == ' ') && look != 0) {
				getChar();
			}
		}

		public String getWord() {
			String word = "";
			while(look != '(' && look != ')' && look != 0) {
				word += look;
				getChar();
			}
			return word;
		}

		public String generate(int n, String sep) {
			String result = "";
			for(int i = 0 ; i < n ; i ++) {
				result += sep;
			}
			return result;
		}

		public String out = "";

		public boolean structure(int level, String parent, int n) {

			skips();
			String name = getWord();
			skips();

			if(look == '(') {// complicated

				if(level > 0) {
					out += '(';
					out += "<BR>";
				}

				out += generate(level,"&nbsp;") + name;

				int i = 0;
				while(look == '(' && look != 0) {
					matchs('(');

					if(structure(level+1,generate(level,"o") + name,i)) {
						matchs(')');
						out += "<BR>";
						out += generate(level,"&nbsp;") + ")";
					}
					else {
						matchs(')');
						out += ")";
					}
					i++;

					while(look != '(' && look != 0 && look != ')') {
						getChar();
					}

				}

				return true;
			}
			else {// simple
				if(n != 0) {
					out += "<BR>";
					out += generate(parent.length(),"&nbsp;") + "(";
				} else {
					out += "(";
				}
				out += name;
				return false;
			}
		}
	}

	public String getStructuredURL() {
		DBURL dburl = new DBURL(url);
		dburl.out = "";
		dburl.structure(0,"",0);
		return dburl.out;
	}
}
/*
 *
 *

jdbc:oracle:thin:@(<br>&nbsp;description=(<br>
&nbsp;&nbsp;
address=(host=sunslps.cern.ch)<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(protocol=tcp)<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(port=1521)<br>&nbsp;)(<br>&nbsp;&nbsp;connect_data=(sid=dbco)<br>&nbsp;)<br>)




*/