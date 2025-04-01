package com.side_project.pr_crud_bo_api.batch.config;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.DuplicateJobException;
import org.springframework.batch.core.configuration.support.DefaultBatchConfiguration;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * packageName : com.side_project.pr_crud_bo_api.batch.config
 * fileName : BatchConfig
 * author : Hye
 * date : 2025. 3. 29.
 * description : job -> step -> tesklet
 *              스케줄러 없이 배치만 자동 실행할 시 extends DefaultBatchConfiguration 제거
 * =====================================================
 * DATE                 AUTHOR              NOTE
 * -----------------------------------------------------
 * 2025. 3. 29.           Hye            최초 생성
 */

@Configuration // job 정의
@RequiredArgsConstructor
public class BatchConfig extends DefaultBatchConfiguration {

    @Bean
    public Job testJob(JobRepository jobRepository,PlatformTransactionManager transactionManager) throws DuplicateJobException {
        Job job = new JobBuilder("exampleJob",jobRepository) // job 생성
                .start(testStep1(jobRepository,transactionManager))
                .next(testStep2(jobRepository,transactionManager))
                .build();
        return job;
    }

    @Bean
    public Step testStep1(JobRepository jobRepository,PlatformTransactionManager transactionManager){
        Step step1 = new StepBuilder("testStep1",jobRepository) // step 생성
                .tasklet(testTasklet1(),transactionManager)
                .build();
        return step1;
    }

    @Bean
    public Step testStep2(JobRepository jobRepository,PlatformTransactionManager transactionManager){
        Step step2 = new StepBuilder("testStep2",jobRepository) // step 생성
                .tasklet(testTasklet2(),transactionManager)
                .build();
        return step2;
    }

    @Bean
    public Tasklet testTasklet1(){
        return ((contribution, chunkContext) -> {
            System.out.println("===== step1 실행됨. =====");
            // 원하는 비지니스 로직 작성
            //RepeatStatus.CONTINUABLE //계속 실행
            return RepeatStatus.FINISHED; // 한번만 실행되고 종료
        });
    }

    @Bean
    public Tasklet testTasklet2(){
        return ((contribution, chunkContext) -> {
            System.out.println("===== step2 실행됨. =====");
            // 원하는 비지니스 로직 작성
            //RepeatStatus.CONTINUABLE //계속 실행
            return RepeatStatus.FINISHED; // 한번만 실행되고 종료
        });
    }

}
