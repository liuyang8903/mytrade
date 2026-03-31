package defpackage;

import defpackage.aa3;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.metaquotes.channels.ChatMessage;
import okio.internal.Buffer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class w10 extends ki {
    private static final Logger c = Logger.getLogger(w10.class.getName());
    private static final boolean d = n83.B();
    x10 a;
    private boolean b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static abstract class b extends w10 {
        final byte[] e;
        final int f;
        int g;
        int h;

        b(int i) {
            super();
            if (i < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i, 20)];
            this.e = bArr;
            this.f = bArr.length;
        }

        final void R0(byte b) {
            byte[] bArr = this.e;
            int i = this.g;
            this.g = i + 1;
            bArr[i] = b;
            this.h++;
        }

        final void S0(int i) {
            byte[] bArr = this.e;
            int i2 = this.g;
            int i3 = i2 + 1;
            this.g = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.g = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.g = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.g = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
            this.h += 4;
        }

        final void T0(long j) {
            byte[] bArr = this.e;
            int i = this.g;
            int i2 = i + 1;
            this.g = i2;
            bArr[i] = (byte) (j & 255);
            int i3 = i + 2;
            this.g = i3;
            bArr[i2] = (byte) ((j >> 8) & 255);
            int i4 = i + 3;
            this.g = i4;
            bArr[i3] = (byte) ((j >> 16) & 255);
            int i5 = i + 4;
            this.g = i5;
            bArr[i4] = (byte) (255 & (j >> 24));
            int i6 = i + 5;
            this.g = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.g = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.g = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.g = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            this.h += 8;
        }

        final void U0(int i) {
            if (i >= 0) {
                W0(i);
            } else {
                X0(i);
            }
        }

        final void V0(int i, int i2) {
            W0(pg3.c(i, i2));
        }

        final void W0(int i) {
            if (!w10.d) {
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    bArr[i2] = (byte) ((i | ChatMessage.IS_IMAGE) & 255);
                    this.h++;
                    i >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i3 = this.g;
                this.g = i3 + 1;
                bArr2[i3] = (byte) i;
                this.h++;
                return;
            }
            long j = this.g;
            while ((i & (-128)) != 0) {
                byte[] bArr3 = this.e;
                int i4 = this.g;
                this.g = i4 + 1;
                n83.H(bArr3, i4, (byte) ((i | ChatMessage.IS_IMAGE) & 255));
                i >>>= 7;
            }
            byte[] bArr4 = this.e;
            int i5 = this.g;
            this.g = i5 + 1;
            n83.H(bArr4, i5, (byte) i);
            this.h += (int) (this.g - j);
        }

        final void X0(long j) {
            if (!w10.d) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    bArr[i] = (byte) ((((int) j) | ChatMessage.IS_IMAGE) & 255);
                    this.h++;
                    j >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i2 = this.g;
                this.g = i2 + 1;
                bArr2[i2] = (byte) j;
                this.h++;
                return;
            }
            long j2 = this.g;
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.e;
                int i3 = this.g;
                this.g = i3 + 1;
                n83.H(bArr3, i3, (byte) ((((int) j) | ChatMessage.IS_IMAGE) & 255));
                j >>>= 7;
            }
            byte[] bArr4 = this.e;
            int i4 = this.g;
            this.g = i4 + 1;
            n83.H(bArr4, i4, (byte) j);
            this.h += (int) (this.g - j2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c extends IOException {
        c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class d extends b {
        private final OutputStream i;

        d(OutputStream outputStream, int i) {
            super(i);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.i = outputStream;
        }

        private void Y0() {
            this.i.write(this.e, 0, this.g);
            this.g = 0;
        }

        private void Z0(int i) {
            if (this.f - this.g < i) {
                Y0();
            }
        }

        @Override // defpackage.w10
        public void A0(int i, dk1 dk1Var) {
            M0(1, 3);
            N0(2, i);
            b1(3, dk1Var);
            M0(1, 4);
        }

        @Override // defpackage.w10
        public void B0(int i, ni niVar) {
            M0(1, 3);
            N0(2, i);
            e0(3, niVar);
            M0(1, 4);
        }

        @Override // defpackage.w10
        public void K0(int i, String str) {
            M0(i, 2);
            L0(str);
        }

        @Override // defpackage.w10
        public void L0(String str) {
            int c;
            try {
                int length = str.length() * 3;
                int Q = w10.Q(length);
                int i = Q + length;
                int i2 = this.f;
                if (i > i2) {
                    byte[] bArr = new byte[length];
                    int b = aa3.b(str, bArr, 0, length);
                    O0(b);
                    a(bArr, 0, b);
                    return;
                }
                if (i > i2 - this.g) {
                    Y0();
                }
                int Q2 = w10.Q(str.length());
                int i3 = this.g;
                try {
                    if (Q2 == Q) {
                        int i4 = i3 + Q2;
                        this.g = i4;
                        int b2 = aa3.b(str, this.e, i4, this.f - i4);
                        this.g = i3;
                        c = (b2 - i3) - Q2;
                        W0(c);
                        this.g = b2;
                    } else {
                        c = aa3.c(str);
                        W0(c);
                        this.g = aa3.b(str, this.e, this.g, c);
                    }
                    this.h += c;
                } catch (aa3.d e) {
                    this.h -= this.g - i3;
                    this.g = i3;
                    throw e;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new c(e2);
                }
            } catch (aa3.d e3) {
                W(str, e3);
            }
        }

        @Override // defpackage.w10
        public void M0(int i, int i2) {
            O0(pg3.c(i, i2));
        }

        @Override // defpackage.w10
        public void N0(int i, int i2) {
            Z0(20);
            V0(i, 0);
            W0(i2);
        }

        @Override // defpackage.w10
        public void O0(int i) {
            Z0(5);
            W0(i);
        }

        @Override // defpackage.w10
        public void P0(int i, long j) {
            Z0(20);
            V0(i, 0);
            X0(j);
        }

        @Override // defpackage.w10
        public void Q0(long j) {
            Z0(10);
            X0(j);
        }

        @Override // defpackage.w10
        public void V() {
            if (this.g > 0) {
                Y0();
            }
        }

        @Override // defpackage.w10
        public void Z(byte b) {
            if (this.g == this.f) {
                Y0();
            }
            R0(b);
        }

        @Override // defpackage.w10, defpackage.ki
        public void a(byte[] bArr, int i, int i2) {
            a1(bArr, i, i2);
        }

        @Override // defpackage.w10
        public void a0(int i, boolean z) {
            Z0(11);
            V0(i, 0);
            R0(z ? (byte) 1 : (byte) 0);
        }

        public void a1(byte[] bArr, int i, int i2) {
            int i3 = this.f;
            int i4 = this.g;
            if (i3 - i4 >= i2) {
                System.arraycopy(bArr, i, this.e, i4, i2);
                this.g += i2;
                this.h += i2;
                return;
            }
            int i5 = i3 - i4;
            System.arraycopy(bArr, i, this.e, i4, i5);
            int i6 = i + i5;
            int i7 = i2 - i5;
            this.g = this.f;
            this.h += i5;
            Y0();
            if (i7 <= this.f) {
                System.arraycopy(bArr, i6, this.e, 0, i7);
                this.g = i7;
            } else {
                this.i.write(bArr, i6, i7);
            }
            this.h += i7;
        }

        public void b1(int i, dk1 dk1Var) {
            M0(i, 2);
            z0(dk1Var);
        }

        void c1(dk1 dk1Var, ck2 ck2Var) {
            O0(((n) dk1Var).c(ck2Var));
            ck2Var.f(dk1Var, this.a);
        }

        @Override // defpackage.w10
        public void d0(byte[] bArr, int i, int i2) {
            O0(i2);
            a1(bArr, i, i2);
        }

        @Override // defpackage.w10
        public void e0(int i, ni niVar) {
            M0(i, 2);
            f0(niVar);
        }

        @Override // defpackage.w10
        public void f0(ni niVar) {
            O0(niVar.size());
            niVar.C(this);
        }

        @Override // defpackage.w10
        public void k0(int i, int i2) {
            Z0(14);
            V0(i, 5);
            S0(i2);
        }

        @Override // defpackage.w10
        public void l0(int i) {
            Z0(4);
            S0(i);
        }

        @Override // defpackage.w10
        public void m0(int i, long j) {
            Z0(18);
            V0(i, 1);
            T0(j);
        }

        @Override // defpackage.w10
        public void n0(long j) {
            Z0(8);
            T0(j);
        }

        @Override // defpackage.w10
        public void u0(int i, int i2) {
            Z0(20);
            V0(i, 0);
            U0(i2);
        }

        @Override // defpackage.w10
        public void v0(int i) {
            if (i >= 0) {
                O0(i);
            } else {
                Q0(i);
            }
        }

        @Override // defpackage.w10
        void y0(int i, dk1 dk1Var, ck2 ck2Var) {
            M0(i, 2);
            c1(dk1Var, ck2Var);
        }

        @Override // defpackage.w10
        public void z0(dk1 dk1Var) {
            O0(dk1Var.d());
            dk1Var.f(this);
        }
    }

    public static int A(dk1 dk1Var) {
        return y(dk1Var.d());
    }

    static int B(dk1 dk1Var, ck2 ck2Var) {
        return y(((n) dk1Var).c(ck2Var));
    }

    static int C(int i) {
        return i > 4096 ? Buffer.SEGMENTING_THRESHOLD : i;
    }

    public static int D(int i, ni niVar) {
        return (O(1) * 2) + P(2, i) + f(3, niVar);
    }

    public static int E(int i, int i2) {
        return O(i) + F(i2);
    }

    public static int F(int i) {
        return 4;
    }

    public static int G(int i, long j) {
        return O(i) + H(j);
    }

    public static int H(long j) {
        return 8;
    }

    public static int I(int i, int i2) {
        return O(i) + J(i2);
    }

    public static int J(int i) {
        return Q(T(i));
    }

    public static int K(int i, long j) {
        return O(i) + L(j);
    }

    public static int L(long j) {
        return S(U(j));
    }

    public static int M(int i, String str) {
        return O(i) + N(str);
    }

    public static int N(String str) {
        int length;
        try {
            length = aa3.c(str);
        } catch (aa3.d unused) {
            length = str.getBytes(j61.b).length;
        }
        return y(length);
    }

    public static int O(int i) {
        return Q(pg3.c(i, 0));
    }

    public static int P(int i, int i2) {
        return O(i) + Q(i2);
    }

    public static int Q(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int R(int i, long j) {
        return O(i) + S(j);
    }

    public static int S(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int T(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long U(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static w10 Y(OutputStream outputStream, int i) {
        return new d(outputStream, i);
    }

    public static int c(int i, boolean z) {
        return O(i) + d(z);
    }

    public static int d(boolean z) {
        return 1;
    }

    public static int e(byte[] bArr) {
        return y(bArr.length);
    }

    public static int f(int i, ni niVar) {
        return O(i) + g(niVar);
    }

    public static int g(ni niVar) {
        return y(niVar.size());
    }

    public static int h(int i, double d2) {
        return O(i) + i(d2);
    }

    public static int i(double d2) {
        return 8;
    }

    public static int j(int i, int i2) {
        return O(i) + k(i2);
    }

    public static int k(int i) {
        return v(i);
    }

    public static int l(int i, int i2) {
        return O(i) + m(i2);
    }

    public static int m(int i) {
        return 4;
    }

    public static int n(int i, long j) {
        return O(i) + o(j);
    }

    public static int o(long j) {
        return 8;
    }

    public static int p(int i, float f) {
        return O(i) + q(f);
    }

    public static int q(float f) {
        return 4;
    }

    static int r(int i, dk1 dk1Var, ck2 ck2Var) {
        return (O(i) * 2) + t(dk1Var, ck2Var);
    }

    public static int s(dk1 dk1Var) {
        return dk1Var.d();
    }

    static int t(dk1 dk1Var, ck2 ck2Var) {
        return ((n) dk1Var).c(ck2Var);
    }

    public static int u(int i, int i2) {
        return O(i) + v(i2);
    }

    public static int v(int i) {
        return S(i);
    }

    public static int w(int i, long j) {
        return O(i) + x(j);
    }

    public static int x(long j) {
        return S(j);
    }

    static int y(int i) {
        return Q(i) + i;
    }

    static int z(int i, dk1 dk1Var, ck2 ck2Var) {
        return O(i) + B(dk1Var, ck2Var);
    }

    public abstract void A0(int i, dk1 dk1Var);

    public abstract void B0(int i, ni niVar);

    public final void C0(int i, int i2) {
        k0(i, i2);
    }

    public final void D0(int i) {
        l0(i);
    }

    public final void E0(int i, long j) {
        m0(i, j);
    }

    public final void F0(long j) {
        n0(j);
    }

    public final void G0(int i, int i2) {
        N0(i, T(i2));
    }

    public final void H0(int i) {
        O0(T(i));
    }

    public final void I0(int i, long j) {
        P0(i, U(j));
    }

    public final void J0(long j) {
        Q0(U(j));
    }

    public abstract void K0(int i, String str);

    public abstract void L0(String str);

    public abstract void M0(int i, int i2);

    public abstract void N0(int i, int i2);

    public abstract void O0(int i);

    public abstract void P0(int i, long j);

    public abstract void Q0(long j);

    public abstract void V();

    final void W(String str, aa3.d dVar) {
        c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(j61.b);
        try {
            O0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new c(e);
        }
    }

    boolean X() {
        return this.b;
    }

    public abstract void Z(byte b2);

    @Override // defpackage.ki
    public abstract void a(byte[] bArr, int i, int i2);

    public abstract void a0(int i, boolean z);

    public final void b0(boolean z) {
        Z(z ? (byte) 1 : (byte) 0);
    }

    public final void c0(byte[] bArr) {
        d0(bArr, 0, bArr.length);
    }

    abstract void d0(byte[] bArr, int i, int i2);

    public abstract void e0(int i, ni niVar);

    public abstract void f0(ni niVar);

    public final void g0(int i, double d2) {
        m0(i, Double.doubleToRawLongBits(d2));
    }

    public final void h0(double d2) {
        n0(Double.doubleToRawLongBits(d2));
    }

    public final void i0(int i, int i2) {
        u0(i, i2);
    }

    public final void j0(int i) {
        v0(i);
    }

    public abstract void k0(int i, int i2);

    public abstract void l0(int i);

    public abstract void m0(int i, long j);

    public abstract void n0(long j);

    public final void o0(int i, float f) {
        k0(i, Float.floatToRawIntBits(f));
    }

    public final void p0(float f) {
        l0(Float.floatToRawIntBits(f));
    }

    public final void q0(int i, dk1 dk1Var) {
        M0(i, 3);
        s0(dk1Var);
        M0(i, 4);
    }

    final void r0(int i, dk1 dk1Var, ck2 ck2Var) {
        M0(i, 3);
        t0(dk1Var, ck2Var);
        M0(i, 4);
    }

    public final void s0(dk1 dk1Var) {
        dk1Var.f(this);
    }

    final void t0(dk1 dk1Var, ck2 ck2Var) {
        ck2Var.f(dk1Var, this.a);
    }

    public abstract void u0(int i, int i2);

    public abstract void v0(int i);

    public final void w0(int i, long j) {
        P0(i, j);
    }

    public final void x0(long j) {
        Q0(j);
    }

    abstract void y0(int i, dk1 dk1Var, ck2 ck2Var);

    public abstract void z0(dk1 dk1Var);

    private w10() {
    }
}
