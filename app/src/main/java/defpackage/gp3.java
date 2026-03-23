package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class gp3 implements ls3 {
    @Override // defpackage.ls3
    public final /* synthetic */ ls3 a(byte[] bArr, nq3 nq3Var) {
        return l(bArr, 0, bArr.length, nq3Var);
    }

    @Override // defpackage.ls3
    public final /* synthetic */ ls3 c(byte[] bArr) {
        return k(bArr, 0, bArr.length);
    }

    @Override // defpackage.ls3
    public final /* bridge */ /* synthetic */ ls3 e(ms3 ms3Var) {
        if (b().getClass().isInstance(ms3Var)) {
            return j((hp3) ms3Var);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    protected abstract gp3 j(hp3 hp3Var);

    public abstract gp3 k(byte[] bArr, int i, int i2);

    public abstract gp3 l(byte[] bArr, int i, int i2, nq3 nq3Var);
}
