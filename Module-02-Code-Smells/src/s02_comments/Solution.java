package s02_comments;

public class Solution {

    public static void main(String[] args) {

        double originalPrice = 1000;
        double discountRate = 0.20;

        double discountedPrice =
                originalPrice - (originalPrice * discountRate);

        System.out.println(discountedPrice);

    }
}