
import java.util.*; 

public class StreamExample
{
    public static void main(String[] args)
    {  
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)); 
        list.stream().map(e -> e * 2).forEach(e -> System.out.println(e));
    }
}


