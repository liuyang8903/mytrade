package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class o54 {
    static int a(byte[] bArr, int i, n54 n54Var) {
        int j = j(bArr, i, n54Var);
        int i2 = n54Var.a;
        if (i2 < 0) {
            throw n74.d();
        }
        if (i2 > bArr.length - j) {
            throw n74.f();
        }
        if (i2 == 0) {
            n54Var.c = e64.n;
            return j;
        }
        n54Var.c = e64.r(bArr, j, i2);
        return j + i2;
    }

    static int b(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int c(a94 a94Var, byte[] bArr, int i, int i2, int i3, n54 n54Var) {
        s84 s84Var = (s84) a94Var;
        Object g = s84Var.g();
        int D = s84Var.D(g, bArr, i, i2, i3, n54Var);
        s84Var.a(g);
        n54Var.c = g;
        return D;
    }

    static int d(a94 a94Var, byte[] bArr, int i, int i2, n54 n54Var) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = k(i4, bArr, i3, n54Var);
            i4 = n54Var.a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw n74.f();
        }
        Object g = a94Var.g();
        int i6 = i5 + i4;
        a94Var.h(g, bArr, i5, i6, n54Var);
        a94Var.a(g);
        n54Var.c = g;
        return i6;
    }

    static int e(a94 a94Var, int i, byte[] bArr, int i2, int i3, k74 k74Var, n54 n54Var) {
        int d = d(a94Var, bArr, i2, i3, n54Var);
        k74Var.add(n54Var.c);
        while (d < i3) {
            int j = j(bArr, d, n54Var);
            if (i != n54Var.a) {
                break;
            }
            d = d(a94Var, bArr, j, i3, n54Var);
            k74Var.add(n54Var.c);
        }
        return d;
    }

    static int f(byte[] bArr, int i, k74 k74Var, n54 n54Var) {
        f74 f74Var = (f74) k74Var;
        int j = j(bArr, i, n54Var);
        int i2 = n54Var.a + j;
        while (j < i2) {
            j = j(bArr, j, n54Var);
            f74Var.h(n54Var.a);
        }
        if (j == i2) {
            return j;
        }
        throw n74.f();
    }

    static int g(byte[] bArr, int i, n54 n54Var) {
        int j = j(bArr, i, n54Var);
        int i2 = n54Var.a;
        if (i2 < 0) {
            throw n74.d();
        }
        if (i2 == 0) {
            n54Var.c = "";
            return j;
        }
        n54Var.c = new String(bArr, j, i2, l74.b);
        return j + i2;
    }

    static int h(byte[] bArr, int i, n54 n54Var) {
        int j = j(bArr, i, n54Var);
        int i2 = n54Var.a;
        if (i2 < 0) {
            throw n74.d();
        }
        if (i2 == 0) {
            n54Var.c = "";
            return j;
        }
        n54Var.c = ba4.d(bArr, j, i2);
        return j + i2;
    }

    static int i(int i, byte[] bArr, int i2, int i3, k94 k94Var, n54 n54Var) {
        if ((i >>> 3) == 0) {
            throw n74.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int m = m(bArr, i2, n54Var);
            k94Var.h(i, Long.valueOf(n54Var.b));
            return m;
        }
        if (i4 == 1) {
            k94Var.h(i, Long.valueOf(n(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int j = j(bArr, i2, n54Var);
            int i5 = n54Var.a;
            if (i5 < 0) {
                throw n74.d();
            }
            if (i5 > bArr.length - j) {
                throw n74.f();
            }
            if (i5 == 0) {
                k94Var.h(i, e64.n);
            } else {
                k94Var.h(i, e64.r(bArr, j, i5));
            }
            return j + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw n74.b();
            }
            k94Var.h(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        k94 e = k94.e();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int j2 = j(bArr, i2, n54Var);
            i7 = n54Var.a;
            if (i7 == i6) {
                i2 = j2;
                break;
            }
            i2 = i(i7, bArr, j2, i3, e, n54Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw n74.e();
        }
        k94Var.h(i, e);
        return i2;
    }

    static int j(byte[] bArr, int i, n54 n54Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return k(b, bArr, i2, n54Var);
        }
        n54Var.a = b;
        return i2;
    }

    static int k(int i, byte[] bArr, int i2, n54 n54Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            n54Var.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            n54Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            n54Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            n54Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                n54Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int l(int i, byte[] bArr, int i2, int i3, k74 k74Var, n54 n54Var) {
        f74 f74Var = (f74) k74Var;
        int j = j(bArr, i2, n54Var);
        f74Var.h(n54Var.a);
        while (j < i3) {
            int j2 = j(bArr, j, n54Var);
            if (i != n54Var.a) {
                break;
            }
            j = j(bArr, j2, n54Var);
            f74Var.h(n54Var.a);
        }
        return j;
    }

    static int m(byte[] bArr, int i, n54 n54Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            n54Var.b = j;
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
        n54Var.b = j2;
        return i3;
    }

    static long n(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }
}
