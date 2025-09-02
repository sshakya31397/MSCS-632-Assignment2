#include <iostream>
using namespace std;

int main() {
    int x = 10;
    {
        int x = 20; // new variable, shadows outer x
        cout << x << endl;
    }
    cout << x << endl;
    return 0;
}