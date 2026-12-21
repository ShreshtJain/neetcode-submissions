
class MedianFinder {
    PriorityQueue<Integer> max;
    PriorityQueue<Integer> min;

    public MedianFinder() {
        max = new PriorityQueue<>(Comparator.reverseOrder());
        min = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (max.isEmpty()) {
            max.offer(num);
        }
        else if (num <= max.peek()) {
            max.offer(num);
        }
        else {
            min.offer(num);
        }

        if (max.size() > min.size() + 1) {
            min.offer(max.poll());
        }
        else if (min.size() > max.size()) {
            max.offer(min.poll());
        }
    }

    public double findMedian() {
        if (max.size() > min.size()) {
            return max.peek();
        }

        return ((long) max.peek() + min.peek()) / 2.0;
    }
}
