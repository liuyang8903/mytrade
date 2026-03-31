package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class z71 extends sd1 implements og0, s21 {
    public e81 p;

    @Override // defpackage.s21
    public boolean b() {
        return true;
    }

    @Override // defpackage.s21
    public zv1 c() {
        return null;
    }

    @Override // defpackage.og0
    public void f() {
        v().J0(this);
    }

    @Override // defpackage.sd1
    public String toString() {
        return kc0.a(this) + '@' + kc0.b(this) + "[job@" + kc0.b(v()) + ']';
    }

    public final e81 v() {
        e81 e81Var = this.p;
        if (e81Var != null) {
            return e81Var;
        }
        k61.r("job");
        return null;
    }

    public abstract boolean w();

    public abstract void x(Throwable th);

    public final void y(e81 e81Var) {
        this.p = e81Var;
    }
}
