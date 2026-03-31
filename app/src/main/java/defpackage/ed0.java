package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ed0 extends uj2 {
    public static final ed0 u = new ed0();

    private ed0() {
        super(qz2.c, qz2.d, qz2.e, qz2.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.m90
    public m90 q0(int i, String str) {
        tb1.a(i);
        return i >= qz2.c ? tb1.b(this, str) : super.q0(i, str);
    }

    @Override // defpackage.m90
    public String toString() {
        return "Dispatchers.Default";
    }
}
