package defpackage;

import defpackage.kl3;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e83 {
    private static final e83 f = new e83(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d;
    private boolean e;

    private e83() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public static e83 c() {
        return f;
    }

    private static int f(int[] iArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    private static int g(Object[] objArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + objArr[i3].hashCode();
        }
        return i2;
    }

    static e83 j(e83 e83Var, e83 e83Var2) {
        int i = e83Var.a + e83Var2.a;
        int[] copyOf = Arrays.copyOf(e83Var.b, i);
        System.arraycopy(e83Var2.b, 0, copyOf, e83Var.a, e83Var2.a);
        Object[] copyOf2 = Arrays.copyOf(e83Var.c, i);
        System.arraycopy(e83Var2.c, 0, copyOf2, e83Var.a, e83Var2.a);
        return new e83(i, copyOf, copyOf2, true);
    }

    static e83 k() {
        return new e83();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i, Object obj, kl3 kl3Var) {
        int a = pg3.a(i);
        int b = pg3.b(i);
        if (b == 0) {
            kl3Var.q(a, ((Long) obj).longValue());
            return;
        }
        if (b == 1) {
            kl3Var.j(a, ((Long) obj).longValue());
            return;
        }
        if (b == 2) {
            kl3Var.e(a, (ni) obj);
            return;
        }
        if (b != 3) {
            if (b != 5) {
                throw new RuntimeException(p61.e());
            }
            kl3Var.f(a, ((Integer) obj).intValue());
        } else if (kl3Var.k() == kl3.a.ASCENDING) {
            kl3Var.u(a);
            ((e83) obj).r(kl3Var);
            kl3Var.H(a);
        } else {
            kl3Var.H(a);
            ((e83) obj).r(kl3Var);
            kl3Var.u(a);
        }
    }

    void a() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int R;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int a = pg3.a(i4);
            int b = pg3.b(i4);
            if (b == 0) {
                R = w10.R(a, ((Long) this.c[i3]).longValue());
            } else if (b == 1) {
                R = w10.n(a, ((Long) this.c[i3]).longValue());
            } else if (b == 2) {
                R = w10.f(a, (ni) this.c[i3]);
            } else if (b == 3) {
                R = (w10.O(a) * 2) + ((e83) this.c[i3]).d();
            } else {
                if (b != 5) {
                    throw new IllegalStateException(p61.e());
                }
                R = w10.l(a, ((Integer) this.c[i3]).intValue());
            }
            i2 += R;
        }
        this.d = i2;
        return i2;
    }

    public int e() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            i2 += w10.D(pg3.a(this.b[i3]), (ni) this.c[i3]);
        }
        this.d = i2;
        return i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e83)) {
            return false;
        }
        e83 e83Var = (e83) obj;
        int i = this.a;
        return i == e83Var.a && o(this.b, e83Var.b, i) && l(this.c, e83Var.c, this.a);
    }

    public void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public int hashCode() {
        int i = this.a;
        return ((((527 + i) * 31) + f(this.b, i)) * 31) + g(this.c, this.a);
    }

    e83 i(e83 e83Var) {
        if (e83Var.equals(c())) {
            return this;
        }
        a();
        int i = this.a + e83Var.a;
        b(i);
        System.arraycopy(e83Var.b, 0, this.b, this.a, e83Var.a);
        System.arraycopy(e83Var.c, 0, this.c, this.a, e83Var.a);
        this.a = i;
        return this;
    }

    final void m(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            fk1.d(sb, i, String.valueOf(pg3.a(this.b[i2])), this.c[i2]);
        }
    }

    void n(int i, Object obj) {
        a();
        b(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    void p(kl3 kl3Var) {
        if (kl3Var.k() == kl3.a.DESCENDING) {
            for (int i = this.a - 1; i >= 0; i--) {
                kl3Var.d(pg3.a(this.b[i]), this.c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            kl3Var.d(pg3.a(this.b[i2]), this.c[i2]);
        }
    }

    public void r(kl3 kl3Var) {
        if (this.a == 0) {
            return;
        }
        if (kl3Var.k() == kl3.a.ASCENDING) {
            for (int i = 0; i < this.a; i++) {
                q(this.b[i], this.c[i], kl3Var);
            }
            return;
        }
        for (int i2 = this.a - 1; i2 >= 0; i2--) {
            q(this.b[i2], this.c[i2], kl3Var);
        }
    }

    private e83(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }
}
