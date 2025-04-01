package com.side_project.pr_crud_bo_api.batch.config;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecutionException;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.configuration.JobRegistry;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * packageName : com.side_project.pr_crud_bo_api.batch.config
 * fileName : BatchScheduler
 * author : Hye
 * date : 2025. 3. 29.
 * description :
 * =====================================================
 * DATE                 AUTHOR              NOTE
 * -----------------------------------------------------
 * 2025. 3. 29.           Hye            최초 생성
 */
@RequiredArgsConstructor
@Component
public class BatchScheduler {
    private final JobLauncher jobLauncher;
    private final JobRegistry jobRegistry;

    @Scheduled(cron = "10 * * * * *")
    public void runJobSchedule() {
        String time = LocalDateTime.now().toString();
        try {
            Job job = jobRegistry.getJob("exampleJob"); // job 이름
            JobParametersBuilder jobParam = new JobParametersBuilder().addString("time", time);
            jobLauncher.run(job, jobParam.toJobParameters());
        } catch (JobExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
