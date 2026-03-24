import java.util.ArrayList;
import java.util.NoSuchElementException;

class PowerOfTwoMaxHeap {

    private final ArrayList<Integer> heap;
    private final int branchingExponent;
    private final int branchingFactor;

    public PowerOfTwoMaxHeap(int branchingExponent) {
        if (branchingExponent < 0) {
            throw new IllegalArgumentException("branchingExponent must be >= 0");
        }

        this.branchingExponent = branchingExponent;
        this.branchingFactor = 1 << branchingExponent;
        this.heap = new ArrayList<>();
    }

    public void insert(int value) {
        heap.add(value);
        heapifyUp(heap.size() - 1);
    }

    public int popMax() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        int maxValue = heap.get(0);
        int lastValue = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastValue);
            heapifyDown(0);
        }

        return maxValue;
    }

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    private void heapifyUp(int index) {
        int currentIndex = index;

        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / branchingFactor;

            if (heap.get(currentIndex) > heap.get(parentIndex)) {
                swap(currentIndex, parentIndex);
                currentIndex = parentIndex;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {
        int currentIndex = index;

        while (true) {
            int largestIndex = currentIndex;

            int firstChildIndex = currentIndex * branchingFactor + 1;

            for (int i = 0; i < branchingFactor; i++) {
                int childIndex = firstChildIndex + i;

                if (childIndex < heap.size() &&
                        heap.get(childIndex) > heap.get(largestIndex)) {
                    largestIndex = childIndex;
                }
            }

            if (largestIndex != currentIndex) {
                swap(currentIndex, largestIndex);
                currentIndex = largestIndex;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}

public class Main {
    public static void main(String[] args) {
        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(2); // 2^2 = 4 children per node

        heap.insert(10);
        heap.insert(40);
        heap.insert(15);
        heap.insert(30);

        while (!heap.isEmpty()) {
            System.out.println(heap.popMax());
        }
    }
}
