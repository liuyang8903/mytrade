package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ww1 extends f10 {
    private final fc2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww1(m41 m41Var) {
        super(m41Var, null);
        v11.e(m41Var, "primitiveSerializer");
        this.b = new vw1(m41Var.a());
    }

    @Override // defpackage.m41, defpackage.sc2
    public final fc2 a() {
        return this.b;
    }

    @Override // defpackage.sc2
    public final void c(ei0 ei0Var, Object obj) {
        v11.e(ei0Var, "encoder");
        int e = e(obj);
        fc2 fc2Var = this.b;
        m40 x = ei0Var.x(fc2Var, e);
        f(x, obj, e);
        x.i(fc2Var);
    }

    protected abstract void f(m40 m40Var, Object obj, int i);
}
