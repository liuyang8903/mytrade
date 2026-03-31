package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.internal.Buffer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u10 {
    private static volatile int f = 100;
    int a;
    int b;
    int c;
    v10 d;
    private boolean e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b extends u10 {
        private final byte[] g;
        private final boolean h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private boolean n;
        private int o;

        private void O() {
            int i = this.i + this.j;
            this.i = i;
            int i2 = i - this.l;
            int i3 = this.o;
            if (i2 <= i3) {
                this.j = 0;
                return;
            }
            int i4 = i2 - i3;
            this.j = i4;
            this.i = i - i4;
        }

        private void Q() {
            if (this.i - this.k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.g;
                int i2 = this.k;
                this.k = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw p61.f();
        }

        private void S() {
            for (int i = 0; i < 10; i++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw p61.f();
        }

        @Override // defpackage.u10
        public String A() {
            int L = L();
            if (L > 0) {
                int i = this.i;
                int i2 = this.k;
                if (L <= i - i2) {
                    String str = new String(this.g, i2, L, j61.b);
                    this.k += L;
                    return str;
                }
            }
            if (L == 0) {
                return "";
            }
            if (L < 0) {
                throw p61.g();
            }
            throw p61.m();
        }

        @Override // defpackage.u10
        public String B() {
            int L = L();
            if (L > 0) {
                int i = this.i;
                int i2 = this.k;
                if (L <= i - i2) {
                    String a = aa3.a(this.g, i2, L);
                    this.k += L;
                    return a;
                }
            }
            if (L == 0) {
                return "";
            }
            if (L <= 0) {
                throw p61.g();
            }
            throw p61.m();
        }

        @Override // defpackage.u10
        public int C() {
            if (f()) {
                this.m = 0;
                return 0;
            }
            int L = L();
            this.m = L;
            if (pg3.a(L) != 0) {
                return this.m;
            }
            throw p61.c();
        }

        @Override // defpackage.u10
        public int D() {
            return L();
        }

        @Override // defpackage.u10
        public long E() {
            return M();
        }

        @Override // defpackage.u10
        public boolean F(int i) {
            int b = pg3.b(i);
            if (b == 0) {
                Q();
                return true;
            }
            if (b == 1) {
                P(8);
                return true;
            }
            if (b == 2) {
                P(L());
                return true;
            }
            if (b == 3) {
                G();
                a(pg3.c(pg3.a(i), 4));
                return true;
            }
            if (b == 4) {
                return false;
            }
            if (b != 5) {
                throw p61.e();
            }
            P(4);
            return true;
        }

        public byte H() {
            int i = this.k;
            if (i == this.i) {
                throw p61.m();
            }
            byte[] bArr = this.g;
            this.k = i + 1;
            return bArr[i];
        }

        public byte[] I(int i) {
            if (i > 0) {
                int i2 = this.i;
                int i3 = this.k;
                if (i <= i2 - i3) {
                    int i4 = i + i3;
                    this.k = i4;
                    return Arrays.copyOfRange(this.g, i3, i4);
                }
            }
            if (i > 0) {
                throw p61.m();
            }
            if (i == 0) {
                return j61.d;
            }
            throw p61.g();
        }

        public int J() {
            int i = this.k;
            if (this.i - i < 4) {
                throw p61.m();
            }
            byte[] bArr = this.g;
            this.k = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public long K() {
            int i = this.k;
            if (this.i - i < 8) {
                throw p61.m();
            }
            byte[] bArr = this.g;
            this.k = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }

        public int L() {
            int i;
            int i2 = this.k;
            int i3 = this.i;
            if (i3 != i2) {
                byte[] bArr = this.g;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.k = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.k = i5;
                    return i;
                }
            }
            return (int) N();
        }

        public long M() {
            long j;
            long j2;
            long j3;
            long j4;
            int i = this.k;
            int i2 = this.i;
            if (i2 != i) {
                byte[] bArr = this.g;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.k = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                j4 = (-2080896) ^ i9;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (bArr[i8] << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    i8 = i + 6;
                                    long j7 = j6 ^ (bArr[i4] << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (bArr[i8] << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i8 = i + 8;
                                            j7 = j6 ^ (bArr[i4] << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (bArr[i8] << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i10 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i10;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j4 = j2 ^ j7;
                                }
                                j = j3 ^ j6;
                            }
                            i4 = i8;
                            j = j4;
                        }
                    }
                    this.k = i4;
                    return j;
                }
            }
            return N();
        }

        long N() {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                j |= (r3 & Byte.MAX_VALUE) << i;
                if ((H() & 128) == 0) {
                    return j;
                }
            }
            throw p61.f();
        }

        public void P(int i) {
            if (i >= 0) {
                int i2 = this.i;
                int i3 = this.k;
                if (i <= i2 - i3) {
                    this.k = i3 + i;
                    return;
                }
            }
            if (i >= 0) {
                throw p61.m();
            }
            throw p61.g();
        }

        @Override // defpackage.u10
        public void a(int i) {
            if (this.m != i) {
                throw p61.b();
            }
        }

        @Override // defpackage.u10
        public int e() {
            return this.k - this.l;
        }

        @Override // defpackage.u10
        public boolean f() {
            return this.k == this.i;
        }

        @Override // defpackage.u10
        public void l(int i) {
            this.o = i;
            O();
        }

        @Override // defpackage.u10
        public int m(int i) {
            if (i < 0) {
                throw p61.g();
            }
            int e = i + e();
            if (e < 0) {
                throw p61.h();
            }
            int i2 = this.o;
            if (e > i2) {
                throw p61.m();
            }
            this.o = e;
            O();
            return i2;
        }

        @Override // defpackage.u10
        public boolean n() {
            return M() != 0;
        }

        @Override // defpackage.u10
        public ni o() {
            int L = L();
            if (L > 0) {
                int i = this.i;
                int i2 = this.k;
                if (L <= i - i2) {
                    ni B = (this.h && this.n) ? ni.B(this.g, i2, L) : ni.k(this.g, i2, L);
                    this.k += L;
                    return B;
                }
            }
            return L == 0 ? ni.n : ni.z(I(L));
        }

        @Override // defpackage.u10
        public double p() {
            return Double.longBitsToDouble(K());
        }

        @Override // defpackage.u10
        public int q() {
            return L();
        }

        @Override // defpackage.u10
        public int r() {
            return J();
        }

        @Override // defpackage.u10
        public long s() {
            return K();
        }

        @Override // defpackage.u10
        public float t() {
            return Float.intBitsToFloat(J());
        }

        @Override // defpackage.u10
        public int u() {
            return L();
        }

        @Override // defpackage.u10
        public long v() {
            return M();
        }

        @Override // defpackage.u10
        public int w() {
            return J();
        }

        @Override // defpackage.u10
        public long x() {
            return K();
        }

        @Override // defpackage.u10
        public int y() {
            return u10.c(L());
        }

        @Override // defpackage.u10
        public long z() {
            return u10.d(M());
        }

        private b(byte[] bArr, int i, int i2, boolean z) {
            super();
            this.o = Integer.MAX_VALUE;
            this.g = bArr;
            this.i = i2 + i;
            this.k = i;
            this.l = i;
            this.h = z;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class c extends u10 {
        private final InputStream g;
        private final byte[] h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private int n;

        private static int H(InputStream inputStream) {
            try {
                return inputStream.available();
            } catch (p61 e) {
                e.j();
                throw e;
            }
        }

        private static int I(InputStream inputStream, byte[] bArr, int i, int i2) {
            try {
                return inputStream.read(bArr, i, i2);
            } catch (p61 e) {
                e.j();
                throw e;
            }
        }

        private ni J(int i) {
            byte[] M = M(i);
            if (M != null) {
                return ni.i(M);
            }
            int i2 = this.k;
            int i3 = this.i;
            int i4 = i3 - i2;
            this.m += i3;
            this.k = 0;
            this.i = 0;
            List<byte[]> N = N(i - i4);
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, i2, bArr, 0, i4);
            for (byte[] bArr2 : N) {
                System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                i4 += bArr2.length;
            }
            return ni.z(bArr);
        }

        private byte[] L(int i, boolean z) {
            byte[] M = M(i);
            if (M != null) {
                return z ? (byte[]) M.clone() : M;
            }
            int i2 = this.k;
            int i3 = this.i;
            int i4 = i3 - i2;
            this.m += i3;
            this.k = 0;
            this.i = 0;
            List<byte[]> N = N(i - i4);
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, i2, bArr, 0, i4);
            for (byte[] bArr2 : N) {
                System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                i4 += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i) {
            if (i == 0) {
                return j61.d;
            }
            if (i < 0) {
                throw p61.g();
            }
            int i2 = this.m;
            int i3 = this.k;
            int i4 = i2 + i3 + i;
            if (i4 - this.c > 0) {
                throw p61.l();
            }
            int i5 = this.n;
            if (i4 > i5) {
                W((i5 - i2) - i3);
                throw p61.m();
            }
            int i6 = this.i - i3;
            int i7 = i - i6;
            if (i7 >= 4096 && i7 > H(this.g)) {
                return null;
            }
            byte[] bArr = new byte[i];
            System.arraycopy(this.h, this.k, bArr, 0, i6);
            this.m += this.i;
            this.k = 0;
            this.i = 0;
            while (i6 < i) {
                int I = I(this.g, bArr, i6, i - i6);
                if (I == -1) {
                    throw p61.m();
                }
                this.m += I;
                i6 += I;
            }
            return bArr;
        }

        private List N(int i) {
            ArrayList arrayList = new ArrayList();
            while (i > 0) {
                int min = Math.min(i, Buffer.SEGMENTING_THRESHOLD);
                byte[] bArr = new byte[min];
                int i2 = 0;
                while (i2 < min) {
                    int read = this.g.read(bArr, i2, min - i2);
                    if (read == -1) {
                        throw p61.m();
                    }
                    this.m += read;
                    i2 += read;
                }
                i -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i = this.i + this.j;
            this.i = i;
            int i2 = this.m + i;
            int i3 = this.n;
            if (i2 <= i3) {
                this.j = 0;
                return;
            }
            int i4 = i2 - i3;
            this.j = i4;
            this.i = i - i4;
        }

        private void U(int i) {
            if (b0(i)) {
                return;
            }
            if (i <= (this.c - this.m) - this.k) {
                throw p61.m();
            }
            throw p61.l();
        }

        private static long V(InputStream inputStream, long j) {
            try {
                return inputStream.skip(j);
            } catch (p61 e) {
                e.j();
                throw e;
            }
        }

        private void X(int i) {
            if (i < 0) {
                throw p61.g();
            }
            int i2 = this.m;
            int i3 = this.k;
            int i4 = i2 + i3 + i;
            int i5 = this.n;
            if (i4 > i5) {
                W((i5 - i2) - i3);
                throw p61.m();
            }
            this.m = i2 + i3;
            int i6 = this.i - i3;
            this.i = 0;
            this.k = 0;
            while (i6 < i) {
                try {
                    long j = i - i6;
                    long V = V(this.g, j);
                    if (V < 0 || V > j) {
                        throw new IllegalStateException(this.g.getClass() + "#skip returned invalid result: " + V + "\nThe InputStream implementation is buggy.");
                    }
                    if (V == 0) {
                        break;
                    } else {
                        i6 += (int) V;
                    }
                } finally {
                    this.m += i6;
                    T();
                }
            }
            if (i6 >= i) {
                return;
            }
            int i7 = this.i;
            int i8 = i7 - this.k;
            this.k = i7;
            U(1);
            while (true) {
                int i9 = i - i8;
                int i10 = this.i;
                if (i9 <= i10) {
                    this.k = i9;
                    return;
                } else {
                    i8 += i10;
                    this.k = i10;
                    U(1);
                }
            }
        }

        private void Y() {
            if (this.i - this.k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.h;
                int i2 = this.k;
                this.k = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw p61.f();
        }

        private void a0() {
            for (int i = 0; i < 10; i++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw p61.f();
        }

        private boolean b0(int i) {
            int i2 = this.k;
            int i3 = i2 + i;
            int i4 = this.i;
            if (i3 <= i4) {
                throw new IllegalStateException("refillBuffer() called when " + i + " bytes were already available in buffer");
            }
            int i5 = this.c;
            int i6 = this.m;
            if (i > (i5 - i6) - i2 || i6 + i2 + i > this.n) {
                return false;
            }
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = this.h;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.m += i2;
                this.i -= i2;
                this.k = 0;
            }
            InputStream inputStream = this.g;
            byte[] bArr2 = this.h;
            int i7 = this.i;
            int I = I(inputStream, bArr2, i7, Math.min(bArr2.length - i7, (this.c - this.m) - i7));
            if (I == 0 || I < -1 || I > this.h.length) {
                throw new IllegalStateException(this.g.getClass() + "#read(byte[]) returned invalid result: " + I + "\nThe InputStream implementation is buggy.");
            }
            if (I <= 0) {
                return false;
            }
            this.i += I;
            T();
            if (this.i >= i) {
                return true;
            }
            return b0(i);
        }

        @Override // defpackage.u10
        public String A() {
            int Q = Q();
            if (Q > 0) {
                int i = this.i;
                int i2 = this.k;
                if (Q <= i - i2) {
                    String str = new String(this.h, i2, Q, j61.b);
                    this.k += Q;
                    return str;
                }
            }
            if (Q == 0) {
                return "";
            }
            if (Q < 0) {
                throw p61.g();
            }
            if (Q > this.i) {
                return new String(L(Q, false), j61.b);
            }
            U(Q);
            String str2 = new String(this.h, this.k, Q, j61.b);
            this.k += Q;
            return str2;
        }

        @Override // defpackage.u10
        public String B() {
            byte[] L;
            int Q = Q();
            int i = this.k;
            int i2 = this.i;
            if (Q <= i2 - i && Q > 0) {
                L = this.h;
                this.k = i + Q;
            } else {
                if (Q == 0) {
                    return "";
                }
                if (Q < 0) {
                    throw p61.g();
                }
                i = 0;
                if (Q <= i2) {
                    U(Q);
                    L = this.h;
                    this.k = Q;
                } else {
                    L = L(Q, false);
                }
            }
            return aa3.a(L, i, Q);
        }

        @Override // defpackage.u10
        public int C() {
            if (f()) {
                this.l = 0;
                return 0;
            }
            int Q = Q();
            this.l = Q;
            if (pg3.a(Q) != 0) {
                return this.l;
            }
            throw p61.c();
        }

        @Override // defpackage.u10
        public int D() {
            return Q();
        }

        @Override // defpackage.u10
        public long E() {
            return R();
        }

        @Override // defpackage.u10
        public boolean F(int i) {
            int b = pg3.b(i);
            if (b == 0) {
                Y();
                return true;
            }
            if (b == 1) {
                W(8);
                return true;
            }
            if (b == 2) {
                W(Q());
                return true;
            }
            if (b == 3) {
                G();
                a(pg3.c(pg3.a(i), 4));
                return true;
            }
            if (b == 4) {
                return false;
            }
            if (b != 5) {
                throw p61.e();
            }
            W(4);
            return true;
        }

        public byte K() {
            if (this.k == this.i) {
                U(1);
            }
            byte[] bArr = this.h;
            int i = this.k;
            this.k = i + 1;
            return bArr[i];
        }

        public int O() {
            int i = this.k;
            if (this.i - i < 4) {
                U(4);
                i = this.k;
            }
            byte[] bArr = this.h;
            this.k = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public long P() {
            int i = this.k;
            if (this.i - i < 8) {
                U(8);
                i = this.k;
            }
            byte[] bArr = this.h;
            this.k = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }

        public int Q() {
            int i;
            int i2 = this.k;
            int i3 = this.i;
            if (i3 != i2) {
                byte[] bArr = this.h;
                int i4 = i2 + 1;
                byte b = bArr[i2];
                if (b >= 0) {
                    this.k = i4;
                    return b;
                }
                if (i3 - i4 >= 9) {
                    int i5 = i2 + 2;
                    int i6 = (bArr[i4] << 7) ^ b;
                    if (i6 < 0) {
                        i = i6 ^ (-128);
                    } else {
                        int i7 = i2 + 3;
                        int i8 = (bArr[i5] << 14) ^ i6;
                        if (i8 >= 0) {
                            i = i8 ^ 16256;
                        } else {
                            int i9 = i2 + 4;
                            int i10 = i8 ^ (bArr[i7] << 21);
                            if (i10 < 0) {
                                i = (-2080896) ^ i10;
                            } else {
                                i7 = i2 + 5;
                                byte b2 = bArr[i9];
                                int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                                if (b2 < 0) {
                                    i9 = i2 + 6;
                                    if (bArr[i7] < 0) {
                                        i7 = i2 + 7;
                                        if (bArr[i9] < 0) {
                                            i9 = i2 + 8;
                                            if (bArr[i7] < 0) {
                                                i7 = i2 + 9;
                                                if (bArr[i9] < 0) {
                                                    int i12 = i2 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i5 = i12;
                                                        i = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i = i11;
                                }
                                i = i11;
                            }
                            i5 = i9;
                        }
                        i5 = i7;
                    }
                    this.k = i5;
                    return i;
                }
            }
            return (int) S();
        }

        public long R() {
            long j;
            long j2;
            long j3;
            long j4;
            int i = this.k;
            int i2 = this.i;
            if (i2 != i) {
                byte[] bArr = this.h;
                int i3 = i + 1;
                byte b = bArr[i];
                if (b >= 0) {
                    this.k = i3;
                    return b;
                }
                if (i2 - i3 >= 9) {
                    int i4 = i + 2;
                    int i5 = (bArr[i3] << 7) ^ b;
                    if (i5 < 0) {
                        j = i5 ^ (-128);
                    } else {
                        int i6 = i + 3;
                        int i7 = (bArr[i4] << 14) ^ i5;
                        if (i7 >= 0) {
                            j = i7 ^ 16256;
                            i4 = i6;
                        } else {
                            int i8 = i + 4;
                            int i9 = i7 ^ (bArr[i6] << 21);
                            if (i9 < 0) {
                                j4 = (-2080896) ^ i9;
                            } else {
                                long j5 = i9;
                                i4 = i + 5;
                                long j6 = j5 ^ (bArr[i8] << 28);
                                if (j6 >= 0) {
                                    j3 = 266354560;
                                } else {
                                    i8 = i + 6;
                                    long j7 = j6 ^ (bArr[i4] << 35);
                                    if (j7 < 0) {
                                        j2 = -34093383808L;
                                    } else {
                                        i4 = i + 7;
                                        j6 = j7 ^ (bArr[i8] << 42);
                                        if (j6 >= 0) {
                                            j3 = 4363953127296L;
                                        } else {
                                            i8 = i + 8;
                                            j7 = j6 ^ (bArr[i4] << 49);
                                            if (j7 < 0) {
                                                j2 = -558586000294016L;
                                            } else {
                                                i4 = i + 9;
                                                long j8 = (j7 ^ (bArr[i8] << 56)) ^ 71499008037633920L;
                                                if (j8 < 0) {
                                                    int i10 = i + 10;
                                                    if (bArr[i4] >= 0) {
                                                        i4 = i10;
                                                    }
                                                }
                                                j = j8;
                                            }
                                        }
                                    }
                                    j4 = j2 ^ j7;
                                }
                                j = j3 ^ j6;
                            }
                            i4 = i8;
                            j = j4;
                        }
                    }
                    this.k = i4;
                    return j;
                }
            }
            return S();
        }

        long S() {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                j |= (r3 & Byte.MAX_VALUE) << i;
                if ((K() & 128) == 0) {
                    return j;
                }
            }
            throw p61.f();
        }

        public void W(int i) {
            int i2 = this.i;
            int i3 = this.k;
            if (i > i2 - i3 || i < 0) {
                X(i);
            } else {
                this.k = i3 + i;
            }
        }

        @Override // defpackage.u10
        public void a(int i) {
            if (this.l != i) {
                throw p61.b();
            }
        }

        @Override // defpackage.u10
        public int e() {
            return this.m + this.k;
        }

        @Override // defpackage.u10
        public boolean f() {
            return this.k == this.i && !b0(1);
        }

        @Override // defpackage.u10
        public void l(int i) {
            this.n = i;
            T();
        }

        @Override // defpackage.u10
        public int m(int i) {
            if (i < 0) {
                throw p61.g();
            }
            int i2 = i + this.m + this.k;
            if (i2 < 0) {
                throw p61.h();
            }
            int i3 = this.n;
            if (i2 > i3) {
                throw p61.m();
            }
            this.n = i2;
            T();
            return i3;
        }

        @Override // defpackage.u10
        public boolean n() {
            return R() != 0;
        }

        @Override // defpackage.u10
        public ni o() {
            int Q = Q();
            int i = this.i;
            int i2 = this.k;
            if (Q <= i - i2 && Q > 0) {
                ni k = ni.k(this.h, i2, Q);
                this.k += Q;
                return k;
            }
            if (Q == 0) {
                return ni.n;
            }
            if (Q >= 0) {
                return J(Q);
            }
            throw p61.g();
        }

        @Override // defpackage.u10
        public double p() {
            return Double.longBitsToDouble(P());
        }

        @Override // defpackage.u10
        public int q() {
            return Q();
        }

        @Override // defpackage.u10
        public int r() {
            return O();
        }

        @Override // defpackage.u10
        public long s() {
            return P();
        }

        @Override // defpackage.u10
        public float t() {
            return Float.intBitsToFloat(O());
        }

        @Override // defpackage.u10
        public int u() {
            return Q();
        }

        @Override // defpackage.u10
        public long v() {
            return R();
        }

        @Override // defpackage.u10
        public int w() {
            return O();
        }

        @Override // defpackage.u10
        public long x() {
            return P();
        }

        @Override // defpackage.u10
        public int y() {
            return u10.c(Q());
        }

        @Override // defpackage.u10
        public long z() {
            return u10.d(R());
        }

        private c(InputStream inputStream, int i) {
            super();
            this.n = Integer.MAX_VALUE;
            j61.b(inputStream, "input");
            this.g = inputStream;
            this.h = new byte[i];
            this.i = 0;
            this.k = 0;
            this.m = 0;
        }
    }

    public static int c(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long d(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static u10 g(InputStream inputStream) {
        return h(inputStream, Buffer.SEGMENTING_THRESHOLD);
    }

    public static u10 h(InputStream inputStream, int i) {
        if (i > 0) {
            return inputStream == null ? i(j61.d) : new c(inputStream, i);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static u10 i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static u10 j(byte[] bArr, int i, int i2) {
        return k(bArr, i, i2, false);
    }

    static u10 k(byte[] bArr, int i, int i2, boolean z) {
        b bVar = new b(bArr, i, i2, z);
        try {
            bVar.m(i2);
            return bVar;
        } catch (p61 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract String A();

    public abstract String B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i);

    public void G() {
        int C;
        do {
            C = C();
            if (C == 0) {
                return;
            }
            b();
            this.a++;
            this.a--;
        } while (F(C));
    }

    public abstract void a(int i);

    public void b() {
        if (this.a >= this.b) {
            throw p61.i();
        }
    }

    public abstract int e();

    public abstract boolean f();

    public abstract void l(int i);

    public abstract int m(int i);

    public abstract boolean n();

    public abstract ni o();

    public abstract double p();

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract float t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract int y();

    public abstract long z();

    private u10() {
        this.b = f;
        this.c = Integer.MAX_VALUE;
        this.e = false;
    }
}
