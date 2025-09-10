package Data_Structure;
class Node3{
	int item;
	Node3 left,right;
	public Node3(int key) {
		item = key;
		left = right = null;
	}
}
public class BinaryTree {
	Node3 root;
	BinaryTree(){
		root = null;
	}
		void postorder(Node3 node) {
		if(node == null) 
			return;
			
			//Traverse left
			postorder(node.left);
			// traverse right
			postorder(node.right);
			//traverse root
			System.out.print(node.item+" -> ");
		}
		void inorder(Node3 node) {
			if(node == null)
				return;
			//Traverse left
			inorder(node.left);
			//traverse root
			System.out.print(node.item+" -> ");
			// traverse right
			inorder(node.right);
	}
		
	
		void preorder(Node3 node) {
			if(node == null)
				return;
			//Traverse left
			System.out.print(node.item+" -> ");
			// traverse right
			preorder(node.left);
			//traverse root
			preorder(node.right);	
		}  
	
		public static void main(String[] args) {
			BinaryTree tree = new BinaryTree();
			tree.root = new Node3(1);
			tree.root.left = new Node3(12);
			tree.root.right = new Node3(9);
			tree.root.left.left = new Node3(5);
			tree.root.right.right = new Node3(6);
			
			System.out.print("Inorder Traversal: ");
			tree.inorder(tree.root);
			
			System.out.print("preorder Traversal: ");
			tree.preorder(tree.root);
			
			System.out.print("postorder Traversal: ");
			tree.postorder(tree.root);
		}
}



