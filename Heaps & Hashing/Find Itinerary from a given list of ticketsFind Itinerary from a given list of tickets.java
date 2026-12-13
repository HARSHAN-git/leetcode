//https://www.geeksforgeeks.org/dsa/find-itinerary-from-a-given-list-of-tickets/
//we are using this approah specified in gfg cause its easy and straight forward
//[Expected Approach - 2] - Using HashMap - O(n) Time and O(n) Space
import java.util.*;

class rough {

    static List<List<String>> findItinerary(List<List<String>> arr) {
        //straight direction
        Map<String, String> dataSet = new HashMap<>();
        for (List<String> i : arr) {
            dataSet.put(i.get(0), i.get(1));
        }

        //reverse direction
        Map<String, String> reverseMap = new HashMap<>();
        for (List<String> i : arr) {
            reverseMap.put(i.get(1), i.get(0));
        }

        //there is a odd one out ,which in our case bombay
        // Find the starting point of itinerary
        String start = "";

        for (int i = 0; i < arr.size(); i++) {
            if (!reverseMap.containsKey(arr.get(i).get(0))) {
                start = arr.get(i).get(0); //we found bombay
                break;
            }
        }

        List<List<String>> ans = new ArrayList<>();

        // Once we have starting point, we simple need to go next,
        // next of next using given hash map
        String current = start;
        while (dataSet.containsKey(current)) {
            List<String> temp = new ArrayList<>();
            temp.add(current);
            temp.add(dataSet.get(current));
            ans.add(temp);
            current = dataSet.get(current);
        }

        return ans;
    }

    public static void main(String[] args) {
        List<List<String>> arr = Arrays.asList(
                Arrays.asList("Chennai", "Bangalore"),
                Arrays.asList("Bombay", "Delhi"),
                Arrays.asList("Goa", "Chennai"),
                Arrays.asList("Delhi", "Goa")
        );

        List<List<String>> res = findItinerary(arr);
        for (List<String> i : res) {
            System.out.println(i.get(0) + " -> " + i.get(1));
        }
    }
}