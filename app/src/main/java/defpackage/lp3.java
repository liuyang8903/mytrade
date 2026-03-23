package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class lp3 {
    static int a(byte[] bArr, int i, kp3 kp3Var) {
        int j = j(bArr, i, kp3Var);
        int i2 = kp3Var.a;
        if (i2 < 0) {
            throw kr3.d();
        }
        if (i2 > bArr.length - j) {
            throw kr3.f();
        }
        if (i2 == 0) {
            kp3Var.c = bq3.n;
            return j;
        }
        kp3Var.c = bq3.s(bArr, j, i2);
        return j + i2;
    }

    static int b(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int c(xs3 xs3Var, byte[] bArr, int i, int i2, int i3, kp3 kp3Var) {
        ps3 ps3Var = (ps3) xs3Var;
        Object g = ps3Var.g();
        int D = ps3Var.D(g, bArr, i, i2, i3, kp3Var);
        ps3Var.a(g);
        kp3Var.c = g;
        return D;
    }

    static int d(xs3 xs3Var, byte[] bArr, int i, int i2, kp3 kp3Var) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = k(i4, bArr, i3, kp3Var);
            i4 = kp3Var.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw kr3.f();
        }
        Object g = xs3Var.g();
        int i6 = i5 + i4;
        xs3Var.h(g, bArr, i5, i6, kp3Var);
        xs3Var.a(g);
        kp3Var.c = g;
        return i6;
    }

    static int e(xs3 xs3Var, int i, byte[] bArr, int i2, int i3, hr3 hr3Var, kp3 kp3Var) {
        int d = d(xs3Var, bArr, i2, i3, kp3Var);
        hr3Var.add(kp3Var.c);
        while (d < i3) {
            int j = j(bArr, d, kp3Var);
            if (i != kp3Var.a) {
                break;
            }
            d = d(xs3Var, bArr, j, i3, kp3Var);
            hr3Var.add(kp3Var.c);
        }
        return d;
    }

    static int f(byte[] bArr, int i, hr3 hr3Var, kp3 kp3Var) {
        cr3 cr3Var = (cr3) hr3Var;
        int j = j(bArr, i, kp3Var);
        int i2 = kp3Var.a + j;
        while (j < i2) {
            j = j(bArr, j, kp3Var);
            cr3Var.i(kp3Var.a);
        }
        if (j == i2) {
            return j;
        }
        throw kr3.f();
    }

    static int g(byte[] bArr, int i, kp3 kp3Var) {
        int j = j(bArr, i, kp3Var);
        int i2 = kp3Var.a;
        if (i2 < 0) {
            throw kr3.d();
        }
        if (i2 == 0) {
            kp3Var.c = "";
            return j;
        }
        kp3Var.c = new String(bArr, j, i2, ir3.b);
        return j + i2;
    }

    static int h(byte[] bArr, int i, kp3 kp3Var) {
        int j = j(bArr, i, kp3Var);
        int i2 = kp3Var.a;
        if (i2 < 0) {
            throw kr3.d();
        }
        if (i2 == 0) {
            kp3Var.c = "";
            return j;
        }
        kp3Var.c = yt3.d(bArr, j, i2);
        return j + i2;
    }

    static int i(int i, byte[] bArr, int i2, int i3, ht3 ht3Var, kp3 kp3Var) {
        if ((i >>> 3) == 0) {
            throw kr3.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int m = m(bArr, i2, kp3Var);
            ht3Var.h(i, Long.valueOf(kp3Var.b));
            return m;
        }
        if (i4 == 1) {
            ht3Var.h(i, Long.valueOf(n(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int j = j(bArr, i2, kp3Var);
            int i5 = kp3Var.a;
            if (i5 < 0) {
                throw kr3.d();
            }
            if (i5 > bArr.length - j) {
                throw kr3.f();
            }
            if (i5 == 0) {
                ht3Var.h(i, bq3.n);
            } else {
                ht3Var.h(i, bq3.s(bArr, j, i5));
            }
            return j + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw kr3.b();
            }
            ht3Var.h(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        ht3 e = ht3.e();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int j2 = j(bArr, i2, kp3Var);
            i7 = kp3Var.a;
            if (i7 == i6) {
                i2 = j2;
                break;
            }
            i2 = i(i7, bArr, j2, i3, e, kp3Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw kr3.e();
        }
        ht3Var.h(i, e);
        return i2;
    }

    static int j(byte[] bArr, int i, kp3 kp3Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return k(b, bArr, i2, kp3Var);
        }
        kp3Var.a = b;
        return i2;
    }

    static int k(int i, byte[] bArr, int i2, kp3 kp3Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            kp3Var.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            kp3Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            kp3Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            kp3Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                kp3Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int l(int i, byte[] bArr, int i2, int i3, hr3 hr3Var, kp3 kp3Var) {
        cr3 cr3Var = (cr3) hr3Var;
        int j = j(bArr, i2, kp3Var);
        cr3Var.i(kp3Var.a);
        while (j < i3) {
            int j2 = j(bArr, j, kp3Var);
            if (i != kp3Var.a) {
                break;
            }
            j = j(bArr, j2, kp3Var);
            cr3Var.i(kp3Var.a);
        }
        return j;
    }

    static int m(byte[] bArr, int i, kp3 kp3Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            kp3Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        kp3Var.b = j2;
        return i3;
    }

    static long n(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }
}
