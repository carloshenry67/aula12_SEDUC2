import static java.lang.IO.*;
void main() {
    int num = Integer.parseInt(readln("Digite o número da tabuada: "));
    int n = 1;
    do {
        IO.println(n + " x " + num + " = " + n*num);
        n += 1;
    }while (n <= 10);
}