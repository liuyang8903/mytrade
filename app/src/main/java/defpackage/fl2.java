package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class fl2 implements t51, Serializable {
    private jr0 m;
    private volatile Object n;
    private final Object o;

    public fl2(jr0 jr0Var, Object obj) {
        v11.e(jr0Var, "initializer");
        this.m = jr0Var;
        this.n = tt2.a;
        this.o = obj == null ? this : obj;
    }

    @Override // defpackage.t51
    public boolean a() {
        return this.n != tt2.a;
    }

    @Override // defpackage.t51
    public Object getValue() {
        Object obj;
        Object obj2 = this.n;
        tt2 tt2Var = tt2.a;
        if (obj2 != tt2Var) {
            return obj2;
        }
        synchronized (this.o) {
            obj = this.n;
            if (obj == tt2Var) {
                jr0 jr0Var = this.m;
                v11.b(jr0Var);
                obj = jr0Var.b();
                this.n = obj;
                this.m = null;
            }
        }
        return obj;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ fl2(jr0 jr0Var, Object obj, int i, sa0 sa0Var) {
        this(jr0Var, (i & 2) != 0 ? null : obj);
    }
}
