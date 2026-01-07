class Library{
    String [] books = new String[10];//array to store book names
    int count = 0;
//Automate Library operations
    void addBook(String book){
        books[count] = book;
        
        count++;
        System.out.println(book + "added");
    }

    void showBook(){
        System.out.println("Available books:");
        for(int i = 0 ; i<count ; i++){
            System.out.println(books[i]);
        }
    }

    void issueBook(String book) {
        for(int i = 0 ; i<count ; i++){
            if(books[i].equals(book)){
                System.out.println(book + "issued");
                books[i] = "Issued";
                return;
            }
        }
        System.out.println("Book not found");
    }
}



public class Inheritance_practice_2 {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.addBook("java");
        lib.addBook("Python");

        lib.showBook();
        lib.issueBook("java");
        lib.showBook();

    }
}
