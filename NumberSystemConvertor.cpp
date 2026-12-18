#include <charconv>
#include <iostream>
#include <sstream>
#include <iomanip>
#include <algorithm>

using namespace std;

string convertFromDecimal(int num, int base) {
    stringstream ss;
    do {
        int rem = num % base;
        if (rem < 10) {
            ss << rem;
        } else {
            ss << char('A' + rem - 10);
        }
        num /= base;
    } while (num != 0);
    string result = ss.str();
    reverse(result.begin(), result.end());
    return result;
}

int main() {
    string num;
    int fromBase, toBase;

    cout << "Enter the number: ";
    cin >> num;

    cout << "Enter the base of the number: ";
    if (!(cin >> fromBase)) return 1;

    cout << "Enter the base to convert: ";
    if (!(cin >> toBase)) return 1;

    if (fromBase < 2 || fromBase > 16 || toBase < 2 || toBase > 16) {
        cout << "Invalid base. Please enter a base between 2 and 16." << endl;
        return 1;
    }

    int decimal = 0;
    const auto end = num.data() + num.size();
    auto [next, error] = from_chars(num.data(), end, decimal, fromBase);
    if (error != errc{} || next != end || num.front() == '-') {
        cerr << "Expected a nonnegative integer within the signed int range for this base." << endl;
        return 1;
    }
    string result = convertFromDecimal(decimal, toBase);

    cout << "Converted number: " << result << endl;

    return 0;
}
