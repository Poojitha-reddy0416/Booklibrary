// Book Library Management using Singly Linked List
// Operations: Add Book, Search Book by ID, Delete Book by ID
public class booklibrary{
    
    class Node{
        int bookid;
        String title;
        String author;
        int pages;
        Node next;
        Node(int bookid,String title , String author, int pages){
            this.bookid = bookid;
            this.title = title;
            this.author = author;
            this.pages = pages;
            this.next = null;

        
        }
    }
    Node head;
 void addbook(int bookid,String title , String author, int pages){
    Node newNode = new Node(bookid, title,author,pages);
    
        if(head == null){
            head = newNode;
        }else{
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;


        }
        

        }
    
    void displaybooksbyid(int bookid){
        if(head == null){
            System.out.println("no books are in library");
            return;
        }
        Node temp = head;
        while(temp != null){
            if(temp.bookid == bookid){
            System.out.println("bookid:" + temp.bookid);
            System.out.println("title:" + temp.title);
            System.out.println("author:" + temp.author);
            System.out.println("pages:" + temp.pages);
            return;
            
        }
            temp = temp.next;
        }
        System.out.println("book not found");
    }
    void deletebooksbyid(int bookid){
        if(head == null){
            System.out.println("no books are in the library");
            return;
        } 
        if(head.bookid == bookid){
            head = head.next;
            System.out.println("Book deleted successfully");
            return;
        }
        Node temp = head;
        Node prev = null;
        while(temp !=null && temp.bookid != bookid){
             prev = temp;
             temp = temp.next;

        } 
        if(temp == null){
            System.out.println("book not found");
            return;
        }
        prev.next = temp.next;
        System.out.println("book deleted successfully");
    }
    public static void main(String[] args) {
        booklibrary lib = new booklibrary();
        lib.addbook(1,"Revolution 2020", "Chetan bhagat",265);
        lib.addbook(2,"falling in love again","Ruskin bond",300);
        lib.displaybooksbyid(1);
        lib.deletebooksbyid(2 );
        lib.displaybooksbyid(2);
        
    }
 }

