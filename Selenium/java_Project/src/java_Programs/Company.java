package java_Programs;

public class Company {

	int cid;
	String cname;
	long mobno;
	Employ emp;
	
	public void setCid(int cid) {
		
		this.cid=cid;
	}
	
	public int getCid() {
		
		return cid;
	}
	
	
	public void setCname(String cname) {
		
		this.cname=cname;
	}
	
	public String getCname() {
		
		return cname;
	}
	
	public void setMobno(long mobno) {
		
		this.mobno=mobno;
	}
	public long getMobno() {
		
		return mobno;
	}
	
	public void setEmp(Employ emp) {
		
		this.emp=emp;
	}
	
	public Employ getEmp() {
		
		return emp;
	}
}
