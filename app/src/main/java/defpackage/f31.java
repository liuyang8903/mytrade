package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class f31 extends h30 implements ke0, iy0 {
    public k31 p;

    public final k31 A() {
        k31 k31Var = this.p;
        if (k31Var != null) {
            return k31Var;
        }
        v11.r("job");
        return null;
    }

    public final void B(k31 k31Var) {
        this.p = k31Var;
    }

    @Override // defpackage.iy0
    public boolean a() {
        return true;
    }

    @Override // defpackage.iy0
    public co1 e() {
        return null;
    }

    @Override // defpackage.ke0
    public void h() {
        A().H0(this);
    }

    @Override // defpackage.q81
    public String toString() {
        return ma0.a(this) + '@' + ma0.b(this) + "[job@" + ma0.b(A()) + ']';
    }
}
