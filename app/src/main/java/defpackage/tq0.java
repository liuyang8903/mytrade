package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tq0 {
    public static final tq0 a = new tq0();
    private static c b = c.d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c {
        public static final a c = new a(null);
        public static final c d = new c(sd2.d(), null, dc1.h());
        private final Set a;
        private final Map b;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a {
            public /* synthetic */ a(sa0 sa0Var) {
                this();
            }

            private a() {
            }
        }

        public c(Set set, b bVar, Map map) {
            v11.e(set, "flags");
            v11.e(map, "allowedViolations");
            this.a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.b = linkedHashMap;
        }

        public final Set a() {
            return this.a;
        }

        public final b b() {
            return null;
        }

        public final Map c() {
            return this.b;
        }
    }

    private tq0() {
    }

    private final c b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.y0()) {
                FragmentManager c0 = fragment.c0();
                v11.d(c0, "declaringFragment.parentFragmentManager");
                if (c0.C0() != null) {
                    c C0 = c0.C0();
                    v11.b(C0);
                    return C0;
                }
            }
            fragment = fragment.b0();
        }
        return b;
    }

    private final void c(c cVar, final mz2 mz2Var) {
        Fragment a2 = mz2Var.a();
        final String name = a2.getClass().getName();
        if (cVar.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, mz2Var);
        }
        cVar.b();
        if (cVar.a().contains(a.PENALTY_DEATH)) {
            k(a2, new Runnable() { // from class: sq0
                @Override // java.lang.Runnable
                public final void run() {
                    tq0.d(name, mz2Var);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, mz2 mz2Var) {
        v11.e(mz2Var, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, mz2Var);
        throw mz2Var;
    }

    private final void e(mz2 mz2Var) {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + mz2Var.a().getClass().getName(), mz2Var);
        }
    }

    public static final void f(Fragment fragment, String str) {
        v11.e(fragment, "fragment");
        v11.e(str, "previousFragmentId");
        pq0 pq0Var = new pq0(fragment, str);
        tq0 tq0Var = a;
        tq0Var.e(pq0Var);
        c b2 = tq0Var.b(fragment);
        if (b2.a().contains(a.DETECT_FRAGMENT_REUSE) && tq0Var.l(b2, fragment.getClass(), pq0Var.getClass())) {
            tq0Var.c(b2, pq0Var);
        }
    }

    public static final void g(Fragment fragment, ViewGroup viewGroup) {
        v11.e(fragment, "fragment");
        uq0 uq0Var = new uq0(fragment, viewGroup);
        tq0 tq0Var = a;
        tq0Var.e(uq0Var);
        c b2 = tq0Var.b(fragment);
        if (b2.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && tq0Var.l(b2, fragment.getClass(), uq0Var.getClass())) {
            tq0Var.c(b2, uq0Var);
        }
    }

    public static final void h(Fragment fragment) {
        v11.e(fragment, "fragment");
        gt0 gt0Var = new gt0(fragment);
        tq0 tq0Var = a;
        tq0Var.e(gt0Var);
        c b2 = tq0Var.b(fragment);
        if (b2.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && tq0Var.l(b2, fragment.getClass(), gt0Var.getClass())) {
            tq0Var.c(b2, gt0Var);
        }
    }

    public static final void i(Fragment fragment, ViewGroup viewGroup) {
        v11.e(fragment, "fragment");
        v11.e(viewGroup, "container");
        h53 h53Var = new h53(fragment, viewGroup);
        tq0 tq0Var = a;
        tq0Var.e(h53Var);
        c b2 = tq0Var.b(fragment);
        if (b2.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && tq0Var.l(b2, fragment.getClass(), h53Var.getClass())) {
            tq0Var.c(b2, h53Var);
        }
    }

    public static final void j(Fragment fragment, Fragment fragment2, int i) {
        v11.e(fragment, "fragment");
        v11.e(fragment2, "expectedParentFragment");
        i53 i53Var = new i53(fragment, fragment2, i);
        tq0 tq0Var = a;
        tq0Var.e(i53Var);
        c b2 = tq0Var.b(fragment);
        if (b2.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && tq0Var.l(b2, fragment.getClass(), i53Var.getClass())) {
            tq0Var.c(b2, i53Var);
        }
    }

    private final void k(Fragment fragment, Runnable runnable) {
        if (!fragment.y0()) {
            runnable.run();
            return;
        }
        Handler i = fragment.c0().w0().i();
        v11.d(i, "fragment.parentFragmentManager.host.handler");
        if (v11.a(i.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            i.post(runnable);
        }
    }

    private final boolean l(c cVar, Class cls, Class cls2) {
        Set set = (Set) cVar.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (v11.a(cls2.getSuperclass(), mz2.class) || !j10.M(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
