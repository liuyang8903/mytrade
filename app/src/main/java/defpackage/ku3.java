package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ku3 {
    final Map a = new HashMap();
    final yv3 b = new yv3();

    public ku3() {
        b(new fu3());
        b(new mu3());
        b(new pu3());
        b(new iv3());
        b(new uv3());
        b(new wv3());
        b(new aw3());
    }

    public final rt3 a(v14 v14Var, rt3 rt3Var) {
        i34.c(v14Var);
        if (!(rt3Var instanceof tt3)) {
            return rt3Var;
        }
        tt3 tt3Var = (tt3) rt3Var;
        ArrayList b = tt3Var.b();
        String a = tt3Var.a();
        return (this.a.containsKey(a) ? (hu3) this.a.get(a) : this.b).a(a, v14Var, b);
    }

    final void b(hu3 hu3Var) {
        Iterator it = hu3Var.a.iterator();
        while (it.hasNext()) {
            this.a.put(((cw3) it.next()).e().toString(), hu3Var);
        }
    }
}
