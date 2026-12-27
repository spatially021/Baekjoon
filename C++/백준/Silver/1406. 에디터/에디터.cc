#include <bits/stdc++.h>

using namespace std;

struct Node {
    char datum;
    Node *prev;
    Node *next;
};

struct List {
    Node *head;
    Node *tail;
    int size;
};

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    string str;
    cin >> str;

    List l;
    l.head = nullptr;
    l.tail = nullptr;
    l.size = 0;

    vector<Node> nodes;
    nodes.reserve(600000);

    for(int i = 0; i < str.length(); ++i) {
        nodes.push_back({str[i], l.tail, nullptr});
        Node *ptr = &nodes.back();

        if(l.size == 0) {
            l.head = ptr;
        } else {
            l.tail->next = ptr;
        }

        l.tail = ptr;
        ++l.size;
    }

    Node *cursor = l.tail;

    int n;
    cin >> n;

    while(n--) {
        char order;
        cin >> order;

        if(order == 'L') {
            if(cursor != nullptr) {
                cursor = cursor->prev;
            }

        } else if(order == 'D') {
            if(cursor == nullptr) {
                cursor = l.head;
            } else if(cursor->next != nullptr) {
                cursor = cursor->next;
            }

        } else if(order == 'B') {
            if(cursor == nullptr) {
                continue;
            }

            Node *target = cursor;
            Node *before = target->prev;
            Node *after = target->next;

            if(before != nullptr) {
                before->next = after;
            } else {
                l.head = after;
            }

            if(after != nullptr) {
                after->prev = before;
            } else {
                l.tail = before;
            }

            cursor = before;
            --l.size;

        } else if(order == 'P') {
            char c;
            cin >> c;

            Node *after;

            if(cursor == nullptr) {
                after = l.head;
            } else {
                after = cursor->next;
            }

            nodes.push_back({c, cursor, after});
            Node *ptr = &nodes.back();

            if(cursor != nullptr) {
                cursor->next = ptr;
            } else {
                l.head = ptr;
            }

            if(after != nullptr) {
                after->prev = ptr;
            } else {
                l.tail = ptr;
            }

            cursor = ptr;
            ++l.size;
        }
    }

    Node *before = l.head;

    while(before != nullptr) {
        cout << before->datum;
        before = before->next;
    }

    return 0;
}