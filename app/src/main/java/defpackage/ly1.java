package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class ly1 implements ww2 {
    private boolean a = false;
    private boolean b = false;
    private yl0 c;
    private final iy1 d;

    ly1(iy1 iy1Var) {
        this.d = iy1Var;
    }

    private void a() {
        if (this.a) {
            throw new hi0("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    @Override // defpackage.ww2
    public ww2 b(String str) {
        a();
        this.d.g(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.ww2
    public ww2 c(boolean z) {
        a();
        this.d.l(this.c, z, this.b);
        return this;
    }

    void d(yl0 yl0Var, boolean z) {
        this.a = false;
        this.c = yl0Var;
        this.b = z;
    }
}
