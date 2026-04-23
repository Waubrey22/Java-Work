package wiki.model.dao;

import java.sql.*;
import java.sql.Date;
import java.util.*;

import wiki.model.bean.Login;
import wiki.model.bean.Wiki;

public class WikiDAO {
	// Create variables to connect to DB
	private String DBURL = "jdbc:mysql://localhost:3306/wiki?serverTimezone=Australia/Melbourne";
	private String DBUsername = "root";
	private String DBPassword = "bit235mysql";
	 
	// Create variables to perform DB actions, these all check to see if the page should be hidden 
    private String SELECTWIKIID = "select Pid, Ptitle, CName, Pcontent, Pupdatedate from pagetbl inner join categorytbl on Pcategory = CID where Pid = ? and Phide = 1";
    private String SELECTALLWIKI = "select * from pagetbl inner join categorytbl on Pcategory = CID where Phide = 1";
    private String SELECTRECENTWIKI = "select * from pagetbl inner join categorytbl on Pcategory = CID where Phide = 1 order by datediff(Pupdatedate, curdate()) desc;";
    private String SELECTWIKICAT = "select distinct CName from categorytbl";
    private String SEARCHWIKITERM = "select * from pagetbl inner join categorytbl on Pcategory = CID where Pcontent like ? and Phide = 1";
    
    // Added for submission 3
    private String LOGIN = "select * from adminlogintbl where AName = ? and APass = ?";
    private String DELETEPAGE = "delete from pagetbl where Pid = ?";
    private String TOGGLEHIDDEN = "update pagetbl set Phide = not Phide where Pid = ?";
    private String CREATECAT = "insert into categorytbl (CName) values (?)";
    private String CREATEPAGE = "insert into pagetbl (Ptitle, Pcategory, Pcontent, Pcreatedate, Pupdatedate, Phide) values (?, ?, ?, curdate(), curdate(), 1)";
    private String EDITPAGE = "update pagetbl set Ptitle = ? Pcategory = ? Pcotent = ? Pupdatedate = curdate() where Pid = ?";
    private String SELECTALLWIKIHIDDEN = "select * from pagetbl inner join categorytbl on Pcategory = CID";
    
    //constructor
    public WikiDAO() {}

    protected Connection getConnection() {
    	Connection connection = null;
    	try {
    		Class.forName("com.mysql.jdbc.Driver");
    		connection = DriverManager.getConnection(DBURL, DBUsername, DBPassword);
    	} catch (SQLException e) {
    		// TODO Auto-generated catch block
    		e.printStackTrace();
    		} catch (ClassNotFoundException e) {
    		// TODO Auto-generated catch block
    			e.printStackTrace();
    			}
    	return connection;
    }
    
