package com.komal.jobtracker;

import com.komal.jobtracker.model.Job;
import com.komal.jobtracker.service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;

@Controller
public class HomeController {

    private final JobService jobService;

    public HomeController(JobService jobService) {
        this.jobService = jobService;
    }

    // Dashboard - List all jobs
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("jobs", jobService.getAllJobs());
        model.addAttribute("totalJobs", jobService.getAllJobs().size());
        model.addAttribute("interviewCount", jobService.countByStatus("Interview"));
        model.addAttribute("offerCount", jobService.countByStatus("Offer"));
        model.addAttribute("appliedCount", jobService.countByStatus("Applied"));
        model.addAttribute("rejectedCount", jobService.countByStatus("Rejected"));
        return "index";
    }

    // Show Add Job Form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("job", new Job());
        return "add-job";
    }

    // Show Edit Job Form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Job job = jobService.getJobById(id);
        if (job.getAppliedDate() == null) {
            job.setAppliedDate(LocalDate.now());
        }
        model.addAttribute("job", job);
        return "add-job";
    }

    // Save or Update Job
    @PostMapping("/saveJob")
    public String saveJob(@ModelAttribute Job job, RedirectAttributes redirectAttributes) {
        boolean isNew = (job.getId() == null);
        jobService.saveJob(job);

        if (isNew) {
            redirectAttributes.addFlashAttribute("successMessage", "✅ Job added successfully!");
        } else {
            redirectAttributes.addFlashAttribute("successMessage", "✏️ Job updated successfully!");
        }

        return "redirect:/";
    }

    // Delete Job
    @GetMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        jobService.deleteJob(id);
        redirectAttributes.addFlashAttribute("successMessage", "🗑️ Job deleted successfully!");
        return "redirect:/";
    }
}
