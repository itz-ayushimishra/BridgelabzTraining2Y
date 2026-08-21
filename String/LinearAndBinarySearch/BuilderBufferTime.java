public class BuilderBufferTime {
    public static long testStringBuilder(int count) {
        StringBuilder builder = new StringBuilder();

        long start = System.nanoTime();

        for (int i = 0; i < count; i++) {
            builder.append("hello");
        }

        long end = System.nanoTime();
        return end - start;
    }

    public static long testStringBuffer(int count) {
        StringBuffer buffer = new StringBuffer();

        long start = System.nanoTime();

        for (int i = 0; i < count; i++) {
            buffer.append("hello");
        }

        long end = System.nanoTime();
        return end - start;
    }

    public static void main(String[] args) {
        int count = 1_000_000;

        long builderTime = testStringBuilder(count);
        long bufferTime = testStringBuffer(count);

        System.out.println("Concatenations: " + count);
        System.out.println("StringBuilder time: " + builderTime + " ns");
        System.out.println("StringBuffer time:  " + bufferTime + " ns");
    }
}
