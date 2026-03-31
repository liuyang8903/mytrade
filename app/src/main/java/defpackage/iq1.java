package defpackage;

import androidx.lifecycle.f0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class iq1 extends lb3 implements zr1 {
    public static final a c = new a(null);
    private final Map b = new LinkedHashMap();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final iq1 a(xb3 xb3Var) {
            f0.c cVar;
            k61.e(xb3Var, "viewModelStore");
            f0.b bVar = f0.b;
            cVar = kq1.a;
            return (iq1) f0.b.c(bVar, xb3Var, cVar, null, 4, null).a(kd2.b(iq1.class));
        }

        private a() {
        }
    }

    @Override // defpackage.zr1
    public xb3 a(String str) {
        k61.e(str, "backStackEntryId");
        xb3 xb3Var = (xb3) this.b.get(str);
        if (xb3Var != null) {
            return xb3Var;
        }
        xb3 xb3Var2 = new xb3();
        this.b.put(str, xb3Var2);
        return xb3Var2;
    }

    @Override // defpackage.lb3
    protected void f() {
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            ((xb3) it.next()).a();
        }
        this.b.clear();
    }

    public final void g(String str) {
        k61.e(str, "backStackEntryId");
        xb3 xb3Var = (xb3) this.b.remove(str);
        if (xb3Var != null) {
            xb3Var.a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(g73.a(t63.d(ea3.a(this)), 16));
        sb.append("} ViewModelStores (");
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }
}
