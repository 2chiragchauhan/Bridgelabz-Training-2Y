public class Q4{//StringComparison
    public static void main(String[] args) {
        int n = 1000000;

        StringBuilder sb = new StringBuilder();
        long start = System.nanoTime();

        for (int i = 0; i < n; i++) {
            sb.append("hello");
        }

        long end = System.nanoTime();
        long builderTime = end - start;

        StringBuffer buffer = new StringBuffer();
        start = System.nanoTime();

        for (int i = 0; i < n; i++) {
            buffer.append("hello");
        }

        end = System.nanoTime();
        long bufferTime = end - start;

        System.out.println("StringBuilder Time: " + builderTime + " ns");
        System.out.println("StringBuffer Time: " + bufferTime + " ns");
    }
}