package ru.vsu.cs.oop26.g13.yurshin_r_a.my_set_lib;

public class MySet {
    private int[] values;
    private int size;

    public MySet() {
        values = new int[10];
        size = 0;
    }
    private void resize(int n) {
        int[] r = new int[n];
        for (int i = 0; i < Math.min(values.length, n); i++) {
            r[i] = values[i];
        }
        values = r;
    }
    public void add(int v) {
        if (coutains(v)) {
            return;
        }
        if (size + 1 >= values.length) {
            resize(values.length + 10);
        }
        values[size] = v;
        size++;
    }
    public void remove(int v) {
        int p = indexOf(v);
        if (p < 0) {
            return;
        }
        for (int i = p; i < size - 1; i++) {
            values[i] = values[i + 1];
        }
        size--;
        }


        public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size == 0;

    }
    public void clear(){
        size = 0;

    }
    public boolean coutains(int v){
        return indexOf(v) >= 0;


    }
    private int indexOf(int v) {
        for (int i = 0; i < size; i++) {
            if (values[i] == v) {
                return i;
            }
        }
        return -1;
    }
}

