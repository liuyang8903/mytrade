package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class yu2 implements t51, Serializable {
    private jr0 m;
    private Object n;

    public yu2(jr0 jr0Var) {
        v11.e(jr0Var, "initializer");
        this.m = jr0Var;
        this.n = tt2.a;
    }

    @Override // defpackage.t51
    public boolean a() {
        return this.n != tt2.a;
    }

    @Override // defpackage.t51
    public Object getValue() {
        if (this.n == tt2.a) {
            jr0 jr0Var = this.m;
            v11.b(jr0Var);
            this.n = jr0Var.b();
            this.m = null;
        }
        return this.n;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
