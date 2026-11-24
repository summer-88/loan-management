package com.lipalater.loan.batch.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.listener.ChunkListener;
import org.springframework.batch.infrastructure.item.Chunk;

@Slf4j
public class DemoChunkListener implements ChunkListener<Object, Object> {

  @Override
  public void beforeChunk(Chunk<Object> chunk) {
    log.info("---> beforeChunk: size={}", chunk.size());
  }

  @Override
  public void afterChunk(Chunk<Object> chunk) {
    log.info("---> afterChunk: size={}", chunk.size());
  }
}
