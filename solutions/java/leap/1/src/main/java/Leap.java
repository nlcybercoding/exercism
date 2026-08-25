class Leap {

    boolean isLeapYear(int year) {
       boolean yeardeclared = false;
        if((year % 4 == 0) || (year%400 == 0)){
           yeardeclared = true;
        }
        if ((year% 100 == 0 && year >=100) && (year%400 != 0)){
             yeardeclared = false;
        }
        return yeardeclared;
    }
}
