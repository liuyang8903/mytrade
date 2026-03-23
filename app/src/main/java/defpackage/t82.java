package defpackage;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.p82;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t82 {
    private static final a i = new a(null);
    private final u82 a;
    private final jr0 b;
    private final hl2 c;
    private final Map d;
    private boolean e;
    private Bundle f;
    private boolean g;
    private boolean h;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public t82(u82 u82Var, jr0 jr0Var) {
        v11.e(u82Var, "owner");
        v11.e(jr0Var, "onAttach");
        this.a = u82Var;
        this.b = jr0Var;
        this.c = new hl2();
        this.d = new LinkedHashMap();
        this.h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(t82 t82Var, p61 p61Var, i.a aVar) {
        v11.e(p61Var, "<unused var>");
        v11.e(aVar, "event");
        if (aVar == i.a.ON_START) {
            t82Var.h = true;
        } else if (aVar == i.a.ON_STOP) {
            t82Var.h = false;
        }
    }

    public final Bundle c(String str) {
        v11.e(str, "key");
        if (!this.g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f;
        if (bundle == null) {
            return null;
        }
        Bundle a2 = l82.a(bundle);
        Bundle o = l82.b(a2, str) ? l82.o(a2, str) : null;
        w82.s(w82.a(bundle), str);
        if (l82.v(l82.a(bundle))) {
            this.f = null;
        }
        return o;
    }

    public final p82.b d(String str) {
        p82.b bVar;
        v11.e(str, "key");
        synchronized (this.c) {
            Iterator it = this.d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                p82.b bVar2 = (p82.b) entry.getValue();
                if (v11.a(str2, str)) {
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
        if (this.a.E().b() != i.b.n) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.b.b();
        this.a.E().a(new l() { // from class: s82
            @Override // androidx.lifecycle.l
            public final void b(p61 p61Var, i.a aVar) {
                t82.g(t82.this, p61Var, aVar);
            }
        });
        this.e = true;
    }

    public final void h(Bundle bundle) {
        if (!this.e) {
            f();
        }
        if (this.a.E().b().b(i.b.p)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.a.E().b()).toString());
        }
        if (this.g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundle2 = null;
        if (bundle != null) {
            Bundle a2 = l82.a(bundle);
            if (l82.b(a2, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundle2 = l82.o(a2, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f = bundle2;
        this.g = true;
    }

    public final void i(Bundle bundle) {
        it1[] it1VarArr;
        v11.e(bundle, "outBundle");
        Map h = dc1.h();
        if (h.isEmpty()) {
            it1VarArr = new it1[0];
        } else {
            ArrayList arrayList = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList.add(ms2.a((String) entry.getKey(), entry.getValue()));
            }
            it1VarArr = (it1[]) arrayList.toArray(new it1[0]);
        }
        Bundle a2 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        Bundle a3 = w82.a(a2);
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            w82.b(a3, bundle2);
        }
        synchronized (this.c) {
            try {
                for (Map.Entry entry2 : this.d.entrySet()) {
                    w82.n(a3, (String) entry2.getKey(), ((p82.b) entry2.getValue()).a());
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (l82.v(l82.a(a2))) {
            return;
        }
        w82.n(w82.a(bundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", a2);
    }

    public final void j(String str, p82.b bVar) {
        v11.e(str, "key");
        v11.e(bVar, "provider");
        synchronized (this.c) {
            if (this.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.d.put(str, bVar);
            qu2 qu2Var = qu2.a;
        }
    }
}
