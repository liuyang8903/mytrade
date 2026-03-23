package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gb0 extends d92 {
    public static final gb0 u = new gb0();

    private gb0() {
        super(nn2.c, nn2.d, nn2.e, nn2.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.c80
    public String toString() {
        return "Dispatchers.Default";
    }
}
