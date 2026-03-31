package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class e64 implements Iterable, Serializable {
    public static final e64 n = new b64(l74.d);
    private static final Comparator o;
    private static final d64 p;
    private int m = 0;

    static {
        int i = m54.a;
        p = new d64(null);
        o = new r54();
    }

    e64() {
    }

    static int o(int i, int i2, int i3) {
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

    public static e64 r(byte[] bArr, int i, int i2) {
        o(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new b64(bArr2);
    }

    public static e64 s(String str) {
        return new b64(str.getBytes(l74.b));
    }

    public abstract byte a(int i);

    abstract byte d(int i);

    public abstract boolean equals(Object obj);

    public abstract int f();

    protected abstract int h(int i, int i2, int i3);

    public final int hashCode() {
        int i = this.m;
        if (i == 0) {
            int f = f();
            i = h(f, 0, f);
            if (i == 0) {
                i = 1;
            }
            this.m = i;
        }
        return i;
    }

    public abstract e64 i(int i, int i2);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new q54(this);
    }

    protected abstract String k(Charset charset);

    abstract void m(p54 p54Var);

    public abstract boolean n();

    protected final int p() {
        return this.m;
    }

    public final String t(Charset charset) {
        return f() == 0 ? "" : k(charset);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(f()), f() <= 50 ? h94.a(this) : h94.a(i(0, 47)).concat("..."));
    }
}
