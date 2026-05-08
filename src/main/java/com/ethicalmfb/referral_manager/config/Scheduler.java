package com.ethicalmfb.referral_manager.config;

import com.ethicalmfb.referral_manager.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

@Component
@EnableScheduling
public class Scheduler {

    @Autowired
    AppService appService;

    private static final Logger LOG = Logger.getLogger(Scheduler.class.getName());

    @Scheduled(fixedRate = 5 , timeUnit = TimeUnit.MINUTES)
    public void transScheduler() throws Exception {
           LOG.info("Running job to handle Referrer Payment for 20 min interval");
         //appService.handleReferrerPayment();
    }

    @Scheduled(fixedRate = 1 , timeUnit = TimeUnit.MINUTES)
    public void txnScheduler() {
      //  LOG.info("Running job to check transaction status for 5 min interval");
      //  appService.roiModel2();
    }

    // CRON expression: Run at midnight (00:00) on the 1st day of every month
    @Scheduled(cron = "0 0 0 1 * ?")
    public void performTask() {
       // System.out.println("Task executed on: " + LocalDateTime.now());
        // Add your task logic here (e.g., database operations, sending emails, etc.)
    }

/*
    @Scheduled(cron = "* * * * * *")
    public void performTask1() {
        System.out.println("Task executed on: " + LocalDateTime.now());

       // appService.aaa();
        // Add your task logic here (e.g., database operations, sending emails, etc.)
    }
*/
}
