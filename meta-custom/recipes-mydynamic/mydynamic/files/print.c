// main.c
#include <stdio.h>
#include "mydynamic.h"


void print (const char* message, int times)
{
    for (int i = 0; i < times; i++) {
        printf("%s\n", message);
    }
}
