import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
////
////
////        int[] a = {5, -3, 8, 2, -7, 10, -1};
////
////        // 1) Кількість і сума парних елементів
////        int countEven = 0;
////        int sumEven = 0;
////
////        for (int x : a) {
////            if (x % 2 == 0) {
////                countEven++;
////                sumEven += x;
////            }
////        }
////
////        System.out.println("1) Кількість парних: " + countEven);
////        System.out.println("   Сума парних: " + sumEven);
////        System.out.println();
////
////        // 2) Максимальний з від’ємних і мінімальний з додатніх
////        int maxNegative = Integer.MIN_VALUE;
////        int minPositive = Integer.MAX_VALUE;
////
////        for (int x : a) {
////            if (x < 0 && x > maxNegative) {
////                maxNegative = x;
////            }
////            if (x > 0 && x < minPositive) {
////                minPositive = x;
////            }
////        }
////
////        System.out.println("2) Максимальний від’ємний: " + maxNegative);
////        System.out.println("   Мінімальний додатній: " + minPositive);
////        System.out.println();
//
////        // 3) Новий масив: +1 до додатніх, -1 до від’ємних
////        int[] b = new int[a.length];
////
////        for (int i = 0; i < a.length; i++) {
////            if (a[i] > 0) {
////                b[i] = a[i] + 1;
////            } else if (a[i] < 0) {
////                b[i] = a[i] - 1;
////            } else {
////                b[i] = 0;
////            }
////        }
////
////        System.out.print("3) Новий масив: ");
////        for (int x : b) {
////            System.out.print(x + " ");
////        }
////        System.out.println("\n");
////
////        // 4) Поміняти місцями максимум і мінімум (новий масив)
////        int max = a[0], min = a[0];
////        int maxIndex = 0, minIndex = 0;
////
////        for (int i = 1; i < a.length; i++) {
////            if (a[i] > max) {
////                max = a[i];
////                maxIndex = i;
////            }
////            if (a[i] < min) {
////                min = a[i];
////                minIndex = i;
////            }
////        }
////
////        int[] c = a.clone();
////        c[maxIndex] = min;
////        c[minIndex] = max;
////
////        System.out.print("4) Масив з поміняними min і max: ");
////        for (int x : c) {
////            System.out.print(x + " ");
////        }
////        System.out.println("\n");
////
////        // 5) Усунути максимум і мінімум (новий масив)
////        int[] d = new int[a.length - 2];
////        int k = 0;
////
////        for (int i = 0; i < a.length; i++) {
////            if (i != maxIndex && i != minIndex) {
////                d[k++] = a[i];
////            }
////        }
////
////        System.out.print("5) Масив без min і max: ");
////        for (int x : d) {
////            System.out.print(x + " ");
////        }
////        System.out.println("\n");
////
////        // 6) Середнє арифметичне і кількість елементів > середнього
////        double sum = 0;
////
////        for (int x : a) {
////            sum += x;
////        }
////
////        double average = sum / a.length;
////        int countAbove = 0;
////
////        for (int x : a) {
////            if (x > average) {
////                countAbove++;
////            }
////        }
////
////        System.out.println("6) Середнє арифметичне: " + average);
////        System.out.println("   Кількість більших за середнє: " + countAbove);
//
////
////        String[] names = {"Serg", "Panini"};
////        int[] dates = {21, 45, 22, 20, 50,};
////        double[] marks = {10.6, 12.4, 16.4, 14.5, 23.6};
////        for (int index = 0; index < dates.length; index++) {
////            System.out.println(dates[index] + " ");
////        }
////        System.out.println();
////        for (int index = dates.length - 1; index > 1; index--) {
////            System.out.println(dates[index] + " ");
////        }
//
////
////        int[] numbers = {21,34,23,25,50,4};
////        int sum = 0;
////        for( int index = 0; index < numbers.length; index++){
////            sum = sum + numbers[index];
////        }
////        System.out.println(sum);
////        double average = (double) sum / numbers.length;
////        System.out.println(average);
//
//
////        int[] array = {21,34,23,25,50,4};
////        int max = array[0];
////        for(int index = 0;index < array.length; index++){
////            if( max < array[index] & array[index] % 2 ==0){
////                max = array[index];
////
////            }
////
////        }
////        System.out.println();
////
////
////        int[] array2 = {21,34,23,25,4};
////        int max2 = Integer.MIN_VALUE;
////        for(int index = 0;index < array2.length; index++){
////            if( max2 < array2[index] & array2[index] % 2 ==0){
////                max2 = array2[index];
////
////            }
////
////        }
////        System.out.println(max + " " + max2);
////
////
//
////        int[] array1 = {8,9,0};
////        int[] array2 = {6,7,1};
////        int[] result = new int [array1.length];
////        for(int i = 0; i < array1.length; i++){
////            result[i] = array1[i] = array2[i];
////            System.out.println(Arrays.toString(result));
////        }
//
//
//
////        int[] array1 = {8,9,0};
////        int[] array2 = {6,7,1,19,18,12,14};
////        int[] result = new int [array1.length + array2.length];
////        for(int i = 0; i < array1.length; i++){
////            result[i] = array1[i];
////        }
////        for(int i = 0; i < array2.length; i++){
////            result[i] = array2[i];
////        }
////        System.out.println(Arrays.toString(result));
//
//
//
////        int[] numbers = {9, -6, -2, 4, 5, -7, 1};
////// 9 4 5 1
////// -6 -2 -7
////
////        int countNegativeNumbers = 0;
////        for (int i = 0; i < numbers.length; i++) {
////            if (numbers[i] < 0) {
////                countNegativeNumbers++;
////            }
////        }
////
////        System.out.println(countNegativeNumbers);
////
////        int[] negativeNumbers = new int[countNegativeNumbers];
////        int[] positiveNumbers = new int[numbers.length - countNegativeNumbers];
////
////        int positiveNumberIndex = 0, negativeNumberIndex = 0;
////        for (int i = 0; i < numbers.length; i++) {
////            if (numbers[i] < 0) {
////                negativeNumbers[negativeNumberIndex] = numbers[i]; // -6 -2 -7
////                negativeNumberIndex++;                              // 1 2
////            } else {
////                positiveNumbers[positiveNumberIndex] = numbers[i]; // 9 4 5 1
////                positiveNumberIndex++;                              // 1 2 3 4
////            }
////        }
////
////        System.out.println(Arrays.toString(negativeNumbers));
////        System.out.println(Arrays.toString(positiveNumbers));
//
//
//
//
//
////                                          HomeWork
//
//        int[] array = {5, -3, 8, 2, -7, 10, -1};
//
//        int countEven = 0;
//        int sumEven = 0;
//
//        for (int index = 0; index < array.length; index++) {
//            if (array[index] % 2 == 0) {
//                countEven = countEven + 1;
//                sumEven = sumEven + array[index];
//            }
//        }
//
//        System.out.println("Number of even elements: " + countEven);
//        System.out.println("Sum of even elements: " + sumEven);
//
//        int minPositive = Integer.MAX_VALUE;
//        int maxNegative = Integer.MIN_VALUE;
//
//        for (int index = 0; index < array.length; index++) {
//
//            if (array[index] < 0 && array[index] > maxNegative) {
//                maxNegative = array[index];
//            }
//
//            if (array[index] > 0 && array[index] < minPositive) {
//                minPositive = array[index];
//            }
//        }
//
//        System.out.println("Maximum negative element: " + maxNegative);
//        System.out.println("Minimum positive element: " + minPositive);
//
//        int[] array2 = new int[array.length];
//
//        for (int index = 0; index < array.length; index++) {
//            if (array[index] > 0) {
//                array2[index] = array[index] + 1;
//            } else if (array[index] < 0) {
//                array2[index] = array[index] - 1;
//            } else {
//                array2[index] = 0;
//            }
//        }
//
//        System.out.print("New array: ");
//        for (int index = 0; index < array2.length; index++) {
//            System.out.print(array2[index] + " ");
//        }
//        System.out.println();
//
//        int max = array[0];
//        int min = array[0];
//        int maxIndex = 0;
//        int minIndex = 0;
//
//        for (int index = 0; index < array.length; index++) {
//            if (array[index] > max) {
//                max = array[index];
//                maxIndex = index;
//            }
//            if (array[index] < min) {
//                min = array[index];
//                minIndex = index;
//            }
//        }
//
//        int[] array3 = new int[array.length];
//
//        for (int index = 0; index < array.length; index++) {
//            array3[index] = array[index];
//        }
//
//        array3[maxIndex] = min;
//        array3[minIndex] = max;
//
//        System.out.print("Array with swapped min and max: ");
//        for (int index = 0; index < array3.length; index++) {
//            System.out.print(array3[index] + " ");
//        }
//        System.out.println();
//
//        int[] array4 = new int[array.length - 2];
//        int newIndex = 0;
//
//        for (int index = 0; index < array.length; index++) {
//            if (index != maxIndex && index != minIndex) {
//                array4[newIndex] = array[index];
//                newIndex = newIndex + 1;
//            }
//        }
//
//        System.out.print("Array without min and max: ");
//        for (int index = 0; index < array4.length; index++) {
//            System.out.print(array4[index] + " ");
//        }
//        System.out.println();
//
//        double sum = 0;
//
//        for (int index = 0; index < array.length; index++) {
//            sum = sum + array[index];
//        }
//
//        double average = sum / array.length;
//
//        int countAboveAverage = 0;
//
//        for (int index = 0; index < array.length; index++) {
//            if (array[index] > average) {
//                countAboveAverage = countAboveAverage + 1;
//            }
//        }
//
//        System.out.println("Average value: " + average);
//        System.out.println("Number of elements greater than average: " + countAboveAverage);

    }

}
