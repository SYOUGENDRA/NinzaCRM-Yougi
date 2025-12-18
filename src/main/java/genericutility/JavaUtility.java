package genericutility;


import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	
	
	public int togetRandomNo() {
		Random  ran=new Random();
		int randomcount =ran.nextInt(500);
		return randomcount;
		
	}
	 public char randomAlphabets() {
		 char letter;
		 Random rand = new Random();
		 if(rand.nextBoolean()) {
			 letter =(char)('a'+rand.nextInt(26));
		 }
		 else{
			 letter =(char)('A'+rand.nextInt(26));
		 }
		return letter;
		 
	 }
public String getCurrentdate() {
		 
		 Date date=new Date();
	      SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
	      String currentDate =sim.format(date);
		return currentDate;
	      
}
	 public String togetRequireddate(int days) {
		 
		 Date date=new Date();
	      SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
	      sim.format(date);
	      Calendar cal=sim.getCalendar();
	      cal.add(Calendar.DAY_OF_MONTH,30);
	      String datereq=sim.format(cal.getTime());
	      String currentDate =sim.format(date);
		return datereq;
		
	 }
}
