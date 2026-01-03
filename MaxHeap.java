public class MaxHeap {

    Object[] heap;
    int size;
    int capacity;

    public MaxHeap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new Object[capacity];
    }

    public void insert(Object val) {
        if (size == capacity) {
            throw new RuntimeException("Heap is full");
        }
        heap[size] = val;
        size++;
        heapifyUp(size - 1);
    }

    public Object extractMax() {
        if (size == 0) {
            throw new RuntimeException("Heap is empty");
        }
        Object max = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapifyDown(0);
        return max;
    }

    void heapifyUp(int index) {
        int parentIndex = (index - 1) / 2;
        while (index > 0 && compare(heap[index], heap[parentIndex]) > 0) {
            swap(index, parentIndex);
            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    void heapifyDown(int index) {
        int maxIndex = index;
        int leftChild = 2 * index + 1;
        int rightChild = 2 * index + 2;

        if (leftChild < size && compare(heap[leftChild], heap[maxIndex]) > 0) {
            maxIndex = leftChild;
        }

        if (rightChild < size && compare(heap[rightChild], heap[maxIndex]) > 0) {
            maxIndex = rightChild;
        }

        if (index != maxIndex) {
            swap(index, maxIndex);
            heapifyDown(maxIndex);
        }
    }

    int compare(Object a, Object b) {
        return ((Comparable) a).compareTo(b);
    }

    void swap(int i, int j) {
        Object temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public int size() {
        return size;
    }
}