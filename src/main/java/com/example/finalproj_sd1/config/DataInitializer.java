package com.example.finalproj_sd1.config;

import com.example.finalproj_sd1.entity.LibraryBook;
import com.example.finalproj_sd1.repository.LibraryBookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final LibraryBookRepository bookRepository;

    public DataInitializer(LibraryBookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() > 0) return; // isang beses lang mag-seed

        List<LibraryBook> books = new ArrayList<>();

        // Information Technology
        add(books, "CATC-BK-001", "Clean Code", "Robert C. Martin", "Information Technology");
        add(books, "CATC-BK-002", "Introduction to Algorithms", "Thomas H. Cormen", "Information Technology");
        add(books, "CATC-BK-003", "Head First Java", "Kathy Sierra", "Information Technology");
        add(books, "CATC-BK-004", "Effective Java", "Joshua Bloch", "Information Technology");
        add(books, "CATC-BK-005", "Database System Concepts", "Abraham Silberschatz", "Information Technology");
        add(books, "CATC-BK-006", "Computer Networking: A Top-Down Approach", "James F. Kurose", "Information Technology");
        add(books, "CATC-BK-007", "Operating System Concepts", "Abraham Silberschatz", "Information Technology");
        add(books, "CATC-BK-008", "The Pragmatic Programmer", "Andrew Hunt", "Information Technology");
        add(books, "CATC-BK-009", "Design Patterns", "Erich Gamma", "Information Technology");
        add(books, "CATC-BK-010", "Code Complete", "Steve McConnell", "Information Technology");

        // Mathematics
        add(books, "CATC-BK-011", "Calculus", "James Stewart", "Mathematics");
        add(books, "CATC-BK-012", "Discrete Mathematics and Its Applications", "Kenneth H. Rosen", "Mathematics");
        add(books, "CATC-BK-013", "Linear Algebra and Its Applications", "David C. Lay", "Mathematics");
        add(books, "CATC-BK-014", "Elementary Statistics", "Mario F. Triola", "Mathematics");
        add(books, "CATC-BK-015", "Precalculus", "Michael Sullivan", "Mathematics");
        add(books, "CATC-BK-016", "Introduction to Probability", "Dimitri P. Bertsekas", "Mathematics");
        add(books, "CATC-BK-017", "Elementary Differential Equations", "William E. Boyce", "Mathematics");
        add(books, "CATC-BK-018", "College Algebra", "Robert F. Blitzer", "Mathematics");
        add(books, "CATC-BK-019", "A First Course in Probability", "Sheldon Ross", "Mathematics");
        add(books, "CATC-BK-020", "Mathematical Statistics with Applications", "Dennis Wackerly", "Mathematics");

        // Science
        add(books, "CATC-BK-021", "Campbell Biology", "Lisa A. Urry", "Science");
        add(books, "CATC-BK-022", "Chemistry: The Central Science", "Theodore L. Brown", "Science");
        add(books, "CATC-BK-023", "University Physics", "Hugh D. Young", "Science");
        add(books, "CATC-BK-024", "A Brief History of Time", "Stephen Hawking", "Science");
        add(books, "CATC-BK-025", "Cosmos", "Carl Sagan", "Science");
        add(books, "CATC-BK-026", "The Selfish Gene", "Richard Dawkins", "Science");
        add(books, "CATC-BK-027", "Silent Spring", "Rachel Carson", "Science");
        add(books, "CATC-BK-028", "Physics for Scientists and Engineers", "Raymond A. Serway", "Science");
        add(books, "CATC-BK-029", "Organic Chemistry", "Paula Yurkanis Bruice", "Science");
        add(books, "CATC-BK-030", "Environmental Science", "G. Tyler Miller", "Science");

        // Literature
        add(books, "CATC-BK-031", "Noli Me Tangere", "Jose Rizal", "Literature");
        add(books, "CATC-BK-032", "El Filibusterismo", "Jose Rizal", "Literature");
        add(books, "CATC-BK-033", "To Kill a Mockingbird", "Harper Lee", "Literature");
        add(books, "CATC-BK-034", "1984", "George Orwell", "Literature");
        add(books, "CATC-BK-035", "Pride and Prejudice", "Jane Austen", "Literature");
        add(books, "CATC-BK-036", "The Great Gatsby", "F. Scott Fitzgerald", "Literature");
        add(books, "CATC-BK-037", "Animal Farm", "George Orwell", "Literature");
        add(books, "CATC-BK-038", "Romeo and Juliet", "William Shakespeare", "Literature");
        add(books, "CATC-BK-039", "The Alchemist", "Paulo Coelho", "Literature");
        add(books, "CATC-BK-040", "Lord of the Flies", "William Golding", "Literature");

        // History and Social Studies
        add(books, "CATC-BK-041", "History of the Filipino People", "Teodoro A. Agoncillo", "History and Social Studies");
        add(books, "CATC-BK-042", "Sapiens", "Yuval Noah Harari", "History and Social Studies");
        add(books, "CATC-BK-043", "Guns, Germs, and Steel", "Jared Diamond", "History and Social Studies");
        add(books, "CATC-BK-044", "The Rise and Fall of the Third Reich", "William L. Shirer", "History and Social Studies");
        add(books, "CATC-BK-045", "A People's History of the United States", "Howard Zinn", "History and Social Studies");
        add(books, "CATC-BK-046", "Sociology", "Anthony Giddens", "History and Social Studies");
        add(books, "CATC-BK-047", "Principles of Economics", "N. Gregory Mankiw", "History and Social Studies");
        add(books, "CATC-BK-048", "The Prince", "Niccolo Machiavelli", "History and Social Studies");
        add(books, "CATC-BK-049", "Understanding Psychology", "Charles G. Morris", "History and Social Studies");
        add(books, "CATC-BK-050", "The Wealth of Nations", "Adam Smith", "History and Social Studies");

        // Business and Self-Development
        add(books, "CATC-BK-051", "Principles of Marketing", "Philip Kotler", "Business and Self-Development");
        add(books, "CATC-BK-052", "Financial Accounting", "Jerry J. Weygandt", "Business and Self-Development");
        add(books, "CATC-BK-053", "Management", "Stephen P. Robbins", "Business and Self-Development");
        add(books, "CATC-BK-054", "Good to Great", "Jim Collins", "Business and Self-Development");
        add(books, "CATC-BK-055", "The Lean Startup", "Eric Ries", "Business and Self-Development");
        add(books, "CATC-BK-056", "Rich Dad Poor Dad", "Robert T. Kiyosaki", "Business and Self-Development");
        add(books, "CATC-BK-057", "How to Win Friends and Influence People", "Dale Carnegie", "Business and Self-Development");
        add(books, "CATC-BK-058", "The 7 Habits of Highly Effective People", "Stephen R. Covey", "Business and Self-Development");
        add(books, "CATC-BK-059", "Atomic Habits", "James Clear", "Business and Self-Development");
        add(books, "CATC-BK-060", "Thinking, Fast and Slow", "Daniel Kahneman", "Business and Self-Development");

        bookRepository.saveAll(books);
    }

    private void add(List<LibraryBook> list, String code, String title,
                     String author, String category) {
        list.add(new LibraryBook(code, title, author, category, "AVAILABLE"));
    }
}