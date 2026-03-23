package defpackage;

import android.graphics.Insets;
import android.graphics.Rect;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class c11 {
    public static final c11 e = new c11(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        static Insets a(int i, int i2, int i3, int i4) {
            return Insets.of(i, i2, i3, i4);
        }
    }

    private c11(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static c11 a(c11 c11Var, c11 c11Var2) {
        return b(Math.max(c11Var.a, c11Var2.a), Math.max(c11Var.b, c11Var2.b), Math.max(c11Var.c, c11Var2.c), Math.max(c11Var.d, c11Var2.d));
    }

    public static c11 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new c11(i, i2, i3, i4);
    }

    public static c11 c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static c11 d(c11 c11Var, c11 c11Var2) {
        return b(c11Var.a - c11Var2.a, c11Var.b - c11Var2.b, c11Var.c - c11Var2.c, c11Var.d - c11Var2.d);
    }

    public static c11 e(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c11.class != obj.getClass()) {
            return false;
        }
        c11 c11Var = (c11) obj;
        return this.d == c11Var.d && this.a == c11Var.a && this.c == c11Var.c && this.b == c11Var.b;
    }

    public Insets f() {
        return a.a(this.a, this.b, this.c, this.d);
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
