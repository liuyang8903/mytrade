package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class k94 {
    private static final k94 f = new k94(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d = -1;
    private boolean e;

    private k94(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static k94 c() {
        return f;
    }

    static k94 d(k94 k94Var, k94 k94Var2) {
        int i = k94Var.a + k94Var2.a;
        int[] copyOf = Arrays.copyOf(k94Var.b, i);
        System.arraycopy(k94Var2.b, 0, copyOf, k94Var.a, k94Var2.a);
        Object[] copyOf2 = Arrays.copyOf(k94Var.c, i);
        System.arraycopy(k94Var2.c, 0, copyOf2, k94Var.a, k94Var2.a);
        return new k94(i, copyOf, copyOf2, true);
    }

    static k94 e() {
        return new k94(0, new int[8], new Object[8], true);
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
                    i = m64.a(i6 << 3) + 8;
                } else if (i7 == 2) {
                    e64 e64Var = (e64) this.c[i4];
                    int a2 = m64.a(i6 << 3);
                    int f2 = e64Var.f();
                    i3 += a2 + m64.a(f2) + f2;
                } else if (i7 == 3) {
                    int C = m64.C(i6);
                    a = C + C;
                    b = ((k94) this.c[i4]).a();
                } else {
                    if (i7 != 5) {
                        throw new IllegalStateException(n74.a());
                    }
                    ((Integer) this.c[i4]).getClass();
                    i = m64.a(i6 << 3) + 4;
                }
                i3 += i;
            } else {
                long longValue = ((Long) this.c[i4]).longValue();
                a = m64.a(i6 << 3);
                b = m64.b(longValue);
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
            e64 e64Var = (e64) this.c[i3];
            int a = m64.a(8);
            int f2 = e64Var.f();
            i2 += a + a + m64.a(16) + m64.a(i4 >>> 3) + m64.a(24) + m64.a(f2) + f2;
        }
        this.d = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k94)) {
            return false;
        }
        k94 k94Var = (k94) obj;
        int i = this.a;
        if (i == k94Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = k94Var.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = k94Var.c;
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
            r84.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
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

    public final void i(ca4 ca4Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    ca4Var.i(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    ca4Var.G(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    ca4Var.F(i3, (e64) obj);
                } else if (i4 == 3) {
                    ca4Var.D(i3);
                    ((k94) obj).i(ca4Var);
                    ca4Var.J(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(n74.a());
                    }
                    ca4Var.e(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
