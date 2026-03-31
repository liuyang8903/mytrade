package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.f0;
import defpackage.la0;
import defpackage.lb3;
import defpackage.sb3;
import defpackage.w81;
import defpackage.xb3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class n extends lb3 {
    private static final f0.c i = new a();
    private final boolean e;
    private final HashMap b = new HashMap();
    private final HashMap c = new HashMap();
    private final HashMap d = new HashMap();
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements f0.c {
        a() {
        }

        @Override // androidx.lifecycle.f0.c
        public lb3 a(Class cls) {
            return new n(true);
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ lb3 b(Class cls, la0 la0Var) {
            return sb3.c(this, cls, la0Var);
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ lb3 c(w81 w81Var, la0 la0Var) {
            return sb3.a(this, w81Var, la0Var);
        }
    }

    n(boolean z) {
        this.e = z;
    }

    private void j(String str, boolean z) {
        n nVar = (n) this.c.get(str);
        if (nVar != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(nVar.c.keySet());
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    nVar.i((String) obj, true);
                }
            }
            nVar.f();
            this.c.remove(str);
        }
        xb3 xb3Var = (xb3) this.d.get(str);
        if (xb3Var != null) {
            xb3Var.a();
            this.d.remove(str);
        }
    }

    static n m(xb3 xb3Var) {
        return (n) new f0(xb3Var, i).b(n.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.b.equals(nVar.b) && this.c.equals(nVar.c) && this.d.equals(nVar.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.lb3
    protected void f() {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    void g(Fragment fragment) {
        if (this.h) {
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.containsKey(fragment.r)) {
                return;
            }
            this.b.put(fragment.r, fragment);
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void h(Fragment fragment, boolean z) {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        j(fragment.r, z);
    }

    public int hashCode() {
        return (((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    void i(String str, boolean z) {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        j(str, z);
    }

    Fragment k(String str) {
        return (Fragment) this.b.get(str);
    }

    n l(Fragment fragment) {
        n nVar = (n) this.c.get(fragment.r);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(this.e);
        this.c.put(fragment.r, nVar2);
        return nVar2;
    }

    Collection n() {
        return new ArrayList(this.b.values());
    }

    xb3 o(Fragment fragment) {
        xb3 xb3Var = (xb3) this.d.get(fragment.r);
        if (xb3Var != null) {
            return xb3Var;
        }
        xb3 xb3Var2 = new xb3();
        this.d.put(fragment.r, xb3Var2);
        return xb3Var2;
    }

    boolean p() {
        return this.f;
    }

    void q(Fragment fragment) {
        if (this.h) {
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(fragment.r) == null || !FragmentManager.J0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void r(boolean z) {
        this.h = z;
    }

    boolean s(Fragment fragment) {
        if (this.b.containsKey(fragment.r)) {
            return this.e ? this.f : !this.g;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
