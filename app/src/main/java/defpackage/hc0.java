package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hc0 implements my1 {
    private my1 a;

    public static void a(my1 my1Var, my1 my1Var2) {
        b((hc0) my1Var, my1Var2);
    }

    private static void b(hc0 hc0Var, my1 my1Var) {
        nw1.b(my1Var);
        if (hc0Var.a != null) {
            throw new IllegalStateException();
        }
        hc0Var.a = my1Var;
    }

    @Override // defpackage.ny1
    public Object get() {
        my1 my1Var = this.a;
        if (my1Var != null) {
            return my1Var.get();
        }
        throw new IllegalStateException();
    }
}
