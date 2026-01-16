package Bai1_lab2;

public class MathFunc {
    int calls;

    public int getCalls() {
        return calls;
    }

    public long factorial(int number) {
        calls++;
        if (number < 0) {
            throw new IllegalArgumentException();//ném ra ngoại lệ
        }
        long result = 1;
        if (number > 1) { //dung vòng lặp tính giai thừa bằng cách nhân liên tiếp các số từ 1 đến number.
            for (int i = 1; i <= number; i++) {
                result = result * i;
            }
        }
        return result;
    }

    public long plus(int num1, int num2) {
        calls++;
        return num1 + num2;
    }
}
