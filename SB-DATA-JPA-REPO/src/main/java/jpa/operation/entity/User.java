package jpa.operation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="sb_data_jpa")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer uid;
	private String uname;
	private Integer uage;
	private String ugender;
	private String uemail;
	private String location;
	
	public User() {
	}
	public User(Integer uid, String uname, Integer uage, String ugender, String uemail, String location) {
		this.uid = uid;
		this.uname = uname;
		this.uage = uage;
		this.ugender = ugender;
		this.uemail = uemail;
		this.location = location;
	}
	public Integer getUid() {
		return uid;
	}
	public void setUid(Integer uid) {
		this.uid = uid;
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public Integer getUage() {
		return uage;
	}
	public void setUage(Integer uage) {
		this.uage = uage;
	}
	public String getUgender() {
		return ugender;
	}
	public void setUgender(String ugender) {
		this.ugender = ugender;
	}
	public String getUemail() {
		return uemail;
	}
	public void setUemail(String uemail) {
		this.uemail = uemail;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	@Override
	public String toString() {
		return "User [uid=" + uid + ", uname=" + uname + ", uage=" + uage + ", ugender=" + ugender + ", uemail="
				+ uemail + ", location=" + location + "]";
	}
}
