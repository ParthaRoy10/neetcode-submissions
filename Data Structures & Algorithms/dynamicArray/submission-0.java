class DynamicArray {
    private int len;
    private int[] arr;
    public DynamicArray(int capacity) {
        len = 0;
        arr = new int[capacity];
    }

    public int get(int i) {
        if(i<len){
            return arr[i];
        }
        return -1;
    }

    public void set(int i, int n) {
        if(i<len){
            arr[i]=n;
        }
    }

    public void pushback(int n) {
        if(! (len < arr.length)){
            resize();
        }
        arr[len]=n;
        len++;
    }

    public int popback() {
        int temp = arr[len-1];
        len--;
        return temp;
    }

    private void resize() {
        int[] na = new int[arr.length *2];

        for(int i=0;i<len;i++){
            na[i] = arr[i];
        }
        this.arr = na ;
    }

    public int getSize() {
        return len;
    }

    public int getCapacity() {
        return arr.length;
    }
}
