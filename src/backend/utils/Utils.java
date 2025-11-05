package backend.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.StringTokenizer;

public class Utils {
	
	public static final String CSV_SEPARATOR = ",";
	public static final String NEW_LINE = "\r\n";
	
	private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm";
	private static final String DATE_FORMAT_NO_TIME = "yyyy-MM-dd";
	private static final String DATE_FORMAT2 = "dd/MM/yyyy HH:mm";
	private static final String DATE_FORMAT2WITHOUTHOUR = "dd/MM/yyyy";
	private static final String TIME_FORMAT = "HH:mm";
	private static final String ONLY_DATE_FORMAT = "dd/MM/yyyy";
	private static final String DATE_FORMATGAP = "dd/MM/yyyy - dd/MM/yyyy";
	
	
	
	public static Date getDateFromString(String str) {
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT);
		Date res = new Date();
		try {
			res = fmt.parse(str);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		
	}
	
	public static Date getDateFromString2(String str) {
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT2);
		Date res = new Date();
		try {
			res = fmt.parse(str);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		
	}
	public static Date getDateFromString3(String str) {
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT2WITHOUTHOUR);
		Date res = new Date();
		try {
			res = fmt.parse(str);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		
	}
	public static Date[] getDateFromStringGap(String str) {
		
		
		SimpleDateFormat fmt = new SimpleDateFormat(ONLY_DATE_FORMAT);
		String inizio = str.substring(0, 10);
		String fine=str.substring(13, 23);
		
		Date res1vero=null;
		Date res = new Date();
		Date res1 = new Date();
		try {
			//aggiungere un secondo alla fine
			res = fmt.parse(inizio);
			 Calendar gcal = new GregorianCalendar();
			    gcal.setTime(res1=fmt.parse(fine));
			    gcal.add(Calendar.DAY_OF_MONTH, 1);
			    res1vero = gcal.getTime();
			
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Date[] date = new Date[2];
		date[0]=res;
		date[1]=res1vero;
		//ora va
		return date;
		
	}
	public static String getStringFromDate(Date date) {
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT);
		
		return fmt.format(date);
		
	}
	public static String getStringFromDate2(Date date) {
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT2);
		
		return fmt.format(date);
		
	}
	public static String getStringFromDate3(Date date) {
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT2WITHOUTHOUR);
		
		return fmt.format(date);
		
	}
	
	public static String getTime(Date date) {
		SimpleDateFormat fmt = new SimpleDateFormat(TIME_FORMAT);
		
		return fmt.format(date);
	}
	public static String getOnlyDate(Date date) {
		SimpleDateFormat fmt = new SimpleDateFormat(ONLY_DATE_FORMAT);
		
		return fmt.format(date);
		
	}
	public static String[] getStringFromDate3(Date[] date) {
		String inizio=null;
		String fine=null;
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT_NO_TIME);
		inizio = fmt.format(date[0]);
		
		fine = fmt.format(date[1]);
		
		String[] datevere = new String[2];
		datevere[0]=inizio;
		datevere[1]=fine;
		System.out.println(inizio);
		//qua sembra nullo
		
		
		return datevere;
		
	}
	
}
