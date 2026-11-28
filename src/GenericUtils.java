import java.util.List;

public class GenericUtils {

    public static void printItems(List<?> items){
        for (Object item : items){
            System.out.println(item);
        }
    }

    public static double calculateSum(
            List<? extends Number> numbers){

        double sum = 0;

        for (Number number : numbers){
            sum += number.doubleValue();
        }
        return sum;
    }

    public static <T> void copyElements(
            List<? extends T> source,
            List<? super T> destination){

        for (T item : source){

            destination.add(item);
        }

    }


}
