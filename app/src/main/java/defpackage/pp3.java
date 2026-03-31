package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class pp3 extends mp3 {
    private final rp3 o;

    pp3(rp3 rp3Var, int i) {
        super(rp3Var.size(), i);
        this.o = rp3Var;
    }

    @Override // defpackage.mp3
    protected final Object c(int i) {
        return this.o.get(i);
    }
}
