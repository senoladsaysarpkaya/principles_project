package entities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BookStorage {
    private static List<Book> books = new ArrayList<>(Arrays.asList(
            new Book(
                    "Crime and Punishment",
                    "Dostoevsky",
                    "Literary fiction",
                    "Crime and Punishment follows the mental anguish and moral dilemmas of Rodion Raskolnikov, an impoverished former law student in Saint Petersburg who plans to kill an unscrupulous pawnbroker, an old woman who stores money and valuable objects in her flat. He theorises that with the money he could liberate himself from poverty and go on to perform great deeds, and seeks to convince himself that certain crimes are justifiable if they are committed in order to remove obstacles to the higher goals of \"extraordinary\" men. Once the deed is done, however, he finds himself wracked with confusion, paranoia, and disgust. His theoretical justifications lose all their power as he struggles with guilt and horror and is confronted with both internal and external consequences of his deed.",
                    720
            ),
            new Book(
                    "The Way of Kings",
                    "Brandon Sanderson",
                    "Epic fantasy",
                    "One of the best fantasy worlds created ever. The Way of Kings takes place on the world of Roshar, where war is constantly being waged on the Shattered Plains, and the Highprinces of Alethkar fight to avenge a king that died many moons ago.",
                    1007
            ),
            new Book(
                    "The Disconnected (Tutunamayanlar)",
                    "Oğuz Atay",
                    "Post-modern novel",
                    "The novel follows Turgut Özben as he investigates the suicide of his friend Selim Işık. Through this journey, he uncovers the lives of 'the disconnected'—individuals who fail to adapt to social norms—and begins to question his own existence in modern society.",
                    714
            ),
            new Book(
                    "1984",
                    "George Orwell",
                    "Dystopia",
                    "A satire on totalitarianism, 1984 is a testament to the potential power of modern political systems, and the dark side of human nature: as O’Brien tells Winston, ‘the object of power is power'.",
                    328
            )
    ));

    public List<Book> getBooksAsList() {
        return books;
    }

    public void add(Book book) {
        books.add(book);
    }

    public void remove(Book book) {
        books.remove(book);
    }

    public boolean contains(Book book) {
        return books.contains(book);
    }
}
