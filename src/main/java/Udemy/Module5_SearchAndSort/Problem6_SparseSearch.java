package Udemy.Module5_SearchAndSort;

public class Problem6_SparseSearch {

    public static int sparseSearch (String[] str, String target) {

        int low = 0;
        int high = str.length-1;

        while (low<=high) {
            int mid = (low+high)/2;

            if (!str[mid].equals("")) {
                if (str[mid].compareTo(target)==0) {
                    return mid+1;
                }
                else if (str[mid].compareTo(target)<0) {
                    low = mid+1;
                }
                else {
                    high = mid-1;
                }
            }
            else {
                int back = mid;
                int front = mid;
                while (str[back].equals("") && str[front].equals("")) {
                    if (back==low && front==high) {
                        return -1;
                    }
                    back = back==low?back:back-1;
                    front = front==high?front:front+1;
                }
                if (str[front].equals("") && str[back].equals("")) {
                    return -1;
                }
                else if (str[front].equals("")) {
                    mid = back;
                }
                else {
                    mid = front;
                }
                if (str[mid].compareTo(target)==0) {
                    return mid+1;
                }
                else if (str[mid].compareTo(target)<0) {
                    low = mid+1;
                }
                else {
                    high = mid-1;
                }
            }
        }

        return -1;
    }

    public static void main (String[] args) {

        // 4
        System.out.println(sparseSearch(
                new String[]{"ai", "", "", "bat", "", "", "car", "cat", "", "", "dog", ""},
                "bat"
        ));

        // -1
        System.out.println(sparseSearch(
                new String[]{"ai", "", "", "bat", "", "", "car", "cat", "", "", "dog", ""},
                "bar"
        ));
    }
}
