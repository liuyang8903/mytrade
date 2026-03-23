package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class jq3 extends mp3 {
    private static final Logger b = Logger.getLogger(jq3.class.getName());
    private static final boolean c = qt3.C();
    kq3 a;

    /* synthetic */ jq3(iq3 iq3Var) {
    }

    static int A(ms3 ms3Var, xs3 xs3Var) {
        hp3 hp3Var = (hp3) ms3Var;
        int j = hp3Var.j();
        if (j == -1) {
            j = xs3Var.e(hp3Var);
            hp3Var.l(j);
        }
        return a(j) + j;
    }

    public static int B(String str) {
        int length;
        try {
            length = yt3.c(str);
        } catch (xt3 unused) {
            length = str.getBytes(ir3.b).length;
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

    public static jq3 c(byte[] bArr) {
        return new gq3(bArr, 0, bArr.length);
    }

    public static int x(bq3 bq3Var) {
        int h = bq3Var.h();
        return a(h) + h;
    }

    static int y(int i, ms3 ms3Var, xs3 xs3Var) {
        int a = a(i << 3);
        int i2 = a + a;
        hp3 hp3Var = (hp3) ms3Var;
        int j = hp3Var.j();
        if (j == -1) {
            j = xs3Var.e(hp3Var);
            hp3Var.l(j);
        }
        return i2 + j;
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

    final void e(String str, xt3 xt3Var) {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) xt3Var);
        byte[] bytes = str.getBytes(ir3.b);
        try {
            int length = bytes.length;
            u(length);
            q(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new hq3(e);
        }
    }

    public abstract int g();

    public abstract void h(byte b2);

    public abstract void i(int i, boolean z);

    public abstract void j(int i, bq3 bq3Var);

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
