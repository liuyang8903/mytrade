package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface ci2 extends AutoCloseable {
    boolean F(int i);

    void I(int i, String str);

    String Q(int i);

    void a(int i, long j);

    @Override // java.lang.AutoCloseable
    void close();

    void d(int i, byte[] bArr);

    void f(int i);

    byte[] getBlob(int i);

    int getColumnCount();

    String getColumnName(int i);

    long getLong(int i);

    boolean isNull(int i);

    boolean k0();

    void reset();
}
