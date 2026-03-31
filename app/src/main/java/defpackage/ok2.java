package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ok2 extends g implements z90 {
    public final s80 p;

    public ok2(f90 f90Var, s80 s80Var) {
        super(f90Var, true, true);
        this.p = s80Var;
    }

    @Override // defpackage.e81
    protected void F(Object obj) {
        yf0.b(l61.c(this.p), h40.a(obj, this.p));
    }

    @Override // defpackage.g
    protected void V0(Object obj) {
        s80 s80Var = this.p;
        s80Var.resumeWith(h40.a(obj, s80Var));
    }

    @Override // defpackage.z90
    public final z90 getCallerFrame() {
        s80 s80Var = this.p;
        if (s80Var instanceof z90) {
            return (z90) s80Var;
        }
        return null;
    }

    @Override // defpackage.e81
    protected final boolean u0() {
        return true;
    }
}
