package defpackage;

import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class d8 {
    public static final void a(b8 b8Var, int i) {
        k61.e(b8Var, "<this>");
        b8Var.o(new int[i]);
        b8Var.n(new Object[i]);
    }

    public static final int b(b8 b8Var, int i) {
        k61.e(b8Var, "<this>");
        try {
            return t70.a(b8Var.h(), b8Var.k(), i);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int c(b8 b8Var, Object obj, int i) {
        k61.e(b8Var, "<this>");
        int k = b8Var.k();
        if (k == 0) {
            return -1;
        }
        int b = b(b8Var, i);
        if (b < 0 || k61.a(obj, b8Var.f()[b])) {
            return b;
        }
        int i2 = b + 1;
        while (i2 < k && b8Var.h()[i2] == i) {
            if (k61.a(obj, b8Var.f()[i2])) {
                return i2;
            }
            i2++;
        }
        for (int i3 = b - 1; i3 >= 0 && b8Var.h()[i3] == i; i3--) {
            if (k61.a(obj, b8Var.f()[i3])) {
                return i3;
            }
        }
        return ~i2;
    }

    public static final int d(b8 b8Var) {
        k61.e(b8Var, "<this>");
        return c(b8Var, null, 0);
    }
}
