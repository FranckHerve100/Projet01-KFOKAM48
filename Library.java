public class Library {
    private Book[] collection;
    private int bookCount;
    private ActivityStack activityStack;

    public Library(int capacity) {
        collection = new Book[capacity]; // Utilisation d'un tableau [cite: 28]
        bookCount = 0;
        activityStack = new ActivityStack(); // Utilisation d'une pile [cite: 31]
    }

    public ActivityStack getActivityStack() {
        return activityStack;
    }

    // --- GESTION DES LIVRES ---
    public void addBook(Book book) {
        if (bookCount < collection.length) {
            collection[bookCount] = book;
            bookCount++;
            activityStack.push("Ajout du livre : " + book.getTitle());
            System.out.println("Livre ajouté avec succès.");
        } else {
            System.out.println("La bibliothèque est pleine.");
        }
    }

    public void removeBook(String isbn) {
        for (int i = 0; i < bookCount; i++) {
            if (collection[i].getIsbn().equals(isbn)) {
                activityStack.push("Suppression du livre : " + collection[i].getTitle());
                // Décaler les éléments
                for (int j = i; j < bookCount - 1; j++) {
                    collection[j] = collection[j + 1];
                }
                collection[bookCount - 1] = null;
                bookCount--;
                System.out.println("Livre supprimé avec succès.");
                return;
            }
        }
        System.out.println("Livre introuvable.");
    }

    public void displayAllBooks() {
        if (bookCount == 0) System.out.println("Aucun livre dans la bibliothèque.");
        for (int i = 0; i < bookCount; i++) {
            System.out.println(collection[i]);
        }
    }

    // --- ALGORITHMES DE RECHERCHE ---
    // Recherche linéaire [cite: 37]
    public Book linearSearchByTitle(String title) {
        activityStack.push("Recherche linéaire (Titre) : " + title);
        for (int i = 0; i < bookCount; i++) {
            if (collection[i].getTitle().equalsIgnoreCase(title)) {
                return collection[i];
            }
        }
        return null;
    }

    // Recherche binaire (Nécessite que le tableau soit trié) [cite: 38, 39]
    public Book binarySearchByIsbn(String isbn) {
        activityStack.push("Recherche binaire (ISBN) : " + isbn);
        selectionSortByIsbn(); // Sécurisation du tri avant la recherche binaire [cite: 39]
        
        int left = 0;
        int right = bookCount - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int res = isbn.compareTo(collection[mid].getIsbn());

            if (res == 0) return collection[mid];
            if (res > 0) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }

    // --- ALGORITHMES DE TRI ---
    // Tri à bulles par Titre [cite: 42, 80]
    public void bubbleSortByTitle() {
        activityStack.push("Tri des livres (Bubble Sort) par titre.");
        for (int i = 0; i < bookCount - 1; i++) {
            for (int j = 0; j < bookCount - i - 1; j++) {
                if (collection[j].getTitle().compareToIgnoreCase(collection[j + 1].getTitle()) > 0) {
                    Book temp = collection[j];
                    collection[j] = collection[j + 1];
                    collection[j + 1] = temp;
                }
            }
        }
    }

    // Tri par sélection par ISBN
    public void selectionSortByIsbn() {
        for (int i = 0; i < bookCount - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < bookCount; j++) {
                if (collection[j].getIsbn().compareTo(collection[minIdx].getIsbn()) < 0) {
                    minIdx = j;
                }
            }
            Book temp = collection[minIdx];
            collection[minIdx] = collection[i];
            collection[i] = temp;
        }
    }

    // Quicksort par Année de publication [cite: 42]
    public void quickSortByYear() {
        activityStack.push("Tri des livres (QuickSort) par année de publication.");
        quickSort(0, bookCount - 1);
    }

    private void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) {
        int pivot = collection[high].getPublicationYear();
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (collection[j].getPublicationYear() <= pivot) {
                i++;
                Book temp = collection[i];
                collection[i] = collection[j];
                collection[j] = temp;
            }
        }
        Book temp = collection[i + 1];
        collection[i + 1] = collection[high];
        collection[high] = temp;
        return i + 1;
    }
}