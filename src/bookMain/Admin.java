package bookMain;

public abstract class Admin {

	private String name;
	private String city;
	private long pincode;
	private long mobileNo;
	
	public Admin(String name, String city, long pincode, long mobileNo) {
		super();
		this.name = name;
		this.city = city;
		this.pincode = pincode;
		this.mobileNo = mobileNo;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public long getPincode() {
		return pincode;
	}
	public void setPincode(long pincode) {
		this.pincode = pincode;
	}
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
	
	
}
