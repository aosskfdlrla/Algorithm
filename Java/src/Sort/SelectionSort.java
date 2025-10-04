package Sort;

/*
 * 선택정렬
 * 입력된 배열 중에서 제일 작은 것부터 빼내어서 정렬하는 것.
 * 마지막은 할 필요가 없기 때문에 -1 을 해준다.
 * 중요한 것은 스왑은 한번만 일어나야 한다는 것.
 */
public class SelectionSort {

    public void sort(int[] input) {
        for(int i = 0; i < input.length - 1; i++) {
            int minIndex = i;
            for(int j = i + 1; j < input.length; j++) {
                if(input[minIndex] > input[j])
                    minIndex = j;
            }

            if(minIndex != i)
                swap(input, i, minIndex);
        }
    }

    public void swap(int[] arr, int num1, int num2) {
        int temp = arr[num1];
        arr[num1] = arr[num2];
        arr[num2] = temp;
    }
}
