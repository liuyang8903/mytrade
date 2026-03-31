package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class m64 extends p54 {
    private static final Logger b = Logger.getLogger(m64.class.getName());
    private static final boolean c = t94.C();
    n64 a;

    /* synthetic */ m64(l64 l64Var) {
    }

    static int A(p84 p84Var, a94 a94Var) {
        k54 k54Var = (k54) p84Var;
        int i = k54Var.i();
        if (i == -1) {
            i = a94Var.e(k54Var);
            k54Var.k(i);
        }
        return a(i) + i;
    }

    public static int B(String str) {
        int length;
        try {
            length = ba4.c(str);
        } catch (aa4 unused) {
            length = str.getBytes(l74.b).length;
        }
        return a(length) + length;
    }

    public static int C(int i) {
        return a(i << 3);
    }

    public static int a(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int b(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static m64 c(byte[] bArr) {
        return new j64(bArr, 0, bArr.length);
    }

    public static int x(e64 e64Var) {
        int f = e64Var.f();
        return a(f) + f;
    }

    static int y(int i, p84 p84Var, a94 a94Var) {
        int a = a(i << 3);
        int i2 = a + a;
        k54 k54Var = (k54) p84Var;
        int i3 = k54Var.i();
        if (i3 == -1) {
            i3 = a94Var.e(k54Var);
            k54Var.k(i3);
        }
        return i2 + i3;
    }

    public static int z(int i) {
        if (i >= 0) {
            return a(i);
        }
        return 10;
    }

    public final void d() {
        if (g() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void e(String str, aa4 aa4Var) {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) aa4Var);
        byte[] bytes = str.getBytes(l74.b);
        try {
            int length = bytes.length;
            u(length);
            q(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new k64(e);
        }
    }

    public abstract int g();

    public abstract void h(byte b2);

    public abstract void i(int i, boolean z);

    public abstract void j(int i, e64 e64Var);

    public abstract void k(int i, int i2);

    public abstract void l(int i);

    public abstract void m(int i, long j);

    public abstract void n(long j);

    public abstract void o(int i, int i2);

    public abstract void p(int i);

    public abstract void q(byte[] bArr, int i, int i2);

    public abstract void r(int i, String str);

    public abstract void s(int i, int i2);

    public abstract void t(int i, int i2);

    public abstract void u(int i);

    public abstract void v(int i, long j);

    public abstract void w(long j);
}
