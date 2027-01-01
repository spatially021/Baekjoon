using System;

namespace baekjoon{
    class Program{
        static void Main(string[] args){
            while(true){
                string input=Console.ReadLine();
                if(input ==null) break;
                string[] s= input.Split();
                Console.WriteLine(int.Parse(s[0])+int.Parse(s[1]));
            }
        }
    }
}