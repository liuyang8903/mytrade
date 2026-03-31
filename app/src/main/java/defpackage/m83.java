package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class m83 implements ra1, Serializable {
    private lv0 m;
    private Object n;

    public m83(lv0 lv0Var) {
        k61.e(lv0Var, "initializer");
        this.m = lv0Var;
        this.n = b73.a;
    }

    @Override // defpackage.ra1
    public boolean a() {
        return this.n != b73.a;
    }

    @Override // defpackage.ra1
    public Object getValue() {
        if (this.n == b73.a) {
            lv0 lv0Var = this.m;
            k61.b(lv0Var);
            this.n = lv0Var.invoke();
            this.m = null;
        }
        return this.n;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
