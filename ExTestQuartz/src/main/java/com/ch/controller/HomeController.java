package com.ch.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ch.service.SchedulerService;

/**
 * Handles requests for the application home page.
 */
@Controller
public class HomeController {
	@Autowired
	SchedulerService SchSvc;
	
	
	
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	@RequestMapping("/")
	public String home() {
		return "home";
	}
	@RequestMapping("/start")
	public String start() {
		try {
			System.out.println(1);
			SchSvc.startScheduler();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "redirect:/";
	}
	@RequestMapping("/end")
	public String end() {
		try {
			System.out.println(2);
			SchSvc.endScheduler();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "redirect:/";
		
	}
}
