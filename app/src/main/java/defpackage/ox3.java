package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ox3 extends sc3 {
    private final vp3 o;
    final Map p;

    public ox3(vp3 vp3Var) {
        super("require");
        this.p = new HashMap();
        this.o = vp3Var;
    }

    @Override // defpackage.sc3
    public final nd3 a(rl3 rl3Var, List list) {
        nd3 nd3Var;
        en3.h("require", 1, list);
        String f = rl3Var.b((nd3) list.get(0)).f();
        if (this.p.containsKey(f)) {
            return (nd3) this.p.get(f);
        }
        vp3 vp3Var = this.o;
        if (vp3Var.a.containsKey(f)) {
            try {
                nd3Var = (nd3) ((Callable) vp3Var.a.get(f)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(f)));
            }
        } else {
            nd3Var = nd3.e;
        }
        if (nd3Var instanceof sc3) {
            this.p.put(f, (sc3) nd3Var);
        }
        return nd3Var;
    }
}
