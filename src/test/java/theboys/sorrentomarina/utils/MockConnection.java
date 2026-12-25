package theboys.sorrentomarina.utils;

import org.apache.commons.dbcp2.BasicDataSource;
import org.h2.tools.RunScript;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class MockConnection extends BasicDataSource {
  private static  MockConnection mockConnection = null;

  /**
   * Costruttore
   */
  private MockConnection(){
    super();
  }

  /**
   * Istanziazione database
   *
   * @return una connessione al database
   */
  public static MockConnection getInstance(){
    if(mockConnection == null){
      mockConnection = new MockConnection();
      mockConnection.setDriverClassName("org.h2.Driver");
      // In memory: PIT stops its processes at any moment, and a file left half written
      // makes every following test fail
      mockConnection.setUrl(
          "jdbc:h2:mem:sorrentoTest;MODE=MYSQL;DATABASE_TO_UPPER=false;DB_CLOSE_DELAY=-1");
      mockConnection.setUsername("root");
      mockConnection.setPassword("root");
      mockConnection.setMaxTotal(512);
      mockConnection.setMaxIdle(512);
    }
    return mockConnection;
  }

  /**
   * Inizializzazione database
   *
   * @throws SQLException
   * @throws FileNotFoundException
   */
  public void initeDb() throws SQLException, FileNotFoundException {
    clearDb();
    Path path = Paths.get("src", "test", "resources", "backup.sql");
    String absolutePath = String.valueOf(path.toAbsolutePath());
    File file = new File(absolutePath);
    // Each connection goes back to the pool: an open session can hold H2 locks
    // that block the next schema change forever.
    try (Connection connection = mockConnection.getConnection();
         FileReader script = new FileReader(file)) {
      RunScript.execute(connection, script);
    } catch (IOException e) {
      throw new SQLException("Cannot read " + absolutePath, e);
    }
  }

  /**
   * Cancellazione database
   *
   * @throws SQLException
   */
  public void clearDb() throws SQLException {
    try (Connection connection = mockConnection.getConnection();
         Statement statement = connection.createStatement()) {
      statement.execute("drop all objects");
    }
  }

}
