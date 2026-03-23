package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class s92 extends g implements o80 {
    public final n70 p;

    public s92(z70 z70Var, n70 n70Var) {
        super(z70Var, true, true);
        this.p = n70Var;
    }

    @Override // defpackage.k31
    protected void F(Object obj) {
        vd0.c(w11.b(this.p), j30.a(obj, this.p), null, 2, null);
    }

    @Override // defpackage.g
    protected void T0(Object obj) {
        n70 n70Var = this.p;
        n70Var.i(j30.a(obj, n70Var));
    }

    @Override // defpackage.o80
    public final o80 h() {
        n70 n70Var = this.p;
        if (n70Var instanceof o80) {
            return (o80) n70Var;
        }
        return null;
    }

    @Override // defpackage.k31
    protected final boolean r0() {
        return true;
    }
}
