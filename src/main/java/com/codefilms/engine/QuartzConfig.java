package com.codefilms.engine;

import org.quartz.CronScheduleBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class QuartzConfig {  
 
    @Bean 
    public JobDetail failedTransactionsJob() {  
        return JobBuilder.newJob(FailedTransactionsJob.class)  
                .withIdentity("failedTransactionsJob")  
                .storeDurably()  
                .build();  
    }  
 
    @Bean 
    public Trigger failedTransactionsJobTrigger() {  
        return TriggerBuilder.newTrigger()  
                .forJob(failedTransactionsJob())  
                .withIdentity("failedTransactionsJobTrigger")  
                .withSchedule(CronScheduleBuilder.cronSchedule("0/30 * * * * ?")) // Executes every 30 seconds  
                .build();  
    } 
    
    
}