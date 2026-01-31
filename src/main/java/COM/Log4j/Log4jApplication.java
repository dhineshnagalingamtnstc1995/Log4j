package COM.Log4j;

//import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class Log4jApplication {
	static Logger log=Logger.getLogger(Log4jApplication.class);
	public static void main(String[] args) {
		//BasicConfigurator.configure();
		PropertyConfigurator.configure("Log4j.properties");
		log.info("Information");
		log.error("ErrorMessages");
		log.debug("Debugging");
		log.warn("Warning");
		
		
	}

}
