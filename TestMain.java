import java.util.List;
class TestMain {
public static void main(String[] args) {
BaseballPlayerList myList = new BaseballPlayerList();
myList.add("Garrett Anderson", "Angels", .333);
myList.add("Wally Joyner", "Angels", .289);
myList.add("David Fletcher", "Angels", .301);
myList.add("Justin Upton", "Angels", .278);
myList.add("Justin Turner", "Dodgers", .303);
myList.add("Corey Seager", "Dodgers", .271);
myList.add("Code Bellinger", "Dodgers", .265);
myList.add("Chris Taylor", "Dodgers", .300);
myList.add("Mookie Betts", "Dodgers", .321);
System.out.println(myList.getHighestAvg("Angels"));
System.out.println(myList.getHighestAvg("Dodgers"));
BaseballPlayer b1 = new BaseballPlayer("Mike Trout", "Angels", .311);
BaseballPlayer b2 = new BaseballPlayer("Wally Joyner", "Angels", .289);
BaseballPlayer b3 = new BaseballPlayer("Mike Trout", "Angels", .311);
BaseballPlayer b4 = new BaseballPlayer("Wally Joyner", "Angels", .250);
System.out.println(b1.compareTo(b2));
System.out.println(b1.compareTo(b3));

Notice that when implementing the interface you have the option (any most times should take advantage of it) of defining the type of
object a BaseballPlayer can be compared to. In most cases, you will want to compare objects of one type to each other, so you
template the Comparable interface to work with BaseballPlayer's in this case.
System.out.println(b2.compareTo(b4));
System.out.println(b2.compareTo(b3));
}
}