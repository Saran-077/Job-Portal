package DTOs;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;


@Entity
public class Recruiter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String orgName;
	private String orgPassword; 
	private String orgAbout;
	private String orgWebsite;
	private String EmpCount; 
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Job> jobs;

	public Recruiter() {
		super();
	}

	public Recruiter(String orgName, String orgPassword, String orgAbout, String orgWebsite, String empCount,
			List<Job> jobs) {
		super();
		this.orgName = orgName;
		this.orgPassword = orgPassword;
		this.orgAbout = orgAbout;
		this.orgWebsite = orgWebsite;
		EmpCount = empCount;
		this.jobs = jobs;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOrgName() {
		return orgName;
	}

	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public String getOrgAbout() {
		return orgAbout;
	}

	public void setOrgAbout(String orgAbout) {
		this.orgAbout = orgAbout;
	}

	public String getOrgWebsite() {
		return orgWebsite;
	}

	public void setOrgWebsite(String orgWebsite) {
		this.orgWebsite = orgWebsite;
	}

	public String getEmpCount() {
		return EmpCount;
	}

	public void setEmpCount(String empCount) {
		EmpCount = empCount;
	}

	public List<Job> getJobs() {
		return jobs;
	}

	public void setJobs(List<Job> jobs) {
		this.jobs = jobs;
	}

	public String getOrgPassword() {
		return orgPassword;
	}

	public void setOrgPassword(String orgPassword) {
		this.orgPassword = orgPassword;
	}
}
