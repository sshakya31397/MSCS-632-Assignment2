// C++: manual free (delete/delete[]) and safer RAII with unique_ptr

#include <iostream>
#include <memory>

int main() {
    // Manual allocation for array
    int* arr = new int[5];                 // heap allocate
    for (int i = 0; i < 5; ++i) arr[i] = i + 1;

    int sum = 0;
    for (int i = 0; i < 5; ++i) sum += arr[i];
    std::cout << "sum = " << sum << "\n";

    // Manual free — MUST match new[] with delete[] to avoid leaks/UB
    delete[] arr;
    arr = nullptr; // avoids dangling pointer

    // Safer: RAII using unique_ptr (frees automatically on scope exit)
    std::unique_ptr<int[]> safeArr(new int[3]);
    for (int i = 0; i < 3; ++i) safeArr[i] = (i + 1) * 10;

    int sum2 = 0;
    for (int i = 0; i < 3; ++i) sum2 += safeArr[i];
    std::cout << "sum2 = " << sum2 << "\n";

    // If you comment out delete[] above or forget to free here, that's a leak.
    return 0;
}