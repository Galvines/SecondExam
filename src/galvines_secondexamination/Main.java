
package galvines_secondexamination;

import galvines_secondexamination.UniqueWordsBST.BST;
import java.util.Scanner;

public class Main {

        public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        BST tree = new BST();

        System.out.println("ENTER A PASSAGE:");
        String passage = scr.nextLine();

        String[] words = passage.replaceAll("[^a-zA-Z ]", "").toLowerCase().split("\\s+");

        for (String word : words) {
            if (!word.isEmpty()) {
                tree.insert(word);
            }
        }

        System.out.println("\nIN-ORDER TRAVERSAL:");
        tree.inorder();

        System.out.println("\n\nPRE-ORDER TRAVARSAL:");
        tree.preorder();

        System.out.println("\n\n\nPOST-ORDER TRAVERSAL:");
        tree.postorder();
    }
}
