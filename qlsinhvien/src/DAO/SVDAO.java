package DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Utils.DBConnection;
import qlsinhvien.ThongTinSV;

public class SVDAO {
	public void themSV(ThongTinSV sv) {
		try {
			Connection conn= DBConnection.getConnection();
			String sql="INSERT INTO sinhvien VALUES (?,?,?,?,?,?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, sv.getMSV());
			ps.setString(2, sv.getHoTen());
            ps.setDate(3, Date.valueOf(sv.getNgaySinh()));
            ps.setString(4, sv.getNganhDT());
            ps.setDouble(5, sv.getDiemTB());
            ps.setString(6, sv.getLopSH());

            ps.executeUpdate();

            System.out.println("\n==============Thêm thành công====================");
		}catch (Exception e){
			e.printStackTrace();
		}
	}
	
	public void xoaSV(String msv) {
		try {
			Connection conn = DBConnection.getConnection();
			String sql = "DELETE FROM sinhvien WHERE MSV = ?";
			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setString(1, msv);

			int kq = ps.executeUpdate();

			if (kq > 0) {
				System.out.println("\n==============Xóa sinh viên thành công==============");
			} else {
				System.out.println("\n==============Không tìm thấy sinh viên==============");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void suaSV(ThongTinSV sv) {
		try {
			Connection conn = DBConnection.getConnection();

			String sql = "UPDATE sinhvien SET hoTen=?, ngaySinh=?, nganhDT=?, diemTB=?, lopSH=? WHERE MSV=?";
			PreparedStatement ps = conn.prepareStatement(sql);

			ps.setString(1, sv.getHoTen());
			ps.setDate(2, Date.valueOf(sv.getNgaySinh()));
			ps.setString(3, sv.getNganhDT());
			ps.setDouble(4, sv.getDiemTB());
			ps.setString(5, sv.getLopSH());
			ps.setString(6, sv.getMSV());

			int kq = ps.executeUpdate();

			if(kq > 0) {
				System.out.println("======= Sửa sinh viên thành công =======");
			}else {
				System.out.println("Không tìm thấy sinh viên");
			}

		}catch(Exception e){
			e.printStackTrace();
		}
	}

	public void hienThiTatCaSV() {
		try {
			Connection conn = DBConnection.getConnection();
			String sql = "SELECT * FROM sinhvien";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			System.out.println("===== Danh sách sinh viên =====");

			while(rs.next()) {
				String msv = rs.getString("MSV");
				String ten = rs.getString("HoTen");
				Date ngaySinh = rs.getDate("NgaySinh");
				String nganh = rs.getString("NganhDT");
				double diem = rs.getDouble("DiemTB");
				String lop = rs.getString("LopSH");

				System.out.println(msv + " | " + ten + " | " + ngaySinh + " | " + nganh + " | " + diem + " | " + lop);
			}

		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void hienThiSVTheoLop(String timLop) {
		try {
			Connection conn = DBConnection.getConnection();
			String sql = "SELECT * FROM sinhvien WHERE LopSH = ?";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, timLop);

			ResultSet rs = ps.executeQuery();

			System.out.println("===== Danh sách sinh viên lớp " + timLop + " =====");

			while(rs.next()) {
				String msv = rs.getString("MSV");
				String ten = rs.getString("HoTen");
				Date ngaySinh = rs.getDate("NgaySinh");
				String nganh = rs.getString("NganhDT");
				double diem = rs.getDouble("DiemTB");

				System.out.println(msv + " | " + ten + " | " + ngaySinh + " | " + nganh + " | " + diem + " | " + timLop);
			}

		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void hienThiSVTheoNganh(String nganh) {
		try {
			Connection conn = DBConnection.getConnection();
			String sql = "SELECT * FROM sinhvien WHERE NganhDT = ?";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, nganh);

			ResultSet rs = ps.executeQuery();

			System.out.println("===== Danh sách sinh viên ngành " + nganh + " =====");

			while(rs.next()) {
				String msv = rs.getString("MSV");
				String ten = rs.getString("HoTen");
				Date ngaySinh = rs.getDate("NgaySinh");
				double diem = rs.getDouble("DiemTB");
				String lop = rs.getString("LopSH");

				System.out.println(msv + " | " + ten + " | " + ngaySinh + " | " + nganh + " | " + diem + " | " + lop);
			}

		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void sapXepTheoDiem() {
		try {
			Connection conn = DBConnection.getConnection();
			String sql = "SELECT * FROM sinhvien ORDER BY DiemTB DESC";

			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			System.out.println("===== Danh sách sinh viên theo điểm TB từ cao xuống thấp =====");

			while(rs.next()) {
				String msv = rs.getString("MSV");
				String ten = rs.getString("HoTen");
				Date ngaySinh = rs.getDate("NgaySinh");
				String nganh = rs.getString("NganhDT");
				double diem = rs.getDouble("DiemTB");
				String lop = rs.getString("LopSH");

				System.out.println(msv + " | " + ten + " | " + ngaySinh + " | " + nganh + " | " + diem + " | " + lop);
			}

		}catch(Exception e){
			e.printStackTrace();
		}
	}

	public void hienThiSVTheoThang(int thang) {
		try {
			Connection conn = DBConnection.getConnection();
			String sql = "SELECT * FROM sinhvien WHERE MONTH(NgaySinh) = ?";

			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, thang);

			ResultSet rs = ps.executeQuery();

			System.out.println("===== Danh sách sinh viên sinh tháng " + thang + " =====");

			while(rs.next()) {
				String msv = rs.getString("MSV");
				String ten = rs.getString("HoTen");
				Date ngaySinh = rs.getDate("NgaySinh");
				String nganh = rs.getString("NganhDT");
				double diem = rs.getDouble("DiemTB");
				String lop = rs.getString("LopSH");

				System.out.println(msv + " | " + ten + " | " + ngaySinh + " | " + nganh + " | " + diem + " | " + lop);
			}

		}catch(Exception e){
			e.printStackTrace();
		}
	}

}
