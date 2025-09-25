package com.example;

import java.util.Stack;

public class MyStringBuilder {
    private StringBuilder sb;
    private Stack<String> history;

    public MyStringBuilder() {
        sb = new StringBuilder();
        history = new Stack<>();
        saveState();
    }

    private void saveState() {
        history.push(sb.toString());
    }

    public MyStringBuilder undo() {
        if (history.size() > 1) {
            history.pop();
            sb = new StringBuilder(history.peek());
        }
        return this;
    }

    public MyStringBuilder append(String str) {
        saveState();
        sb.append(str);
        return this;
    }

    public MyStringBuilder append(char c) {
        saveState();
        sb.append(c);
        return this;
    }

    public MyStringBuilder delete(int start, int end) {
        saveState();
        sb.delete(start, end);
        return this;
    }

    public MyStringBuilder insert(int offset, String str) {
        saveState();
        sb.insert(offset, str);
        return this;
    }

    public MyStringBuilder reverse() {
        saveState();
        sb.reverse();
        return this;
    }

    public int length() {
        return sb.length();
    }

    @Override
    public String toString() {
        return sb.toString();
    }
}