public class SegmentTree {

    static class SegTree {
        double[] tree;
        double[] lazy;
        int n;

        SegTree(int n) {
            this.n = n;
            tree = new double[4 * n];
            lazy = new double[4 * n];
            build(1, 0, n - 1);
        }

        void build(int node, int start, int end) {
            if (start == end) {
                tree[node] = 1.0;
                return;
            }

            int mid = (start + end) / 2;

            build(2 * node, start, mid);
            build(2 * node + 1, mid + 1, end);

            tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
        }

        void pushDown(int node) {
            if (lazy[node] != 0) {
                tree[2 * node] += lazy[node];
                lazy[2 * node] += lazy[node];

                tree[2 * node + 1] += lazy[node];
                lazy[2 * node + 1] += lazy[node];

                lazy[node] = 0;
            }
        }

        void update(int node, int start, int end,
                    int l, int r, double val) {

            if (r < start || end < l)
                return;

            if (l <= start && end <= r) {
                tree[node] += val;
                lazy[node] += val;
                return;
            }

            pushDown(node);

            int mid = (start + end) / 2;

            update(2 * node, start, mid, l, r, val);
            update(2 * node + 1, mid + 1, end, l, r, val);

            tree[node] = Math.max(tree[2 * node],
                                  tree[2 * node + 1]);
        }

        double query(int node, int start, int end,
                     int l, int r) {

            if (r < start || end < l)
                return Double.NEGATIVE_INFINITY;

            if (l <= start && end <= r)
                return tree[node];

            pushDown(node);

            int mid = (start + end) / 2;

            double left = query(2 * node, start, mid, l, r);
            double right = query(2 * node + 1, mid + 1, end, l, r);

            return Math.max(left, right);
        }
    }

    public static void main(String[] args) {

        SegTree st = new SegTree(16);

        // Operation 1
        st.update(1, 0, 15, 3, 9, 0.5);

        // Operation 2
        st.update(1, 0, 15, 7, 14, 0.3);

        // Query 1
        System.out.println("Max [0,15] = " +
                st.query(1, 0, 15, 0, 15));

        // Operation 4
        st.update(1, 0, 15, 2, 6, 0.7);

        // Query 2
        System.out.println("Max [4,10] = " +
                st.query(1, 0, 15, 4, 10));
    }
}