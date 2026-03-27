/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Joe
 */
public class SocialNetwork {

    public static void main(String[] args) {

        Graph graph = null;

        System.out.println("Input 1 to load files");
        System.out.println("Input 2 to see friends");
        System.out.println("Input 3 to see friends of friends");
        System.out.println("Input 4 to see friends in common");
        System.out.println("Input 5 to delete a friend");
        System.out.println("Input 6 to see whos the most popular friend");
        System.out.println("Input 0 to exit");
        System.out.println();

        Scanner Input = new Scanner(System.in);
        String input = Input.nextLine();

        do{
        switch(input)
        {
            case "1":
                //loadFiles(graph);
                //Task 1 load files
                try{
                    File file = new File("C:\\Users\\Joe\\Desktop\\Projects\\Small Projects\\SocialNetwork\\friend.txt");
                    Scanner indices = new Scanner(file);
                    int pairs = indices.nextInt();


                    File file2 = new File("C:\\Users\\Joe\\Desktop\\Projects\\Small Projects\\SocialNetwork\\index.txt");
                    Scanner names = new Scanner(file2);
                    int size = names.nextInt();

                    graph = new Graph(size);

                    //populate labels with names
                    for (int i=0; i < graph.size(); i++){
                        int users = names.nextInt();
                        String name = names.nextLine().strip();
                        graph.setLabel(users, name);
                    }

                    //populate edges with indicies
                    for (int i=0; i < pairs; i++){
                        addUndirectedEdge(graph,indices.nextInt(), indices.nextInt());
                    }
                    names.close();
                    indices.close();
                    }catch(FileNotFoundException e){
                        System.err.println("Files not found, please check your directory and try again");
                    }

            break;
            case "2":
                //Task 2 friends list
               friends(graph);
            break;
            case "3":
                //Task 3 friends of friends
                friendsOfFriends(graph);
            break;
            case "4":
                //Task 4 common friends
                friendsInCommon(graph);
            break;
            case "5":
                //Task 5 delete a member
                deleteFriends(graph);
            break;
            case "6":
                //Task 6 Print all by popularity
               popularitySort(graph);
                break;
        }

        System.out.println("Input 1 to load files");
        System.out.println("Input 2 to see friends");
        System.out.println("Input 3 to see friends of friends");
        System.out.println("Input 4 to see friends in common");
        System.out.println("Input 5 to delete a friend");
        System.out.println("Input 6 to see whos the most popular friend");
        System.out.println("Input 0 to exit");
        System.out.println();

        input = Input.nextLine();

        }while(!"0".equals(input));


    }
        public static void addUndirectedEdge(Graph graph, int source, int target){
    	graph.addEdge(source, target);
    	graph.addEdge(target, source);
    }

        public static void loadFiles(Graph graph)
        {

        }

        public static void friends(Graph graph)
        {
             if(graph == null){
                    System.err.println("Network is empty");
                }
                else
                    {
                        System.out.println("Enter a friends name to see their friends list");
                        Scanner Input = new Scanner(System.in);
                        Input = new Scanner(System.in);
                        String name = Input.nextLine();
                        String tempname = null;
                        int vertex = 0;



                        for (int i = 0; i < graph.size(); i++){
                            if(graph.getLabel(i) == null){
                                    System.err.println(name + " has already been deleted");
                                }else{
                                    tempname = graph.getLabel(i).toString();
                                    if(name.equals(tempname)){
                                        vertex = i;
                                    }
                                }
                        }

                        System.out.println("friends of "+name);
                        int [] neighbours = graph.neighbors(vertex);

                        for (int i = 0; i < neighbours.length; i++)
                            System.out.println(graph.getLabel(neighbours[i]));
                }
        }

