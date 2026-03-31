package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ni implements Iterable, Serializable {
    public static final ni n = new i(j61.d);
    private static final f o;
    private static final Comparator p;
    private int m = 0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends c {
        private int m = 0;
        private final int n;

        a() {
            this.n = ni.this.size();
        }

        @Override // ni.g
        public byte b() {
            int i = this.m;
            if (i >= this.n) {
                throw new NoSuchElementException();
            }
            this.m = i + 1;
            return ni.this.o(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.m < this.n;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ni niVar, ni niVar2) {
            g p = niVar.p();
            g p2 = niVar2.p();
            while (p.hasNext() && p2.hasNext()) {
                int compareTo = Integer.valueOf(ni.x(p.b())).compareTo(Integer.valueOf(ni.x(p2.b())));
                if (compareTo != 0) {
                    return compareTo;
                }
            }
            return Integer.valueOf(niVar.size()).compareTo(Integer.valueOf(niVar2.size()));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(b());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class d implements f {
        private d() {
        }

        @Override // ni.f
        public byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class e extends i {
        private final int r;
        private final int s;

        e(byte[] bArr, int i, int i2) {
            super(bArr);
            ni.h(i, i + i2, bArr.length);
            this.r = i;
            this.s = i2;
        }

        @Override // ni.i
        protected int F() {
            return this.r;
        }

        @Override // ni.i, defpackage.ni
        public byte d(int i) {
            ni.f(i, size());
            return this.q[this.r + i];
        }

        @Override // ni.i, defpackage.ni
        protected void n(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.q, F() + i, bArr, i2, i3);
        }

        @Override // ni.i, defpackage.ni
        byte o(int i) {
            return this.q[this.r + i];
        }

        @Override // ni.i, defpackage.ni
        public int size() {
            return this.s;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private interface f {
        byte[] a(byte[] bArr, int i, int i2);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface g extends Iterator {
        byte b();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static abstract class h extends ni {
        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.p();
        }

        private h() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class i extends h {
        protected final byte[] q;

        i(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.q = bArr;
        }

        @Override // defpackage.ni
        final void C(ki kiVar) {
            kiVar.a(this.q, F(), size());
        }

        final boolean D(ni niVar, int i, int i2) {
            if (i2 > niVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > niVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + niVar.size());
            }
            if (!(niVar instanceof i)) {
                return niVar.t(i, i3).equals(t(0, i2));
            }
            i iVar = (i) niVar;
            byte[] bArr = this.q;
            byte[] bArr2 = iVar.q;
            int F = F() + i2;
            int F2 = F();
            int F3 = iVar.F() + i;
            while (F2 < F) {
                if (bArr[F2] != bArr2[F3]) {
                    return false;
                }
                F2++;
                F3++;
            }
            return true;
        }

        protected int F() {
            return 0;
        }

        @Override // defpackage.ni
        public byte d(int i) {
            return this.q[i];
        }

        @Override // defpackage.ni
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ni) || size() != ((ni) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int s = s();
            int s2 = iVar.s();
            if (s == 0 || s2 == 0 || s == s2) {
                return D(iVar, 0, size());
            }
            return false;
        }

        @Override // defpackage.ni
        protected void n(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.q, i, bArr, i2, i3);
        }

        @Override // defpackage.ni
        byte o(int i) {
            return this.q[i];
        }

        @Override // defpackage.ni
        protected final int r(int i, int i2, int i3) {
            return j61.g(i, this.q, F() + i2, i3);
        }

        @Override // defpackage.ni
        public int size() {
            return this.q.length;
        }

        @Override // defpackage.ni
        public final ni t(int i, int i2) {
            int h = ni.h(i, i2, size());
            return h == 0 ? ni.n : new e(this.q, F() + i, h);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class j implements f {
        private j() {
        }

        @Override // ni.f
        public byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        o = p4.c() ? new j(aVar) : new d(aVar);
        p = new b();
    }

    ni() {
    }

    static ni B(byte[] bArr, int i2, int i3) {
        return new e(bArr, i2, i3);
    }

    static void f(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i2);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i2 + ", " + i3);
        }
    }

    static int h(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i2 + " < 0");
        }
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i2 + ", " + i3);
        }
        throw new IndexOutOfBoundsException("End index: " + i3 + " >= " + i4);
    }

    public static ni i(byte[] bArr) {
        return k(bArr, 0, bArr.length);
    }

    public static ni k(byte[] bArr, int i2, int i3) {
        h(i2, i2 + i3, bArr.length);
        return new i(o.a(bArr, i2, i3));
    }

    public static ni m(String str) {
        return new i(str.getBytes(j61.b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int x(byte b2) {
        return b2 & 255;
    }

    private String y() {
        if (size() <= 50) {
            return d03.a(this);
        }
        return d03.a(t(0, 47)) + "...";
    }

    static ni z(byte[] bArr) {
        return new i(bArr);
    }

    abstract void C(ki kiVar);

    public abstract byte d(int i2);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i2 = this.m;
        if (i2 == 0) {
            int size = size();
            i2 = r(size, 0, size);
            if (i2 == 0) {
                i2 = 1;
            }
            this.m = i2;
        }
        return i2;
    }

    protected abstract void n(byte[] bArr, int i2, int i3, int i4);

    abstract byte o(int i2);

    public g p() {
        return new a();
    }

    protected abstract int r(int i2, int i3, int i4);

    protected final int s() {
        return this.m;
    }

    public abstract int size();

    public abstract ni t(int i2, int i3);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), y());
    }

    public final byte[] w() {
        int size = size();
        if (size == 0) {
            return j61.d;
        }
        byte[] bArr = new byte[size];
        n(bArr, 0, 0, size);
        return bArr;
    }
}
