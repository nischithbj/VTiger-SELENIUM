package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class propertiesUtility {
	/**
	 * This is a generic method to fetch data from Properties file
	 * @param key
	 * @return
	 * @throws IOException
	 */
		public String getDataFromproperties(String key) throws IOException {
			FileInputStream fis =new FileInputStream(IPathUtility.proprtiesPath);
			Properties prop = new Properties();
			prop.load(fis);
			String value=prop.getProperty(key);
			return value;
		}


			public void writeDataToProperties(String key,String value,String comment) throws IOException{
					FileInputStream fis =new FileInputStream(IPathUtility.proprtiesPath);
					Properties prop = new Properties();
					prop.load(fis);
					prop.setProperty(key, value);
					FileOutputStream fos = new FileOutputStream(IPathUtility.proprtiesPath);
					prop.store(fos, comment);
				}


//			public String getDataFromProerties(String string) {
//				// TODO Auto-generated method stub
//				return null;
//			}


}