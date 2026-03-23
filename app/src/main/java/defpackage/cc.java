package defpackage;

import defpackage.b52;
import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class cc implements n70, o80, Serializable {
    private final n70 m;

    public cc(n70 n70Var) {
        this.m = n70Var;
    }

    @Override // defpackage.o80
    public o80 h() {
        n70 n70Var = this.m;
        if (n70Var instanceof o80) {
            return (o80) n70Var;
        }
        return null;
    }

    @Override // defpackage.n70
    public final void i(Object obj) {
        Object x;
        n70 n70Var = this;
        while (true) {
            la0.b(n70Var);
            cc ccVar = (cc) n70Var;
            n70 n70Var2 = ccVar.m;
            v11.b(n70Var2);
            try {
                x = ccVar.x(obj);
            } catch (Throwable th) {
                b52.a aVar = b52.m;
                obj = b52.a(g52.a(th));
            }
            if (x == w11.c()) {
                return;
            }
            obj = b52.a(x);
            ccVar.y();
            if (!(n70Var2 instanceof cc)) {
                n70Var2.i(obj);
                return;
            }
            n70Var = n70Var2;
        }
    }

    public n70 s(Object obj, n70 n70Var) {
        v11.e(n70Var, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final n70 t() {
        return this.m;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object v = v();
        if (v == null) {
            v = getClass().getName();
        }
        sb.append(v);
        return sb.toString();
    }

    public StackTraceElement v() {
        return ka0.d(this);
    }

    protected abstract Object x(Object obj);

    protected void y() {
    }
}
