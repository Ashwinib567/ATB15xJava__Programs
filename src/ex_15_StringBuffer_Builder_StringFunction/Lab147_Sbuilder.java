package ex_15_StringBuffer_Builder_StringFunction;

public class Lab147_Sbuilder {

    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("hello");
        sb.append(" world");
        sb.reverse();
        System.out.println(sb);
    }
}
