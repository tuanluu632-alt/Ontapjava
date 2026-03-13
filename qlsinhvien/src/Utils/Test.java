package Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.time.LocalDate;
import java.util.Scanner;

import DAO.SVDAO;
import qlsinhvien.ThongTinSV;

public class Test {

	public static void main(String[] args) {
		Connection conn = DBConnection.getConnection();
		if(conn != null) {
			System.out.println("Ket nau thanh can");
	}else {
		System.out.println("loi");
		}
		Scanner sc = new Scanner(System.in);

        while(true){
        	System.out.println("\n");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Xóa sinh viên");
            System.out.println("3. Sửa sinh viên");
            System.out.println("4. Danh sách tất cả SV");
            System.out.println("5. Danh sách theo lớp sinh hoạt");
            System.out.println("6. Danh sách theo ngành");
            System.out.println("7. Sắp xếp theo điểm");
            System.out.println("8. SV sinh theo tháng");
            System.out.println("0. Thoát");

            int chon = sc.nextInt();

            switch(chon){

            case 1:
            	
            	System.out.println("Nhập ngành:");
            	String nganh = sc.next();
            	sc.nextLine();
            	
            	if(!nganh.equalsIgnoreCase("CNTT") && !nganh.equalsIgnoreCase("KTPM")){
            	    System.out.println("Ngành không hợp lệ!");
            	    break;
            	}
            	
            	System.out.println("Nhập mã SV:");
            	String masv = sc.next();
            	sc.nextLine();

            	if(!Validations.maHopLe(masv, nganh)){
            	    System.out.println("Mã sinh viên không đúng với ngành!");
            	    break;
            	}

            	System.out.println("Nhập họ tên:");
            	String ten = sc.nextLine();
            	ten = Validations.chuanHoaTen(ten);

            	System.out.println("Nhập ngày sinh (yyyy-mm-dd):");
            	String ngaySinhStr = sc.nextLine();

            	LocalDate ngaySinh = LocalDate.parse(ngaySinhStr);

            	if(!Validations.checkTuoi(ngaySinh)){
            	    System.out.println("Tuổi không hợp lệ");
            	    break;
            	}

            	System.out.println("Nhập điểm:");
            	double diem = sc.nextDouble();
            	sc.nextLine();

            	
            	System.out.println("Nhập lớp sinh hoạt:");
            	String lop = sc.nextLine();
            	
            	ThongTinSV sv = new ThongTinSV(masv, ten, ngaySinh, nganh, diem, lop);

            	SVDAO dao = new SVDAO();
            	dao.themSV(sv);

            	break;
            	
            case 2:
                SVDAO dao2 = new SVDAO();

                System.out.println("Nhập mã sinh viên cần xóa:");
                String msvXoa = sc.next();

                dao2.xoaSV(msvXoa);

                break;

            case 3:

                SVDAO dao3 = new SVDAO();

                System.out.println("Nhập mã sinh viên cần sửa:");
                String masvSua = sc.next();
                sc.nextLine();

                System.out.println("Nhập họ tên mới:");
                String tenMoi = sc.nextLine();

                System.out.println("Nhập ngày sinh mới (yyyy-mm-dd):");
                String ngaySinhStr2 = sc.nextLine();
                LocalDate ngaySinh2 = LocalDate.parse(ngaySinhStr2);

                System.out.println("Nhập ngành:");
                String nganh2 = sc.nextLine();

                System.out.println("Nhập điểm:");
                double diem2 = sc.nextDouble();
                sc.nextLine();

                System.out.println("Nhập lớp sinh hoạt:");
                String lop2 = sc.nextLine();

                ThongTinSV svSua = new ThongTinSV(masvSua, tenMoi, ngaySinh2, nganh2, diem2, lop2);

                dao3.suaSV(svSua);

                break;
                
            case 4:

                SVDAO dao4 = new SVDAO();
                dao4.hienThiTatCaSV();

                break;
                
            case 5:

                SVDAO dao5 = new SVDAO();

                System.out.println("Nhập lớp sinh hoạt:");
                String timLop = sc.next();

                dao5.hienThiSVTheoLop(timLop);

                break;
                
            case 6:

                SVDAO dao6 = new SVDAO();

                System.out.println("Nhập ngành:");
                String nganhTim = sc.next();

                dao6.hienThiSVTheoNganh(nganhTim);

                break;
                
            case 7:

                SVDAO dao7 = new SVDAO();
                dao7.sapXepTheoDiem();

                break;
                
            case 8:

                SVDAO dao8 = new SVDAO();

                System.out.println("Nhập tháng cần tìm (1-12):");
                int thang = sc.nextInt();

                dao8.hienThiSVTheoThang(thang);

                break;
                
                case 0:
                    return;
            }
        }
	}
	

}
