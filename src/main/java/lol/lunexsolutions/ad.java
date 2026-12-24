package lol.lunexsolutions;

import java.io.IOException;

public interface ad extends AutoCloseable {
   void render(bl arg1) throws IOException;

   void reload();

   @Override
   void close();
}
