package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fy2 {
    private final Map a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((tx2) it.next()).i();
        }
        this.a.clear();
    }

    public final tx2 b(String str) {
        v11.e(str, "key");
        return (tx2) this.a.get(str);
    }

    public final Set c() {
        return new HashSet(this.a.keySet());
    }

    public final void d(String str, tx2 tx2Var) {
        v11.e(str, "key");
        v11.e(tx2Var, "viewModel");
        tx2 tx2Var2 = (tx2) this.a.put(str, tx2Var);
        if (tx2Var2 != null) {
            tx2Var2.i();
        }
    }
}
