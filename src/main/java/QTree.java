import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

public class QTree
{
	Node root;

	class Node {
		String txt;
		Node no;
		Node yes;

		Node(String txt, Node no, Node yes) {
			this.txt = txt;
			this.no = no;
			this.yes = yes;
		}
	}

	Scanner in;
	PrintStream out;

	public QTree(InputStream in, PrintStream out) {
		this.out = out;
		this.in = new Scanner(in);

		
		root = new Node(Strings.IS_IT_ALIVE,new Node(Strings.ROCK, null, null),new Node(Strings.DUCK, null, null));
	}

	public void playGame() {
		while (true) {
			root = play(root);
			out.println(Strings.PLAY_AGAIN);
			String again = in.nextLine().trim().toLowerCase();
			if (again.equals("n")) {
				break;
			}
		}
	}

	private Node play(Node node) {
		if (node.yes == null && node.no == null) {
			out.println(Strings.IS_IT_A + node.txt + "?");
			String answer = in.nextLine().trim().toLowerCase();

			if (answer.equals("y")) {
				out.println(Strings.I_WIN);
				return node;
			} else {
				out.println(Strings.WHAT_IS_THE_ANSWER);
				String newAnswer = in.nextLine().trim();

				out.println(Strings.NEW_QUESTION + node.txt + " and a " + newAnswer);
				String newQuestion = in.nextLine().trim();

				out.println("Answering yes to " + newQuestion + " means " + newAnswer + "?");
				String yesMeansNew = in.nextLine().trim().toLowerCase();

				Node newLeaf = new Node(newAnswer, null, null);
				Node oldLeaf = new Node(node.txt, null, null);

				Node questionNode;
				if (yesMeansNew.equals("y")) {
					questionNode = new Node(newQuestion, oldLeaf, newLeaf);
				} else {
					questionNode = new Node(newQuestion, newLeaf, oldLeaf);
				}

				out.println(Strings.THANKS);
				return questionNode;
			}
		}

		out.println(node.txt);
		String ans = in.nextLine().trim().toLowerCase();

		if (ans.equals("y")) {
			node.yes = play(node.yes);
		} else {
			node.no = play(node.no);
		}
		return node;
	}

	public static void main(String[] args) {
		QTree t = new QTree(System.in, System.out);
		t.playGame();
	}
}