        public static void friendsOfFriends(Graph graph)
        {
            if(graph == null){
                    System.err.println("Network is empty");
                }
                else
                    {
                        System.out.println("input a friend to see their friends of friends");
                        Scanner Input = new Scanner(System.in);
                        String name = Input.nextLine();
                        String tempname = null;
                        int vertex = 0;

                        for (int i = 0; i < graph.size(); i++){
                            if(graph.getLabel(i) == null){
                                    System.err.println(name + " has already been deleted");
                                }else{
                                    tempname = graph.getLabel(i).toString();
                                    if(name.equals(tempname)){
                                        vertex = i;
                                    }
                                }
                        }

                         boolean[ ]marked = new boolean [graph.size( )];
                        int [] neighbours = graph.neighbors(vertex);
                        int temp;
                        int checked1;
                        int checked2;
                        for (int i = 0; i < neighbours.length; i++){
                            checked1 = neighbours[i];
                            if(!marked[checked1]){
                                System.out.println(graph.getLabel(neighbours[i]));
                                marked[checked1] = true;
                            }
                            temp = neighbours[i];
                            int [] friendsoffriends = graph.neighbors(temp);
                            for (int j = 0; j < friendsoffriends.length; j++){
                                checked2 = friendsoffriends[j];
                                if((!marked[checked1] || !marked[checked2]) && friendsoffriends[j] != vertex){
                                System.out.println(graph.getLabel(friendsoffriends[j]));
                                marked[checked2] = true;
                                }
                            }
                        }
                    }
        }

        public static void friendsInCommon(Graph graph)
        {
            if(graph == null){
                    System.err.println("Network is empty");
                }
                else
                    {
                        System.out.println("input two names on seperate lines to see their common friends");
                        Scanner Input = new Scanner(System.in);
                        String name = Input.nextLine();
                        String name2 = Input.nextLine();
                        String tempname = null;
                        String tempname2 = null;
                        int vertex = 0;
                        int vertex2 = 0;

                        for (int i = 0; i < graph.size(); i++){
                            if(graph.getLabel(i) == null){
                                    System.err.println(name + " has already been deleted");
                                }else{
                                    tempname = graph.getLabel(i).toString();
                                    if(name.equals(tempname)){
                                        vertex = i;
                                    }
                                }
                        }

                        for (int i = 0; i < graph.size(); i++){
                            if(graph.getLabel(i) == null){
                                    System.err.println(name + " has already been deleted");
                                }else{
                                    tempname2 = graph.getLabel(i).toString();
                                    if(name2.equals(tempname2)){
                                        vertex2 = i;
                                    }
                                }
                        }

                        boolean [ ] marked = new boolean [graph.size( )];
                        int [] neighbours2 = graph.neighbors(vertex);
                        int [] neighbours3 = graph.neighbors(vertex2);
                        int next;

                        marked[vertex] = true;
                        marked[vertex2] = true;

                          for (int i=0; i < neighbours2.length; i++){
                            next = neighbours2[i];
                                for (int j=0; j < neighbours3.length; j++){
                                    if(!marked[next] && next == neighbours3[j]){
                                        System.out.println(graph.getLabel(next));
                                        marked[next] = true;
                                    }

                            }
                        }
                    }
        }

        public static void deleteFriends(Graph graph)
        {
             if(graph == null){
                    System.err.println("Network is empty");
                }
                else
                    {
                        System.out.println("Input a friend to delete");
                        Scanner Input = new Scanner(System.in);
                        String name = Input.nextLine();
                        String tempname = null;
                        int vertex = 0;
                        int source = 0;
                        int destination = 0;


                            for (int i = 0; i < graph.size(); i++){
                                if(graph.getLabel(i) == null){
                                    System.err.println(name + " has already been deleted");
                                }else{
                                    tempname = graph.getLabel(i).toString();
                                    if(name.equals(tempname)){
                                        vertex = i;
                                    }
                                }
                            }

                            int [] delete = graph.neighbors(vertex);

                            if(delete.length == 1){
                                source = vertex;
                                destination = delete[0];
                            }
                                else{
                                    source = delete[0];
                                    destination = delete[1];
                                }

                            graph.removeEdge(source, destination);
                            graph.removeEdge(destination, source);

                            graph.setLabel(vertex, null);

                            System.out.println(name + " has been deleted");
                    }
        }

        public static void popularitySort(Graph graph)
        {
            if(graph == null){
                    System.err.println("Network is empty");
                }
                else
                    {
                        int [] popularity = new int[graph.size()];

                        for(int i = 0; i < graph.size(); i++){
                            int count = 0;
                            int [] neighbours = graph.neighbors(i);
                            System.out.println(graph.getLabel(i));
                            for (int j = 0; j < neighbours.length; j++){
                                count++;
                                popularity[i] = count;
                            }

                            System.out.println(popularity[i]);
                            System.out.println("");
                        }
                    }
        }

}
