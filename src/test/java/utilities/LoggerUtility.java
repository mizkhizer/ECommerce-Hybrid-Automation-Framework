package utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



public class LoggerUtility 
{

    private LoggerUtility() {
    	
    }
    
    
    public static final Logger  logger = LogManager.getLogger(LoggerUtility.class);

}



