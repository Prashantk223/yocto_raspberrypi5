// arith.c
#include "mydynamic.h"

int add(int a, int b) {
    return a + b;
}

int subtract(int a, int b) {
    return a - b;
}

int multiply(int a, int b) {
    return a * b;
}

float divide(int a, int b) {
    if (b == 0)
        return 0;  // return 0 or handle error
    return (float)a / b;
}

int modulus(int a, int b) {
    if (b == 0)
        return 0;
    return a % b;
}
