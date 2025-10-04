import Sort.BubbleSort;
import Sort.SelectionSort;

public class MainCore {
    public static void main(String[] args) {
        int[] input = {1, 50, 90, 2, 87, 22, 55, 68, 12, 3, 99};

//        SelectionSort selectionSort = new SelectionSort();
//        selectionSort.sort(input);

        BubbleSort bubbleSort = new BubbleSort();
        bubbleSort.sort(input);

        for (int i : input) {
            System.out.print(i + " ");
        }
    }
}
