public class ZeroMover {
    public void moveZerosToEnd(int[] array) {
        int count = 0;
        for (int num : array) {
            if (num != 0) array[count++] = num;
        }
        while (count < array.length) {
            array[count++] = 0;
        }
    }
}
