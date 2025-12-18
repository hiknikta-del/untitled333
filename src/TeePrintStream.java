import java.io.PrintStream;
import java.io.OutputStream;

    // This class "splits" the output stream
    public class TeePrintStream extends PrintStream {
        private final PrintStream second;

        public TeePrintStream(OutputStream main, PrintStream second) {
            super(main);
            this.second = second;
        }

        @Override
        public void write(byte[] buf, int off, int len) {
            try {
                super.write(buf, off, len);
                second.write(buf, off, len);
            } catch (Exception e) {
                // Handle exception
            }
        }

        @Override
        public void flush() {
            super.flush();
            second.flush();
        }
    }

