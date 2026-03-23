package defpackage;

import androidx.lifecycle.f0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ak1 extends tx2 implements rl1 {
    public static final a o = new a(null);
    private final Map n = new LinkedHashMap();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final ak1 a(fy2 fy2Var) {
            f0.c cVar;
            v11.e(fy2Var, "viewModelStore");
            f0.b bVar = f0.b;
            cVar = ck1.a;
            return (ak1) f0.b.c(bVar, fy2Var, cVar, null, 4, null).a(s32.b(ak1.class));
        }

        private a() {
        }
    }

    @Override // defpackage.rl1
    public fy2 a(String str) {
        v11.e(str, "backStackEntryId");
        fy2 fy2Var = (fy2) this.n.get(str);
        if (fy2Var != null) {
            return fy2Var;
        }
        fy2 fy2Var2 = new fy2();
        this.n.put(str, fy2Var2);
        return fy2Var2;
    }

    @Override // defpackage.tx2
    protected void l() {
        Iterator it = this.n.values().iterator();
        while (it.hasNext()) {
            ((fy2) it.next()).a();
        }
        this.n.clear();
    }

    public final void m(String str) {
        v11.e(str, "backStackEntryId");
        fy2 fy2Var = (fy2) this.n.remove(str);
        if (fy2Var != null) {
            fy2Var.a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(yt2.a(lt2.a(mw2.a(this)), 16));
        sb.append("} ViewModelStores (");
        Iterator it = this.n.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }
}
