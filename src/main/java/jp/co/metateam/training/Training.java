package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
int weight = 10;
int N = 30;
System.out.println(N-weight);


        // 問2
int n = 50;
int m = 3;
int p = 10;
System.out.println(n-m*p);
        // 問3
String[] length={"book","pen","car","computer"};
int max = length[0].length();
int min = length[0].length();
for(int i = 1; i < length.length; i++) {
    int X = length[i].length();
    if (X > max){
        max = X;        
    }
    if (X < min) {
        min = X;
    }
}
int baratuki = max - min;
System.out.println(baratuki);

    }
}
