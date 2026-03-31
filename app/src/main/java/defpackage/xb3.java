package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xb3 {
    private final Map a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((lb3) it.next()).d();
        }
        this.a.clear();
    }

    public final lb3 b(String str) {
        k61.e(str, "key");
        return (lb3) this.a.get(str);
    }

    public final Set c() {
        return new HashSet(this.a.keySet());
    }

    public final void d(String str, lb3 lb3Var) {
        k61.e(str, "key");
        k61.e(lb3Var, "viewModel");
        lb3 lb3Var2 = (lb3) this.a.put(str, lb3Var);
        if (lb3Var2 != null) {
            lb3Var2.d();
        }
    }
}
