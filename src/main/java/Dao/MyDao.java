package Dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import DTOs.Applicant;
import DTOs.Application;
import DTOs.Job;
import DTOs.Recruiter;

public class MyDao {
	static EntityManagerFactory emf = Persistence.createEntityManagerFactory("abc");
	static EntityManager em = emf.createEntityManager();
	static EntityTransaction et = em.getTransaction();

	public static void recruiterSignup(Recruiter recruiter) {
		et.begin();
		em.persist(recruiter);
		et.commit();
	}

	public static Recruiter recruiterLogin(String orgName, String password) {
		Query query = em.createQuery("select re from Recruiter re where re.orgName=?");
		query.setParameter(1, orgName);
		Recruiter dbrecruiter = (Recruiter) query.getSingleResult();
		if (dbrecruiter != null && dbrecruiter.getOrgPassword().equals(password)) {
			return dbrecruiter;
		}
		return null;
	}

	public static void recruiterJob(int recruiterId, Job job) {
		Recruiter recruiter = em.find(Recruiter.class, recruiterId);
		if (recruiter.getJobs() == null) {
			List<Job> jobs = new ArrayList<Job>();
			jobs.add(job);
		} else {
			recruiter.getJobs().add(job);
		}
		et.begin();
		em.merge(recruiter);
		et.commit();
	}

	public static List<Job> findJobsByRecruiterId(int recruiterId) {
		List<Job> jobs = em.find(Recruiter.class, recruiterId).getJobs();
		return jobs;
	}

	public static Job findJobByJobId(int jobId) {
		Job job = em.find(Job.class, jobId);
		return job;
	}

	public static void updateJob(Job job) {
		et.begin();
		em.merge(job);
		et.commit();
	}

	public static void applicantSignup(Applicant applicant) {
		et.begin();
		em.persist(applicant);
		et.commit();
	}

	public static Applicant applicantLogin(String email, String password) {
		Query query = em.createQuery("select ap from Applicant ap where ap.email=?");
		query.setParameter(1, email);
		Applicant applicant = (Applicant) query.getSingleResult();
		if (applicant != null && applicant.getPassword().equals(password)) {
			return applicant;
		}
		return null;
	}

	public static void applicantJobApply(int applicantid, int jobid) {
		Applicant ap = em.find(Applicant.class, applicantid);
		Job job = em.find(Job.class, jobid);
		LocalDate date = LocalDate.now();
		String stringdate = String.valueOf(date);
		Application application = new Application(applicantid, "pending", stringdate, job.getDesignation(),
				job.getSalary(), job.getExperience(), job.getLocation(), job.getSkill());
		ap.getApplications().add(application);
		job.getApplications().add(application);
		
		et.begin();
		em.merge(ap);
		em.merge(job);
		et.commit();
	}
	
	public static List<Application> viewApplicationsByApplicantId(int applicantid){
		return em.find(Applicant.class, applicantid).getApplications();
	}
	
	public static List<Application> viewApplicationsByJobId(int jobid){
		return em.find(Job.class, jobid).getApplications(); 
	}
}
