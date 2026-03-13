package qlsinhvien;

import java.time.LocalDate;
import java.util.Date;

public class ThongTinSV {
	String MSV;
	String hoTen;
	LocalDate ngaySinh;
	String nganhDT;
	double diemTB;
	String lopSH;
	public ThongTinSV(String MSV, String hoTen, LocalDate ngaySinh,String nganhDT, double diemTB,String lopSH) {
		this.MSV=MSV;
		this.hoTen=hoTen;
		this.ngaySinh=ngaySinh;
		this.nganhDT=nganhDT;
		this.diemTB=diemTB;
		this.lopSH=lopSH;
	}
	public String getMSV() {
		return MSV;
	}
	public void setMSV(String mSV) {
		MSV = mSV;
	}
	public String getHoTen() {
		return hoTen;
	}
	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}
	public LocalDate getNgaySinh() {
		return ngaySinh;
	}
	public void setNgaySinh(LocalDate ngaySinh) {
		this.ngaySinh = ngaySinh;
	}
	public String getNganhDT() {
		return nganhDT;
	}
	public void setNganhDT(String nganhDT) {
		this.nganhDT = nganhDT;
	}
	public double getDiemTB() {
		return diemTB;
	}
	public void setDiemTB(double diemTB) {
		this.diemTB = diemTB;
	}
	public String getLopSH() {
		return lopSH;
	}
	public void setLopSH(String lopSH) {
		this.lopSH = lopSH;
	}

}
