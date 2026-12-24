package com.larpclient;

import java.io.IOException;

public interface RenderEffectPipeline extends AutoCloseable {
   void render(EntityBoxRenderer arg1) throws IOException;

   void reload();

   @Override
   void close();
}
