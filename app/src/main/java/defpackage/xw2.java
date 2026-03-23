package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class xw2 implements Runnable {
    private Object m;
    private sx0 n;

    public xw2 a(sx0 sx0Var) {
        this.n = sx0Var;
        return this;
    }

    public xw2 b(Object obj) {
        this.m = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        sx0 sx0Var = this.n;
        if (sx0Var != null) {
            sx0Var.a(this.m);
        }
    }
}
