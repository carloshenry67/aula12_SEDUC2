import static java.lang.IO.*;
void main() {
    int n = Integer.parseInt(readln("Digite o número da tabuada: "));
    int i = 1;
    while (i <= 10){
        IO.println(n + " x " + i + " = " + i*n);
        i = i +1;
    }
    
}