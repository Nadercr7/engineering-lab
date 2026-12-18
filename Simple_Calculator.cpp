#include<iostream>
using namespace std;
int main()
{
    float numOne, numTwo, res;
    int choice;
    do
    {
        cout<<"1. Sum\n";
        cout<<"2. Subtraction\n";
        cout<<"3. Multiplication\n";
        cout<<"4. Division\n";
        cout<<"5. Exit\nEnter Your Choice(1-5): ";
        if (!(cin >> choice)) return 1;
        if(choice>=1 && choice<=4)
        {
            cout<<"\nEnter any two Numbers: ";
            if (!(cin >> numOne >> numTwo)) return 1;
        }
        switch(choice)
        {
            case 1:
                res = numOne+numTwo;
                cout<<"\nResult = "<<res<<endl;
                break;
            case 2:
                res = numOne-numTwo;
                cout<<"\nResult = "<<res<<endl;
                break;
            case 3:
                res = numOne*numTwo;
                cout<<"\nResult = "<<res<<endl;
                break;
            case 4:
                if (numTwo != 0){
                res = numOne/numTwo;
                cout<<"\nResult = "<<res<<endl;
                break;
                }
                cout << "Cannot divide by zero" << endl;
                break;
            case 5:
                return 0;
            default:
                cout<<"\nWrong Choice!"<<endl;
                break;
        }
    }while(choice!=5);
    cout<< endl;
    return 0;
}
