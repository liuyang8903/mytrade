package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class vt3 extends pt3 {
    private final bu3 o;

    vt3(bu3 bu3Var, int i) {
        super(bu3Var.size(), i);
        this.o = bu3Var;
    }

    @Override // defpackage.pt3
    protected final Object c(int i) {
        return this.o.get(i);
    }
}
