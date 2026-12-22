package lol.lunexsolutions;

import java.io.IOException;

public interface AutoCloseableRender extends AutoCloseable {
   void render(Component_BL arg1) throws IOException;

   void reload();

   @Override
   void close();
}