    public Wiki selectWiki(int Pid) {
    	Wiki wiki = null;
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
        // Step 1: Establishing a Connection
        try {
        	connection = getConnection();
        	// Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(SELECTWIKIID);
            preparedStatement.setInt(1, Pid);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            rs = preparedStatement.executeQuery();

            // Step 4: Process the ResultSet object.
            while (rs.next()) {
                String Ptitle = rs.getString("Ptitle");
                String Pcategory = rs.getString("CName");
                String Pcontent = rs.getString("Pcontent");
                Date Pdate = rs.getDate("Pupdatedate");
                wiki = new Wiki(Pid, Ptitle, Pcategory, Pcontent, Pdate);
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
        return wiki;
    }
    
    public List < Wiki > selectRecentWiki() {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
      	
      	List < Wiki > wikis = new ArrayList < > ();
      	
      	try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(SELECTRECENTWIKI);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            rs = preparedStatement.executeQuery();

            // Step 4: Process the ResultSet object.
            for (int count = 0; rs.next() && count < 3; count++) {
                int Pid = rs.getInt("Pid");
                String Ptitle= rs.getString("Ptitle");
                String Pcategory = rs.getString("CName");
                String Pcontent = rs.getString("Pcontent");
                Date Pupdatedate = rs.getDate("Pupdatedate");
              
                wikis.add(new Wiki(Pid, Ptitle, Pcategory, Pcontent, Pupdatedate));
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
      	
      	return wikis;
    }
    
    public List < String > selectWikiCat() {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
      	
      	List < String > catList = new ArrayList < > ();
      	
      	try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(SELECTWIKICAT);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            rs = preparedStatement.executeQuery();

            // Step 4: Process the ResultSet object.
            while (rs.next()) {
                String Pcategory = rs.getString("CName");

                catList.add(Pcategory);
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
      	
      	return catList;
    }
    
    public List < Wiki > selectAllWiki() {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
        // using try-with-resources to avoid closing resources (boiler plate code)
        List < Wiki > wikis = new ArrayList < > ();
        // Step 1: Establishing a Connection
        try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(SELECTALLWIKI);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            rs = preparedStatement.executeQuery();

            // Step 4: Process the ResultSet object.
            while (rs.next()) {
                int Pid = rs.getInt("Pid");
                String Ptitle= rs.getString("Ptitle");
                String Pcategory = rs.getString("CName");
                String Pcontent = rs.getString("Pcontent");
                Date Pdate = rs.getDate("Pupdatedate");
              
                wikis.add(new Wiki(Pid, Ptitle, Pcategory, Pcontent, Pdate));
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
        return wikis;
    }
    
    public List <Wiki> searchTerm(String term) throws SQLException {
        System.out.println(SEARCHWIKITERM);
        Connection connection = null; 
    	PreparedStatement preparedStatement = null;
    	ResultSet rs = null;
    	List < Wiki > wikis = new ArrayList < > ();
        try {
        	connection = getConnection(); 
        	preparedStatement = connection.prepareStatement(SEARCHWIKITERM);
            preparedStatement.setString(1, term);
            System.out.println(preparedStatement);
            rs = preparedStatement.executeQuery();
            while (rs.next()) {
                int Pid = rs.getInt("Pid");
                String Ptitle= rs.getString("Ptitle");
                String Pcategory = rs.getString("CName");
                String Pcontent = rs.getString("Pcontent");
                Date Pdate = rs.getDate("Pupdatedate");
              
                wikis.add(new Wiki(Pid, Ptitle, Pcategory, Pcontent, Pdate));
            }
        } catch (SQLException e) {
            	printSQLException(e);
        } finally {
        	finallySQLException(connection,preparedStatement,null);
        }
        
        return wikis;
    }
    
    private void printSQLException(SQLException ex) {
        for (Throwable e: ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
    
    private void finallySQLException(Connection c, PreparedStatement p, ResultSet r){
    	 if (r != null)	{
             try {
                r.close();
             } catch (Exception e) {}
                r = null;
             }
 	
          if (p != null) {
             try {
                p.close();
             } catch (Exception e) {}
                p = null;
             }
 	
          if (c != null) {
             try {
                c.close();
             } catch (Exception e) {
           	  c = null;
             }

          }
    }
    
    public boolean validate(Login loginBean) throws ClassNotFoundException {
		boolean status = false;
		PreparedStatement ps = null;
		Connection connection = null;
		ResultSet rs = null;

		Class.forName("com.mysql.cj.jdbc.Driver");

		try {
			connection = getConnection();

			// Step 2:Create a statement using connection object
			ps = connection.prepareStatement(LOGIN);
			ps.setString(1, loginBean.getUname());
			ps.setString(2, loginBean.getUpassword());
			System.out.println(ps);
			// System.out.println(ps);
			rs = ps.executeQuery();
			status = rs.next();

		} catch (SQLException e) {
			e.printStackTrace(System.err);
			System.err.println("SQLState: " + ((SQLException) e).getSQLState());
			System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
			System.err.println("Message: " + e.getMessage());

		} finally {
			finallySQLException(connection,ps,null);
			if (rs != null) {
				try {
					rs.close();
				} catch (Exception e) {
				}
				rs = null;
			}

			if (ps != null) {
				try {
					ps.close();
				} catch (Exception e) {
				}
				ps = null;
			}

			if (connection != null) {
				try {
					connection.close();
				} catch (Exception e) {
					connection = null;
				}
			}
		}
		return status;
	}
    
    public List < Wiki > selectAllAdmin() {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
        // using try-with-resources to avoid closing resources (boiler plate code)
        List < Wiki > wikis = new ArrayList < > ();
        // Step 1: Establishing a Connection
        try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(SELECTALLWIKIHIDDEN);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            rs = preparedStatement.executeQuery();

            // Step 4: Process the ResultSet object.
            while (rs.next()) {
                int Pid = rs.getInt("Pid");
                String Ptitle= rs.getString("Ptitle");
                String Pcategory = rs.getString("CName");
                String Pcontent = rs.getString("Pcontent");
                Date Pdate = rs.getDate("Pupdatedate");
              
                wikis.add(new Wiki(Pid, Ptitle, Pcategory, Pcontent, Pdate));
            }
        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
        return wikis;
    }
    
    public void toggleHidden(int Pid) {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
      	
     // Step 1: Establishing a Connection
        try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(TOGGLEHIDDEN);
            preparedStatement.setInt(1, Pid);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
    }
    
    public void deletePage(int Pid) {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
      	
     // Step 1: Establishing a Connection
        try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(DELETEPAGE);
            preparedStatement.setInt(1, Pid);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
    }
    
    public void editPage(int Pid, String Ptitle, int Pcategory, String Pcontent) {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
      	
     // Step 1: Establishing a Connection
        try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(EDITPAGE);
            preparedStatement.setString(1, Ptitle);
            preparedStatement.setInt(2, Pcategory);
            preparedStatement.setString(3, Pcontent);
            preparedStatement.setInt(4, Pid);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
    }
    
    public void insertCategory(String CName) {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
      	
      	// Step 1: Establishing a Connection
        try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(CREATECAT);
            preparedStatement.setString(1, CName);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
    }
    
    public void insertPage(String Ptitle,String Pcontent,int Pcategory) {
    	Connection connection = null; 
      	PreparedStatement preparedStatement = null;
      	ResultSet rs=null;
      	
      	// Step 1: Establishing a Connection
        try { 
        	connection = getConnection();
            // Step 2:Create a statement using connection object
            preparedStatement = connection.prepareStatement(CREATEPAGE);
            preparedStatement.setString(1, Ptitle);
            preparedStatement.setInt(2, Pcategory);
            preparedStatement.setString(3, Pcontent);
            System.out.println(preparedStatement);
            // Step 3: Execute the query or update query
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        finally {
        	finallySQLException(connection,preparedStatement,rs);
        }
    }
}
