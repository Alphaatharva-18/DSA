class StockSpanner {

    ArrayList<Integer> arr;

    public StockSpanner() {
        arr = new ArrayList<>();
    }

    public int next(int price) {

        arr.add(price);
        int span = 0;

        for (int i = arr.size() - 1; i >= 0; i--) {

            if (arr.get(i) <= price) {
                span++;
            } else {
                break;
            }
        }

        return span;
    }
}