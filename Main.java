import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library(100);
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        // Données d'exemple pour les tests [cite: 56]
        library.addBook(new Book("Le Petit Prince", "Antoine de Saint-Exupéry", "978-0156012195", 1943, "Fable"));
        library.addBook(new Book("1984", "George Orwell", "978-0451524935", 1949, "Dystopie"));

        while (choice != 0) {
            System.out.println("\n--- Système de Gestion de Bibliothèque ---");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Afficher tous les livres");
            System.out.println("3. Rechercher un livre (Linéaire - par Titre)");
            System.out.println("4. Rechercher un livre (Binaire - par ISBN)");
            System.out.println("5. Trier les livres (Bubble Sort - par Titre)");
            System.out.println("6. Trier les livres (QuickSort - par Année)");
            System.out.println("7. Ajouter un emprunteur à un livre");
            System.out.println("8. Voir les activités récentes (Pile)");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // Consommer le saut de ligne

            switch (choice) {
                case 1:
                    System.out.print("Titre : "); String title = scanner.nextLine();
                    System.out.print("Auteur : "); String author = scanner.nextLine();
                    System.out.print("ISBN : "); String isbn = scanner.nextLine();
                    System.out.print("Année de publication : "); int year = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Genre : "); String genre = scanner.nextLine();
                    library.addBook(new Book(title, author, isbn, year, genre));
                    break;
                case 2:
                    library.displayAllBooks();
                    break;
                case 3:
                    System.out.print("Entrez le titre à rechercher : ");
                    String searchTitle = scanner.nextLine();
                    Book found1 = library.linearSearchByTitle(searchTitle);
                    if (found1 != null) System.out.println("Trouvé : " + found1);
                    else System.out.println("Livre introuvable.");
                    break;
                case 4:
                    System.out.print("Entrez l'ISBN à rechercher : ");
                    String searchIsbn = scanner.nextLine();
                    Book found2 = library.binarySearchByIsbn(searchIsbn);
                    if (found2 != null) System.out.println("Trouvé : " + found2);
                    else System.out.println("Livre introuvable.");
                    break;
                case 5:
                    library.bubbleSortByTitle();
                    System.out.println("Livres triés par titre.");
                    library.displayAllBooks();
                    break;
                case 6:
                    library.quickSortByYear();
                    System.out.println("Livres triés par année de publication.");
                    library.displayAllBooks();
                    break;
                case 7:
                    System.out.print("Entrez le titre du livre : ");
                    String bookTitle = scanner.nextLine();
                    Book targetBook = library.linearSearchByTitle(bookTitle);
                    if (targetBook != null) {
                        System.out.print("Nom de l'emprunteur : ");
                        String borrower = scanner.nextLine();
                        targetBook.getBorrowingHistory().addBorrower(borrower);
                        library.getActivityStack().push("Nouvel emprunt de '" + bookTitle + "' par " + borrower);
                        System.out.println("Historique d'emprunt : " + targetBook.getBorrowingHistory().getBorrowers());
                    } else {
                        System.out.println("Livre introuvable.");
                    }
                    break;
                case 8:
                    library.getActivityStack().displayActivities();
                    break;
            }
        }
        scanner.close();
    }
}