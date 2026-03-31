package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class w72 implements oa3 {
    private boolean a = false;
    private boolean b = false;
    private uo0 c;
    private final t72 d;

    w72(t72 t72Var) {
        this.d = t72Var;
    }

    private void a() {
        if (this.a) {
            throw new uk0("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    @Override // defpackage.oa3
    public oa3 b(String str) {
        a();
        this.d.g(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.oa3
    public oa3 c(boolean z) {
        a();
        this.d.l(this.c, z, this.b);
        return this;
    }

    void d(uo0 uo0Var, boolean z) {
        this.a = false;
        this.c = uo0Var;
        this.b = z;
    }
}
