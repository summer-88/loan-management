package com.lipalater.loan.batch.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.listener.ChunkListener;
import org.springframework.batch.infrastructure.item.Chunk;

public class DemoChunkListener implements ChunkListener<Object, Object> {

  private final Logger logger = LoggerFactory.getLogger(DemoChunkListener.class);

  @Override
  public void beforeChunk(Chunk<Object> chunk) {
    logger.info("---> beforeChunk: size={}", chunk.size());
  }

  @Override
  public void afterChunk(Chunk<Object> chunk) {
    logger.info("---> afterChunk: size={}", chunk.size());
  }
}
