package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rd4 extends ws3 {
    private final y54 o;
    final Map p;

    public rd4(y54 y54Var) {
        super("require");
        this.p = new HashMap();
        this.o = y54Var;
    }

    @Override // defpackage.ws3
    public final rt3 b(v14 v14Var, List list) {
        rt3 rt3Var;
        i34.h("require", 1, list);
        String f = v14Var.b((rt3) list.get(0)).f();
        if (this.p.containsKey(f)) {
            return (rt3) this.p.get(f);
        }
        y54 y54Var = this.o;
        if (y54Var.a.containsKey(f)) {
            try {
                rt3Var = (rt3) ((Callable) y54Var.a.get(f)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(f)));
            }
        } else {
            rt3Var = rt3.e;
        }
        if (rt3Var instanceof ws3) {
            this.p.put(f, (ws3) rt3Var);
        }
        return rt3Var;
    }
}
