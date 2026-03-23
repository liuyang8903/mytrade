package defpackage;

import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class g8 {
    public static final void a(e8 e8Var, int i) {
        v11.e(e8Var, "<this>");
        e8Var.p(new int[i]);
        e8Var.o(new Object[i]);
    }

    public static final int b(e8 e8Var, int i) {
        v11.e(e8Var, "<this>");
        try {
            return m60.a(e8Var.i(), e8Var.l(), i);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int c(e8 e8Var, Object obj, int i) {
        v11.e(e8Var, "<this>");
        int l = e8Var.l();
        if (l == 0) {
            return -1;
        }
        int b = b(e8Var, i);
        if (b < 0 || v11.a(obj, e8Var.h()[b])) {
            return b;
        }
        int i2 = b + 1;
        while (i2 < l && e8Var.i()[i2] == i) {
            if (v11.a(obj, e8Var.h()[i2])) {
                return i2;
            }
            i2++;
        }
        for (int i3 = b - 1; i3 >= 0 && e8Var.i()[i3] == i; i3--) {
            if (v11.a(obj, e8Var.h()[i3])) {
                return i3;
            }
        }
        return ~i2;
    }

    public static final int d(e8 e8Var) {
        v11.e(e8Var, "<this>");
        return c(e8Var, null, 0);
    }
}
