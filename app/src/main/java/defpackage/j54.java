package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class j54 implements o84 {
    @Override // defpackage.o84
    public final /* synthetic */ o84 b(byte[] bArr, q64 q64Var) {
        return m(bArr, 0, bArr.length, q64Var);
    }

    @Override // defpackage.o84
    public final /* synthetic */ o84 c(byte[] bArr) {
        return k(bArr, 0, bArr.length);
    }

    @Override // defpackage.o84
    public final /* bridge */ /* synthetic */ o84 e(p84 p84Var) {
        if (a().getClass().isInstance(p84Var)) {
            return i((k54) p84Var);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    protected abstract j54 i(k54 k54Var);

    public abstract j54 k(byte[] bArr, int i, int i2);

    public abstract j54 m(byte[] bArr, int i, int i2, q64 q64Var);
}
