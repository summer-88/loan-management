package com.lipalater.loan.batch.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.ChunkListener;
import org.springframework.batch.core.scope.context.ChunkContext;

import java.util.Arrays;

public class DemoChunkListener implements ChunkListener {

    private final Logger logger = LoggerFactory.getLogger(DemoChunkListener.class);

    @Override
    public void beforeChunk(ChunkContext context) {
        logger.info("---> beforeChunk: {}", Arrays.stream(context.attributeNames()).toArray());
    }

    @Override
    public void afterChunk(ChunkContext context) {
        logger.info("---> afterChunk: {}", Arrays.stream(context.attributeNames()).toArray());
    }
}
