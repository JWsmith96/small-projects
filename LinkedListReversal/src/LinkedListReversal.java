/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Joe
 */
public class LinkedListReversal{

	/**
	 * @author ??
	 *
	 */
	static class SinglyLinkedListNode{
		public int data;
		public SinglyLinkedListNode next;

		/**
		 * @param initialData
		 * @param link
		 */
		public SinglyLinkedListNode(int initialData, SinglyLinkedListNode link) {
			data = initialData;
			next = link;
		}

	}

	/**
	 * @author ??
	 *
	 */
	static class SinglyLinkedList{
		public SinglyLinkedListNode head;
		public SinglyLinkedListNode tail;

		/**
		 *
		 */
		public SinglyLinkedList() {
			head = null;
			tail = null;
		}

		/**
		 * @param nodeData
		 */
		public void insertNodeAtEnd(int nodeData) {
			SinglyLinkedListNode node = new SinglyLinkedListNode(nodeData, null);

			if(head == null)
				head = node;
			else
				tail.next = node;

			tail = node;
		}

		public SinglyLinkedListNode listCopy(SinglyLinkedListNode head)
                {
                   SinglyLinkedListNode copyHead;
                   SinglyLinkedListNode copyTail;

                   if (head == null)
                      return null;

                   copyHead = new SinglyLinkedListNode(head.data, null);
                   copyTail = copyHead;

                   insertNodeAtEnd(copyTail.data);

                   while (head.next != null)
                   {
                      head = head.next;
                      insertNodeAtEnd(head.data);
                      //copyTail = copyTail.next;
                   }

                   return copyHead;
                }

		/**
		 * @param head
		 * @return
		 */
		public static SinglyLinkedListNode reverse (SinglyLinkedListNode head) {
                    SinglyLinkedListNode prev = null;
                    SinglyLinkedListNode current = head;
                    SinglyLinkedListNode next = null;

                    while(current != null){
                        next = current.next;
                        current.next = prev;
                        prev = current;
                        current = next;
                    }
                    head = prev;

                    return head;
		}

		/**
		 * @param head
		 */
		public static void printLinkedList(SinglyLinkedListNode head) {
                    SinglyLinkedListNode cursor;

                    for (cursor = head; cursor != null; cursor = cursor.next){
                            System.out.print(cursor.data + " ");
                    }
		}

		/**
		 * @param s
		 */
		public void initializeList(Scanner s) {
                        int numberOfElements = s.nextInt();

                        for(int i = 0; i < numberOfElements; i++){
                            int temp = s.nextInt();
                            insertNodeAtEnd(temp);
                        }
		}
	}

	/**
	 * @param args
	 * @throws FileNotFoundException
	 */
	public static void main(String[] args) throws FileNotFoundException {

		File file = new File("C:\\Users\\Joe\\Desktop\\Projects\\Small Projects\\LinkedListReversal\\input2.txt");
		Scanner sc = new Scanner(file); //read data from a file
		//Scanner sc = new Scanner(System.in); //read data from console

		int t = sc.nextInt(); //t is the number of test cases
		for(int i=0; i< t; ++i) {
			SinglyLinkedList myList = new SinglyLinkedList();
			myList.initializeList(sc); // read data from a file and initialize list
                        SinglyLinkedList copyList = new SinglyLinkedList();
                        copyList.listCopy(myList.head);
			SinglyLinkedListNode headOfReverseList = SinglyLinkedList.reverse(copyList.head); //reverse myList
			SinglyLinkedList.printLinkedList(headOfReverseList); //print the reverse list


		}
	}

}
