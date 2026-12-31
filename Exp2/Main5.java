//5. write a java program to perform simple string operations such as length, reverse, uppercase and lowercase.
//123
class Main5 {
    public static void main(String[] args) {
        String str="Hello Everone";
        System.out.println("Length: "+ str.length());
        System.out.println("Uppercase: "+ str.toUpperCase());
        System.out.println("Lowercase: "+ str.toLowerCase());
        String reverse = "";

        for (int i=str.length() - 1; i >= 0; i--){
            reverse=reverse+str.charAt(i);
        }
        System.out.println("Reverse: "+reverse);
    }
}