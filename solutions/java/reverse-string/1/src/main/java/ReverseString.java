class ReverseString {

    String reverse(String inputString) {
        int i = 1;
        int j = 0;
        String reversal = "";
   
        while ( i <= inputString.length()){
        int offset = inputString.length()-i;
        int offset2= inputString.length()-j;
    String x = inputString.substring(offset,offset2);
       reversal = reversal.concat(x);
       i++;
       j++;
    }
       return reversal ;
    }
}
