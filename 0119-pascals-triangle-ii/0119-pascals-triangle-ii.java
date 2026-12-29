import java.util.*;
class Solution {
public List<Integer> getRow(int rowIndex) {
List<Integer> list = new ArrayList<>();
// First row
list.add(1);
// Create rows one by one
for (int i = 1; i <= rowIndex; i++) {
List<Integer> newList = new ArrayList<>();
// First number is always 1
newList.add(1);
// Calculate middle numbers
for (int j = 1; j < i; j++) {
int num = list.get(j - 1) + list.get(j);
newList.add(num);
}
// Last number is always 1
newList.add(1);
// Update previous row
list = newList;
}
return list;
 }
}
