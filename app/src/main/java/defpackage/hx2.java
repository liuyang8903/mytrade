package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class hx2 implements ra1, Serializable {
    private lv0 m;
    private volatile Object n;
    private final Object o;

    public hx2(lv0 lv0Var, Object obj) {
        k61.e(lv0Var, "initializer");
        this.m = lv0Var;
        this.n = b73.a;
        this.o = obj == null ? this : obj;
    }

    @Override // defpackage.ra1
    public boolean a() {
        return this.n != b73.a;
    }

    @Override // defpackage.ra1
    public Object getValue() {
        Object obj;
        Object obj2 = this.n;
        b73 b73Var = b73.a;
        if (obj2 != b73Var) {
            return obj2;
        }
        synchronized (this.o) {
            obj = this.n;
            if (obj == b73Var) {
                lv0 lv0Var = this.m;
                k61.b(lv0Var);
                obj = lv0Var.invoke();
                this.n = obj;
                this.m = null;
            }
        }
        return obj;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ hx2(lv0 lv0Var, Object obj, int i, qc0 qc0Var) {
        this(lv0Var, (i & 2) != 0 ? null : obj);
    }
}
