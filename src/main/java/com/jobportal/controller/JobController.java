package com.jobportal.controller;

import jakarta.servlet.http.HttpSession;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import model.Job;
import service.JobService;

@Controller
public class JobController {

    @Autowired
    private JobService service;

    // =========================
    // OPEN HOME PAGE
    // =========================
    
    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String homePage() {
        return "home";
    }

    // =========================
    // OPEN ADD JOB PAGE
    // =========================
    
    @RequestMapping(value = "/addJob", method = RequestMethod.GET)
    public String addJobPage() {
        return "addJob";
    }

    // =========================
    // SAVE JOB
    // =========================
    
    @RequestMapping(value = "/saveJob", method = RequestMethod.POST)
    public String saveJob(@ModelAttribute Job job,
                          Model model) {

        try {

            service.addJob(job);

            model.addAttribute("msg",
                    "Job Added Successfully");

        } catch (Exception e) {

            e.printStackTrace();

            model.addAttribute("msg",
                    "Error Adding Job");
        }

        return "home";
    }

    // =========================
    // VIEW JOBS
    // =========================
    
    @RequestMapping(value = "/viewJobs",
                    method = RequestMethod.GET)

    public String viewJobs(Model model) {

        List<Job> jobs = service.getJobs();

        model.addAttribute("jobs", jobs);

        return "viewJobs";
    }

    // =========================
    // APPLY JOB
    // =========================
    
    @RequestMapping(value = "/applyJob",
                    method = RequestMethod.POST)

    public String applyJob(@RequestParam("jobId") int jobId,
                           HttpSession session,
                           Model model) {

        Integer userId =
                (Integer) session.getAttribute("userId");

        // 🔴 IF USER NOT LOGIN
        if (userId == null) {

            model.addAttribute("msg",
                    "Please Login First");

            return "login";
        }

        try {

            // APPLY JOB
            service.apply(userId, jobId);

            // SUCCESS MESSAGE
            model.addAttribute("successMsg",
                    "Applied Successfully!");

            // LOAD JOBS AGAIN
            List<Job> jobs = service.getJobs();

            model.addAttribute("jobs", jobs);

            // RETURN SAME PAGE
            return "viewJobs";

        } catch (Exception e) {

            e.printStackTrace();

            model.addAttribute("msg",
                    "Error Applying For Job");
        }

        return "viewJobs";
    }
}