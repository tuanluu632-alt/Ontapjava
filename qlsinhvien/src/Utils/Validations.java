package Utils;

import java.time.LocalDate;
import java.time.Period;

public class Validations {
	public static boolean maHopLe(String masv, String nganh) {
		 if (masv.length() != 10)
	            return false;
	        String so =masv.substring(0, 6);
	        if (nganh.equals("CNTT") && so.equals("455105"))
	            return true;

	        if (nganh.equals("KTPM") && so.equals("455109"))
	            return true;
		return false;
		
	}
	
	public static boolean checkDiem(double diem) {
	    return diem >= 0.0 && diem <= 10.0;
	}
	
	public static boolean checkNganh(String nganh) {
	    return nganh.equals("CNTT") || nganh.equals("KTPM");
	}
	
	public static String chuanHoaTen(String ten){

	    ten = ten.trim().toLowerCase();

	    String[] words = ten.split("\\s+");
	    String kq = "";

	    for(String w : words){

	        kq += Character.toUpperCase(w.charAt(0)) + w.substring(1) + " ";
	    }

	    return kq.trim();
	}
	
	public static boolean checkTuoi(LocalDate ngaySinh){

	    int tuoi = Period.between(ngaySinh, LocalDate.now()).getYears();

	    return tuoi >= 15 && tuoi <= 110;
	}

}
