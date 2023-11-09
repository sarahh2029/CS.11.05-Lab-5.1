public class ArrayUtility {

    public static void print(int[] array) {
        if (array == null || array.length == 0) {
            System.out.println();
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i=0; i< array.length; i++) {
            if (i>0) {
                sb.append(", ");
            }
            sb.append(array[i]);
        }
        System.out.println(sb.toString());
    }

    public static int sum(int[] array) {
       int total = 0;
       for (int value : array) {
           total += value;
       }
       return total;
    }

    public static double average(int[] array) {
        if (array ==null || array.length ==0) {
            return 0.0;
        }
        double avg = (double) sum(array)/array.length;
        long scaled = (long) (avg*100+(avg>=0? 0.5: -0.5));
        return scaled/ 100.0;
    }

    public static int minimum(int[] array) {
        int min = array[0];
        for (int i=1; i< array.length; i++) {
            if (array[i]< min) {
                min = array[i];
            }
        }
        return min;
    }

    public static int maximum(int[] array) {
        int max = array[0];
        for (int i=1; i< array.length; i++) {
            if (array[i]>max) {
                max = array[i];
            }
        }
        return max;
    }

    public static int evenCount(int[] array) {
        int count = 0;
        for (int value : array) {
            if (value % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static int[] reverseOne(int[] array) {
        int[] copy = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            copy[i] = array[array.length - i - 1];
        }
        return copy;
    }

    public static void reverseTwo(int[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }

    public static boolean linearSearchInt(int[] array, int num) {
        for (int value: array) {
            if (value == num) {
                return true;
            }
        }
        return false;
    }

    public static boolean linearSearchString(String[] array, String str) {
        for (String value : array) {
            if (value == null? str == null: value.equals(str)) {
                return true;

            }
        }
        return false;
    }

    public static void multiplyByTwo(int[] array) {
        multiplyByN(array, 2);
    }

    public static void multiplyByN(int[] array, int n) {
        for (int i = 0; i < array.length; i++) {
            array[i] *= n;
        }
    }

    public static String toString(int[] array) {
        if (array == null || array.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i=0; i< array.length; i++) {
            if (i>0) {
                sb.append(",");
            }
            sb.append(array[i]);
        }
        return sb.toString();
    }

    public static boolean twoSum(int[] array, int num) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i+1; j < array.length; j++) {
                if (array[i] + array[j] == num) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void shiftRight(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }
        int last = array[array.length - 1];
        for (int i=array.length-1; i>0; i--) {
            array[i]= array[i-1];
        }
        array[0]  = last;
    }

    public static void shiftLeft(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }
        int first = array[0];
        for (int i=0; i<array.length-1; i++) {
            array[i]= array[i+1];
        }
        array[array.length-1] = first;
    }

    public static void shiftRightNTimes(int[] array, int n) {
        if (array == null || array.length <= 1) {
            return;
        }
        int steps = n % array.length;
        if(steps<0) {
            steps += array.length;
        }
        for (int i=0; i<steps; i++) {
            shiftRight(array);
        }
    }

    public static void shiftLeftNTimes(int[] array, int n) {
        if (array == null || array.length <= 1) {
            return;
        }
        int steps = n % array.length;
        if(steps<0) {
            steps += array.length;
        }
        for (int i=0; i<steps; i++) {
            shiftLeft(array);
        }
    }


}
