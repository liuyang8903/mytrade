package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ip2 {
    public final z70 a;
    private final Object[] b;
    private final zo2[] c;
    private int d;

    public ip2(z70 z70Var, int i) {
        this.a = z70Var;
        this.b = new Object[i];
        this.c = new zo2[i];
    }

    public final void a(zo2 zo2Var, Object obj) {
        Object[] objArr = this.b;
        int i = this.d;
        objArr[i] = obj;
        zo2[] zo2VarArr = this.c;
        this.d = i + 1;
        v11.c(zo2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        zo2VarArr[i] = zo2Var;
    }

    public final void b(z70 z70Var) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            zo2 zo2Var = this.c[length];
            v11.b(zo2Var);
            zo2Var.V(z70Var, this.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
