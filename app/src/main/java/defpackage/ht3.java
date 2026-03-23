package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ht3 {
    private static final ht3 f = new ht3(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d = -1;
    private boolean e;

    private ht3(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static ht3 c() {
        return f;
    }

    static ht3 d(ht3 ht3Var, ht3 ht3Var2) {
        int i = ht3Var.a + ht3Var2.a;
        int[] copyOf = Arrays.copyOf(ht3Var.b, i);
        System.arraycopy(ht3Var2.b, 0, copyOf, ht3Var.a, ht3Var2.a);
        Object[] copyOf2 = Arrays.copyOf(ht3Var.c, i);
        System.arraycopy(ht3Var2.c, 0, copyOf2, ht3Var.a, ht3Var2.a);
        return new ht3(i, copyOf, copyOf2, true);
    }

    static ht3 e() {
        return new ht3(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int a;
        int b;
        int i;
        int i2 = this.d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.a; i4++) {
            int i5 = this.b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.c[i4]).getClass();
                    i = jq3.a(i6 << 3) + 8;
                } else if (i7 == 2) {
                    bq3 bq3Var = (bq3) this.c[i4];
                    int a2 = jq3.a(i6 << 3);
                    int h = bq3Var.h();
                    i3 += a2 + jq3.a(h) + h;
                } else if (i7 == 3) {
                    int C = jq3.C(i6);
                    a = C + C;
                    b = ((ht3) this.c[i4]).a();
                } else {
                    if (i7 != 5) {
                        throw new IllegalStateException(kr3.a());
                    }
                    ((Integer) this.c[i4]).getClass();
                    i = jq3.a(i6 << 3) + 4;
                }
                i3 += i;
            } else {
                long longValue = ((Long) this.c[i4]).longValue();
                a = jq3.a(i6 << 3);
                b = jq3.b(longValue);
            }
            i = a + b;
            i3 += i;
        }
        this.d = i3;
        return i3;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            bq3 bq3Var = (bq3) this.c[i3];
            int a = jq3.a(8);
            int h = bq3Var.h();
            i2 += a + a + jq3.a(16) + jq3.a(i4 >>> 3) + jq3.a(24) + jq3.a(h) + h;
        }
        this.d = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ht3)) {
            return false;
        }
        ht3 ht3Var = (ht3) obj;
        int i = this.a;
        if (i == ht3Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = ht3Var.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = ht3Var.c;
                    int i3 = this.a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final void f() {
        this.e = false;
    }

    final void g(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            os3.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    final void h(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.b = Arrays.copyOf(iArr, i3);
            this.c = Arrays.copyOf(this.c, i3);
        }
        int[] iArr2 = this.b;
        int i4 = this.a;
        iArr2[i4] = i;
        this.c[i4] = obj;
        this.a = i4 + 1;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final void i(zt3 zt3Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    zt3Var.i(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zt3Var.G(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zt3Var.F(i3, (bq3) obj);
                } else if (i4 == 3) {
                    zt3Var.D(i3);
                    ((ht3) obj).i(zt3Var);
                    zt3Var.J(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(kr3.a());
                    }
                    zt3Var.e(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
