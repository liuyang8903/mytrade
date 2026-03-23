package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class bq3 implements Iterable, Serializable {
    public static final bq3 n = new yp3(ir3.d);
    private static final Comparator o;
    private static final aq3 p;
    private int m = 0;

    static {
        int i = jp3.a;
        p = new aq3(null);
        o = new op3();
    }

    bq3() {
    }

    static int p(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i + " < 0");
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + ", " + i2);
        }
        throw new IndexOutOfBoundsException("End index: " + i2 + " >= " + i3);
    }

    public static bq3 s(byte[] bArr, int i, int i2) {
        p(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new yp3(bArr2);
    }

    public static bq3 t(String str) {
        return new yp3(str.getBytes(ir3.b));
    }

    public abstract byte d(int i);

    public abstract boolean equals(Object obj);

    abstract byte f(int i);

    public abstract int h();

    public final int hashCode() {
        int i = this.m;
        if (i == 0) {
            int h = h();
            i = i(h, 0, h);
            if (i == 0) {
                i = 1;
            }
            this.m = i;
        }
        return i;
    }

    protected abstract int i(int i, int i2, int i3);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new np3(this);
    }

    public abstract bq3 k(int i, int i2);

    protected abstract String l(Charset charset);

    abstract void m(mp3 mp3Var);

    public abstract boolean o();

    protected final int r() {
        return this.m;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(h()), h() <= 50 ? et3.a(this) : et3.a(k(0, 47)).concat("..."));
    }

    public final String u(Charset charset) {
        return h() == 0 ? "" : l(charset);
    }
}
