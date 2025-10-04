package Sort;

/**
 * 버블 정렬
 * 인접한 두 개의 원소를 비교하여 정렬하는 방식.
 */
public class BubbleSort {

    public void sort(int[] input) {
        for(int i = 0; i < input.length - 1; i++) {
            for(int j = i + 1; j < input.length - 1; j++) {
                if(input[i] > input[j])
                    swap(input, i , j);
            }
        }
    }

    public void swap(int[] input, int num1, int num2) {
        int temp = input[num1];
        input[num1] = input[num2];
        input[num2] = temp;

    }
}
