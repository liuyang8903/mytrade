package defpackage;

import defpackage.z70;
import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class sh0 implements z70, Serializable {
    public static final sh0 m = new sh0();

    private sh0() {
    }

    @Override // defpackage.z70
    public z70 N(z70 z70Var) {
        v11.e(z70Var, "context");
        return z70Var;
    }

    @Override // defpackage.z70
    public z70.b b(z70.c cVar) {
        v11.e(cVar, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // defpackage.z70
    public Object s(Object obj, zr0 zr0Var) {
        v11.e(zr0Var, "operation");
        return obj;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // defpackage.z70
    public z70 v(z70.c cVar) {
        v11.e(cVar, "key");
        return this;
    }
}
