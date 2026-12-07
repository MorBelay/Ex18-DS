// מגישים: בלייב מור וחיים אשרף
// כיתה : 50.5

import unit4.collectionsLib.*;

public class Ex18 {


public static void main(String[] args) {

    Stack<Integer> s = new Stack<Integer>();

    s.push(5);
    s.push(4);
    s.push(3);
    s.push(2);
    s.push(1);

    System.out.println("Original sorted stack:");
    System.out.println(s);

    insertSorted(s, 3);

    System.out.println("After inserting 3:");
    System.out.println(s);
}


    // IN: A sorted stack with the smallest number at the top, and an integer x.
    // OUT: Inserts x into the stack while keeping it sorted.
    // סיבוכיות: O(n)
    public static void insertSorted(Stack<Integer> s, int x) {

        Stack<Integer> temp = new Stack<Integer>();

        while (!s.isEmpty() && s.top() < x) {
            temp.push(s.pop());
        }

        s.push(x);

        while (!temp.isEmpty()) {
            s.push(temp.pop());
        }
    }
}