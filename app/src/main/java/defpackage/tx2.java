package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class tx2 {
    private final wx2 m = new wx2();

    public /* synthetic */ void f(Closeable closeable) {
        v11.e(closeable, "closeable");
        wx2 wx2Var = this.m;
        if (wx2Var != null) {
            wx2Var.d(closeable);
        }
    }

    public final void h(String str, AutoCloseable autoCloseable) {
        v11.e(str, "key");
        v11.e(autoCloseable, "closeable");
        wx2 wx2Var = this.m;
        if (wx2Var != null) {
            wx2Var.e(str, autoCloseable);
        }
    }

    public final void i() {
        wx2 wx2Var = this.m;
        if (wx2Var != null) {
            wx2Var.f();
        }
        l();
    }

    public final AutoCloseable k(String str) {
        v11.e(str, "key");
        wx2 wx2Var = this.m;
        if (wx2Var != null) {
            return wx2Var.h(str);
        }
        return null;
    }

    protected void l() {
    }
}
