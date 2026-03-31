package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u33 {
    public static final double[] a = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d};

    public static double a(byte b) {
        if (b < 0 || b > 8) {
            return 0.0d;
        }
        return a[b];
    }

    public static int b(int i) {
        if (i < 1) {
            return -1;
        }
        int i2 = 1;
        while (i > 1) {
            i >>= 1;
            i2++;
        }
        return i2;
    }

    public static double[] c(double d) {
        double d2 = (long) d;
        return new double[]{d2, d - d2};
    }

    public static double d(double d, int i) {
        double[] dArr = a;
        if (i >= dArr.length) {
            i = dArr.length - 1;
        } else if (i < 0) {
            i = 0;
        }
        double d2 = dArr[i];
        double[] c = c(d);
        double d3 = c[1] * d2;
        c[1] = d3;
        if (d > 0.0d) {
            c[1] = d3 + 0.5000001d;
        } else {
            c[1] = d3 - 0.5000001d;
        }
        double d4 = c(c[1])[0];
        c[1] = d4;
        return c[0] + (d4 / d2);
    }
}
