package StringBufferAndStringBuilder;

public class StringBufferMethods {

    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Hello");

        // 1. append() - Adds content at the end
        sb.append(" Java");
        System.out.println("append(): " + sb);

        // 2. insert() - Inserts content at a specified index
        sb.insert(5, " World");
        System.out.println("insert(): " + sb);

        // 3. replace() - Replaces characters between start and end-1
        sb.replace(6, 11, "Python");
        System.out.println("replace(): " + sb);

        // 4. delete() - Deletes characters between start and end-1
        sb.delete(6, 12);
        System.out.println("delete(): " + sb);

        // 5. deleteCharAt() - Deletes character at specified index
        sb.deleteCharAt(5);
        System.out.println("deleteCharAt(): " + sb);

        // 6. reverse() - Reverses the string
        sb.reverse();
        System.out.println("reverse(): " + sb);

        // 7. length() - Returns the number of characters
        System.out.println("length(): " + sb.length());

        // 8. capacity() - Returns current capacity
        System.out.println("capacity(): " + sb.capacity());

        // 9. charAt() - Returns character at specified index
        System.out.println("charAt(): " + sb.charAt(0));

        // 10. setCharAt() - Changes character at specified index
        sb.setCharAt(0, 'A');
        System.out.println("setCharAt(): " + sb);

        // 11. substring() - Returns substring
        System.out.println("substring(): " + sb.substring(0, 3));

        // 12. subSequence() - Returns character sequence
        System.out.println("subSequence(): " + sb.subSequence(0, 3));

        // 13. indexOf() - Returns first occurrence index
        System.out.println("indexOf(): " + sb.indexOf("J"));

        // 14. lastIndexOf() - Returns last occurrence index
        System.out.println("lastIndexOf(): " + sb.lastIndexOf("a"));

        // 15. ensureCapacity() - Ensures minimum capacity
        sb.ensureCapacity(50);
        System.out.println("ensureCapacity(): " + sb.capacity());

        // 16. trimToSize() - Reduces capacity to current length
        sb.trimToSize();
        System.out.println("trimToSize(): " + sb.capacity());

        // 17. setLength() - Changes the length
        sb.setLength(3);
        System.out.println("setLength(): " + sb);

        // 18. isEmpty() - Checks whether length is zero
        System.out.println("isEmpty(): " + sb.isEmpty());

        // 19. toString() - Converts StringBuffer into String
        String str = sb.toString();
        System.out.println("toString(): " + str);

        // 20. getChars() - Copies characters into a char array
        char[] ch = new char[3];
        sb.getChars(0, 3, ch, 0);
        System.out.print("getChars(): ");
        System.out.println(ch);
        
     // 21. substring() - Returns a portion of StringBuffer as String
        String sub = sb.substring(0, 3);

        System.out.println("substring(): " + sub);
        System.out.println("Return Data Type: " + sub.getClass().getSimpleName());

        // 22. toString() - Converts StringBuffer into String
        String str1 = sb.toString();

        System.out.println("toString(): " + str1);
        System.out.println("Return Data Type: " + str1.getClass().getSimpleName());
    }
}

//Important notes for interviews:
//- Default StringBuffer capacity = 16.
//- If initialized with "Hello", capacity = 5 + 16 = 21.
//- length() and capacity() are different.
//- substring() does not modify the original StringBuffer.
//- setLength() can truncate content or increase length (new positions are filled with null characters).
//- ensureCapacity() guarantees minimum capacity, not exact capacity.
