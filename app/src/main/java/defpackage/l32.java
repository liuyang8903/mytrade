package defpackage;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.p82;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class l32 implements l {
    public static final a n = new a(null);
    private final u82 m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements p82.b {
        private final Set a;

        public b(p82 p82Var) {
            v11.e(p82Var, "registry");
            this.a = new LinkedHashSet();
            p82Var.c("androidx.savedstate.Restarter", this);
        }

        @Override // p82.b
        public Bundle a() {
            it1[] it1VarArr;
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
            Bundle a = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
            w82.r(w82.a(a), "classes_to_restore", j10.o0(this.a));
            return a;
        }

        public final void b(String str) {
            v11.e(str, "className");
            this.a.add(str);
        }
    }

    public l32(u82 u82Var) {
        v11.e(u82Var, "owner");
        this.m = u82Var;
    }

    private final void a(String str) {
        try {
            Class<? extends U> asSubclass = Class.forName(str, false, l32.class.getClassLoader()).asSubclass(p82.a.class);
            v11.b(asSubclass);
            try {
                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object newInstance = declaredConstructor.newInstance(null);
                    v11.b(newInstance);
                    ((p82.a) newInstance).a(this.m);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to instantiate " + str, e);
                }
            } catch (NoSuchMethodException e2) {
                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
            }
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("Class " + str + " wasn't found", e3);
        }
    }

    @Override // androidx.lifecycle.l
    public void b(p61 p61Var, i.a aVar) {
        v11.e(p61Var, "source");
        v11.e(aVar, "event");
        if (aVar != i.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        p61Var.E().d(this);
        Bundle a2 = this.m.u().a("androidx.savedstate.Restarter");
        if (a2 == null) {
            return;
        }
        List u = l82.u(l82.a(a2), "classes_to_restore");
        if (u == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator it = u.iterator();
        while (it.hasNext()) {
            a((String) it.next());
        }
    }
}
