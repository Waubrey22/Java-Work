package wiki.model.bean;

import java.sql.Date;

public class Wiki {
	protected int Pid;
	protected String Ptitle;
	protected String Pcategory;
	protected String Pcontent;
	protected Date Pdate;
	
	public Wiki() {
	}

	public Wiki(String Ptitle, String Pcategory, String Pcontent, Date Pdate) {
		this.Ptitle = Ptitle;
		this.Pcategory = Pcategory;
		this.Pcontent = Pcontent;
		this.Pdate = Pdate;
	}
	
	public Wiki(int Pid, String Ptitle, String Pcategory, String Pcontent, Date Pdate) {
		this.Pid = Pid;
		this.Ptitle = Ptitle;
		this.Pcategory = Pcategory;
		this.Pcontent = Pcontent;
		this.Pdate = Pdate;
	}
	
	public int getPid() {
		return Pid;
	}

	public void setPid(int Pid) {
		this.Pid = Pid;
	}
	
	public String getPtitle() {
		return Ptitle;
	}

	public void setPtitle(String Ptitle) {
		this.Ptitle = Ptitle;
	}
	
	public String getPcategory() {
		return Pcategory;
	}

	public void setPCategory(String Pcategory) {
		this.Pcategory = Pcategory;
	}
	
	public String getPcontent() {
		return Pcontent;
	}

	public void setPcontent(String Pcontent) {
		this.Pcontent = Pcontent;
	}
	
	public Date getPdate() {
		return Pdate;
	}

	public void setPdate(Date Pdate) {
		this.Pdate = Pdate;
	}
}
