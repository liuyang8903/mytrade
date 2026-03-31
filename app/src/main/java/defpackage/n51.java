package defpackage;

import android.graphics.Insets;
import android.graphics.Rect;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class n51 {
    public static final n51 e = new n51(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        static Insets a(int i, int i2, int i3, int i4) {
            return Insets.of(i, i2, i3, i4);
        }
    }

    private n51(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static n51 a(n51 n51Var, n51 n51Var2) {
        return c(Math.max(n51Var.a, n51Var2.a), Math.max(n51Var.b, n51Var2.b), Math.max(n51Var.c, n51Var2.c), Math.max(n51Var.d, n51Var2.d));
    }

    public static n51 b(n51 n51Var, n51 n51Var2) {
        return c(Math.min(n51Var.a, n51Var2.a), Math.min(n51Var.b, n51Var2.b), Math.min(n51Var.c, n51Var2.c), Math.min(n51Var.d, n51Var2.d));
    }

    public static n51 c(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new n51(i, i2, i3, i4);
    }

    public static n51 d(Rect rect) {
        return c(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static n51 e(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return c(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n51.class != obj.getClass()) {
            return false;
        }
        n51 n51Var = (n51) obj;
        return this.d == n51Var.d && this.a == n51Var.a && this.c == n51Var.c && this.b == n51Var.b;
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
