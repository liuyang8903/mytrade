package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.f0;
import defpackage.ay2;
import defpackage.c41;
import defpackage.fy2;
import defpackage.tx2;
import defpackage.z80;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class n extends tx2 {
    private static final f0.c u = new a();
    private final boolean q;
    private final HashMap n = new HashMap();
    private final HashMap o = new HashMap();
    private final HashMap p = new HashMap();
    private boolean r = false;
    private boolean s = false;
    private boolean t = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements f0.c {
        a() {
        }

        @Override // androidx.lifecycle.f0.c
        public tx2 a(Class cls) {
            return new n(true);
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ tx2 b(Class cls, z80 z80Var) {
            return ay2.c(this, cls, z80Var);
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ tx2 c(c41 c41Var, z80 z80Var) {
            return ay2.a(this, c41Var, z80Var);
        }
    }

    n(boolean z) {
        this.q = z;
    }

    private void q(String str, boolean z) {
        n nVar = (n) this.o.get(str);
        if (nVar != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(nVar.o.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    nVar.p((String) obj, true);
                }
            }
            nVar.l();
            this.o.remove(str);
        }
        fy2 fy2Var = (fy2) this.p.get(str);
        if (fy2Var != null) {
            fy2Var.a();
            this.p.remove(str);
        }
    }

    static n t(fy2 fy2Var) {
        return (n) new f0(fy2Var, u).b(n.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.n.equals(nVar.n) && this.o.equals(nVar.o) && this.p.equals(nVar.p)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.n.hashCode() * 31) + this.o.hashCode()) * 31) + this.p.hashCode();
    }

    @Override // defpackage.tx2
    protected void l() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.r = true;
    }

    void m(Fragment fragment) {
        if (this.t) {
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.n.containsKey(fragment.r)) {
                return;
            }
            this.n.put(fragment.r, fragment);
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void o(Fragment fragment, boolean z) {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        q(fragment.r, z);
    }

    void p(String str, boolean z) {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        q(str, z);
    }

    Fragment r(String str) {
        return (Fragment) this.n.get(str);
    }

    n s(Fragment fragment) {
        n nVar = (n) this.o.get(fragment.r);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(this.q);
        this.o.put(fragment.r, nVar2);
        return nVar2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.n.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.o.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.p.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    Collection u() {
        return new ArrayList(this.n.values());
    }

    fy2 v(Fragment fragment) {
        fy2 fy2Var = (fy2) this.p.get(fragment.r);
        if (fy2Var != null) {
            return fy2Var;
        }
        fy2 fy2Var2 = new fy2();
        this.p.put(fragment.r, fy2Var2);
        return fy2Var2;
    }

    boolean w() {
        return this.r;
    }

    void x(Fragment fragment) {
        if (this.t) {
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.n.remove(fragment.r) == null || !FragmentManager.J0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void y(boolean z) {
        this.t = z;
    }

    boolean z(Fragment fragment) {
        if (this.n.containsKey(fragment.r)) {
            return this.q ? this.r : !this.s;
        }
        return true;
    }
}
