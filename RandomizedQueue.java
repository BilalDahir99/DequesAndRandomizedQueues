import edu.princeton.cs.algs4.StdRandom;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class RandomizedQueue<Item> implements Iterable<Item> {
    private Item[] array;
    private int size;


    public RandomizedQueue() {
        array = (Item[]) new Object[1];
        size = 0;
    }


    public boolean isEmpty() {
        return size == 0;
    }


    public int size() {
        return size;
    }


    private void resize(int capacity) {
        Item[] newArray = (Item[]) new Object[capacity];
        for (int i = 0; i < size; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
    }


    public void enqueue(Item item) {
        if (item == null) throw new IllegalArgumentException("Cannot enqueue null item");
        if (size == array.length) resize(2 * array.length);
        array[size++] = item;
    }


    public Item dequeue() {
        if (isEmpty()) throw new NoSuchElementException("Queue is empty");
        int index = StdRandom.uniformInt(size);
        Item item = array[index];
        array[index] = array[size - 1];
        array[size - 1] = null;
        size--;
        if (size > 0 && size <= array.length / 4) resize(array.length / 2);
        return item;
    }


    public Item sample() {
        if (isEmpty()) throw new NoSuchElementException("Queue is empty");
        int index = StdRandom.uniformInt(size);
        return array[index];
    }


    public Iterator<Item> iterator() {
        return new RandomizedQueueIterator();
    }

    private class RandomizedQueueIterator implements Iterator<Item> {
        private final Item[] shuffled;
        private int current;

        public RandomizedQueueIterator() {
            shuffled = (Item[]) new Object[size];
            for (int i = 0; i < size; i++) {
                shuffled[i] = array[i];
            }
            StdRandom.shuffle(shuffled);
            current = 0;
        }

        public boolean hasNext() {
            return current < size;
        }

        public Item next() {
            if (!hasNext()) throw new NoSuchElementException("No more items");
            return shuffled[current++];
        }

        public void remove() {
            throw new UnsupportedOperationException("Remove not supported");
        }
    }


    public static void main(String[] args) {
        RandomizedQueue<String> rq = new RandomizedQueue<>();
        rq.enqueue("A");
        rq.enqueue("B");
        System.out.println(rq.dequeue());
        System.out.println(rq.sample());
    }
}
