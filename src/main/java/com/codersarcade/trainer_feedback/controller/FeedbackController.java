package com.codersarcade.trainer_feedback.controller;

import com.codersarcade.trainer_feedback.dao.FeedbackDao;
import com.codersarcade.trainer_feedback.model.Feedback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackDao feedbackDao;

    // Show home page with link to feedback form
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Display the feedback form
    @GetMapping("/feedback")
    public String showFeedbackForm(Model model) {
        model.addAttribute("feedback", new Feedback());
        return "feedback-form";
    }

    // Process the feedback form submission
    @PostMapping("/submit-feedback")
    public String submitFeedback(@ModelAttribute Feedback feedback, Model model) {
        // Save feedback to the database
        feedbackDao.saveFeedback(feedback);

        // Pass the feedback back to the view for display
        model.addAttribute("feedback", feedback);
        return "feedback-result";
    }
}
