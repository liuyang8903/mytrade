package defpackage;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.fj2;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cd2 implements l {
    public static final a n = new a(null);
    private final kj2 m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements fj2.b {
        private final Set a;

        public b(fj2 fj2Var) {
            k61.e(fj2Var, "registry");
            this.a = new LinkedHashSet();
            fj2Var.c("androidx.savedstate.Restarter", this);
        }

        @Override // fj2.b
        public Bundle a() {
            i12[] i12VarArr;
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
            Bundle a = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
            mj2.r(mj2.a(a), "classes_to_restore", j20.v0(this.a));
            return a;
        }

        public final void b(String str) {
            k61.e(str, "className");
            this.a.add(str);
        }
    }

    public cd2(kj2 kj2Var) {
        k61.e(kj2Var, "owner");
        this.m = kj2Var;
    }

    private final void a(String str) {
        try {
            Class<? extends U> asSubclass = Class.forName(str, false, cd2.class.getClassLoader()).asSubclass(fj2.a.class);
            k61.b(asSubclass);
            try {
                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object newInstance = declaredConstructor.newInstance(null);
                    k61.b(newInstance);
                    ((fj2.a) newInstance).a(this.m);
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
    public void b(ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "source");
        k61.e(aVar, "event");
        if (aVar != i.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        ob1Var.G().d(this);
        Bundle a2 = this.m.u().a("androidx.savedstate.Restarter");
        if (a2 == null) {
            return;
        }
        List u = bj2.u(bj2.a(a2), "classes_to_restore");
        if (u == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator it = u.iterator();
        while (it.hasNext()) {
            a((String) it.next());
        }
    }
}
