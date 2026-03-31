package defpackage;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.fj2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jj2 {
    private static final a i = new a(null);
    private final kj2 a;
    private final lv0 b;
    private final jx2 c;
    private final Map d;
    private boolean e;
    private Bundle f;
    private boolean g;
    private boolean h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public jj2(kj2 kj2Var, lv0 lv0Var) {
        k61.e(kj2Var, "owner");
        k61.e(lv0Var, "onAttach");
        this.a = kj2Var;
        this.b = lv0Var;
        this.c = new jx2();
        this.d = new LinkedHashMap();
        this.h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(jj2 jj2Var, ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "<unused var>");
        k61.e(aVar, "event");
        if (aVar == i.a.ON_START) {
            jj2Var.h = true;
        } else if (aVar == i.a.ON_STOP) {
            jj2Var.h = false;
        }
    }

    public final Bundle c(String str) {
        k61.e(str, "key");
        if (!this.g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f;
        if (bundle == null) {
            return null;
        }
        Bundle a2 = bj2.a(bundle);
        Bundle o = bj2.b(a2, str) ? bj2.o(a2, str) : null;
        mj2.s(mj2.a(bundle), str);
        if (bj2.v(bj2.a(bundle))) {
            this.f = null;
        }
        return o;
    }

    public final fj2.b d(String str) {
        fj2.b bVar;
        k61.e(str, "key");
        synchronized (this.c) {
            Iterator it = this.d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                fj2.b bVar2 = (fj2.b) entry.getValue();
                if (k61.a(str2, str)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final boolean e() {
        return this.h;
    }

    public final void f() {
        if (this.a.G().b() != i.b.n) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.b.invoke();
        this.a.G().a(new l() { // from class: ij2
            @Override // androidx.lifecycle.l
            public final void b(ob1 ob1Var, i.a aVar) {
                jj2.g(jj2.this, ob1Var, aVar);
            }
        });
        this.e = true;
    }

    public final void h(Bundle bundle) {
        if (!this.e) {
            f();
        }
        if (this.a.G().b().e(i.b.p)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.a.G().b()).toString());
        }
        if (this.g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundle2 = null;
        if (bundle != null) {
            Bundle a2 = bj2.a(bundle);
            if (bj2.b(a2, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundle2 = bj2.o(a2, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f = bundle2;
        this.g = true;
    }

    public final void i(Bundle bundle) {
        i12[] i12VarArr;
        k61.e(bundle, "outBundle");
        Map h = lh1.h();
        if (h.isEmpty()) {
            i12VarArr = new i12[0];
        } else {
            ArrayList arrayList = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList.add(f53.a((String) entry.getKey(), entry.getValue()));
            }
            i12VarArr = (i12[]) arrayList.toArray(new i12[0]);
        }
        Bundle a2 = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        Bundle a3 = mj2.a(a2);
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            mj2.b(a3, bundle2);
        }
        synchronized (this.c) {
            try {
                for (Map.Entry entry2 : this.d.entrySet()) {
                    mj2.n(a3, (String) entry2.getKey(), ((fj2.b) entry2.getValue()).a());
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bj2.v(bj2.a(a2))) {
            return;
        }
        mj2.n(mj2.a(bundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", a2);
    }

    public final void j(String str, fj2.b bVar) {
        k61.e(str, "key");
        k61.e(bVar, "provider");
        synchronized (this.c) {
            if (this.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.d.put(str, bVar);
            b83 b83Var = b83.a;
        }
    }
}
