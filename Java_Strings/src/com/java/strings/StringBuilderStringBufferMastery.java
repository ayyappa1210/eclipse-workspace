package com.java.strings;

public class StringBuilderStringBufferMastery {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 // StringBuilder Examples (Non-Thread-Safe, Faster)
        System.out.println("--- StringBuilder Examples ---");
        StringBuilder sb = new StringBuilder();

        // Appending
        sb.append("Hello");
        sb.append(" ");
        sb.append("World!");
        System.out.println("Appended: " + sb);

        // Inserting
        sb.insert(5, ", Java");
        System.out.println("Inserted: " + sb);

        // Replacing
        sb.replace(0, 5, "Hi");
        System.out.println("Replaced: " + sb);

        // Deleting
        sb.delete(8, 14);
        System.out.println("Deleted: " + sb);

        // Reversing
        StringBuilder reversed = new StringBuilder("reverse me");
        reversed.reverse();
        System.out.println("Reversed: " + reversed);

        //Capacity and length
        StringBuilder cap = new StringBuilder("short");
        System.out.println("Capacity: " + cap.capacity());
        System.out.println("Length: " + cap.length());

        //StringBuffer Examples (Thread-Safe, Slower)
        System.out.println("\n--- StringBuffer Examples ---");
        StringBuffer sbuf = new StringBuffer();

        // Appending
        sbuf.append("This is");
        sbuf.append(" ");
        sbuf.append("StringBuffer.");
        System.out.println("Appended: " + sbuf);

        // Inserting
        sbuf.insert(7, " a");
        System.out.println("Inserted: " + sbuf);

        // Replacing
        sbuf.replace(0, 4, "That");
        System.out.println("Replaced: " + sbuf);

        // Deleting
        sbuf.delete(9, 13);
        System.out.println("Deleted: " + sbuf);

        // Reversing
        StringBuffer reversedBuf = new StringBuffer("esrever");
        reversedBuf.reverse();
        System.out.println("Reversed: " + reversedBuf);

        //Capacity and length
        StringBuffer capBuf = new StringBuffer("tiny");
        System.out.println("Capacity: " + capBuf.capacity());
        System.out.println("Length: " + capBuf.length());

        //Performance Comparison (Illustrative)
        System.out.println("\n--- Performance Comparison ---");
        long startTimeSB = System.nanoTime();
        StringBuilder performanceSB = new StringBuilder();
        for (int i = 0; i < 100000; i++) {
            performanceSB.append("a");
        }
        long endTimeSB = System.nanoTime();
        System.out.println("StringBuilder time: " + (endTimeSB - startTimeSB) + " ns");

        long startTimeBuf = System.nanoTime();
        StringBuffer performanceBuf = new StringBuffer();
        for (int i = 0; i < 100000; i++) {
            performanceBuf.append("a");
        }
        long endTimeBuf = System.nanoTime();
        System.out.println("StringBuffer time: " + (endTimeBuf - startTimeBuf) + " ns");

	}

}
