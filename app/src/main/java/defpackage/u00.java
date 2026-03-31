package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class u00 {
    private Object[] a;
    private int b;
    private int c;
    private int d;

    public u00(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.d = i - 1;
        this.a = new Object[i];
    }

    private final void b() {
        Object[] objArr = this.a;
        int length = objArr.length;
        int i = this.b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        Object[] objArr2 = new Object[i3];
        f8.j(objArr, objArr2, 0, i, length);
        f8.j(this.a, objArr2, i2, 0, this.b);
        this.a = objArr2;
        this.b = 0;
        this.c = length;
        this.d = i3 - 1;
    }

    public final void a(Object obj) {
        Object[] objArr = this.a;
        int i = this.c;
        objArr[i] = obj;
        int i2 = this.d & (i + 1);
        this.c = i2;
        if (i2 == this.b) {
            b();
        }
    }

    public final Object c(int i) {
        if (i < 0 || i >= f()) {
            g20 g20Var = g20.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object obj = this.a[this.d & (this.b + i)];
        k61.b(obj);
        return obj;
    }

    public final boolean d() {
        return this.b == this.c;
    }

    public final Object e() {
        int i = this.b;
        if (i == this.c) {
            g20 g20Var = g20.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object[] objArr = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.b = (i + 1) & this.d;
        return obj;
    }

    public final int f() {
        return (this.c - this.b) & this.d;
    }
}
