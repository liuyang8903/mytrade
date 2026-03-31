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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ru0 {
    public static final ru0 a = new ru0();
    private static c b = c.d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        public static final a c = new a(null);
        public static final c d = new c(uo2.d(), null, lh1.h());
        private final Set a;
        private final Map b;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            public /* synthetic */ a(qc0 qc0Var) {
                this();
            }

            private a() {
            }
        }

        public c(Set set, b bVar, Map map) {
            k61.e(set, "flags");
            k61.e(map, "allowedViolations");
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

    private ru0() {
    }

    private final c b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.y0()) {
                FragmentManager c0 = fragment.c0();
                k61.d(c0, "declaringFragment.parentFragmentManager");
                if (c0.C0() != null) {
                    c C0 = c0.C0();
                    k61.b(C0);
                    return C0;
                }
            }
            fragment = fragment.b0();
        }
        return b;
    }

    private final void c(c cVar, final hd3 hd3Var) {
        Fragment a2 = hd3Var.a();
        final String name = a2.getClass().getName();
        if (cVar.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, hd3Var);
        }
        cVar.b();
        if (cVar.a().contains(a.PENALTY_DEATH)) {
            k(a2, new Runnable() { // from class: qu0
                @Override // java.lang.Runnable
                public final void run() {
                    ru0.d(name, hd3Var);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, hd3 hd3Var) {
        k61.e(hd3Var, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, hd3Var);
        throw hd3Var;
    }

    private final void e(hd3 hd3Var) {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + hd3Var.a().getClass().getName(), hd3Var);
        }
    }

    public static final void f(Fragment fragment, String str) {
        k61.e(fragment, "fragment");
        k61.e(str, "previousFragmentId");
        nu0 nu0Var = new nu0(fragment, str);
        ru0 ru0Var = a;
        ru0Var.e(nu0Var);
        c b2 = ru0Var.b(fragment);
        if (b2.a().contains(a.DETECT_FRAGMENT_REUSE) && ru0Var.l(b2, fragment.getClass(), nu0Var.getClass())) {
            ru0Var.c(b2, nu0Var);
        }
    }

    public static final void g(Fragment fragment, ViewGroup viewGroup) {
        k61.e(fragment, "fragment");
        su0 su0Var = new su0(fragment, viewGroup);
        ru0 ru0Var = a;
        ru0Var.e(su0Var);
        c b2 = ru0Var.b(fragment);
        if (b2.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && ru0Var.l(b2, fragment.getClass(), su0Var.getClass())) {
            ru0Var.c(b2, su0Var);
        }
    }

    public static final void h(Fragment fragment) {
        k61.e(fragment, "fragment");
        kx0 kx0Var = new kx0(fragment);
        ru0 ru0Var = a;
        ru0Var.e(kx0Var);
        c b2 = ru0Var.b(fragment);
        if (b2.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && ru0Var.l(b2, fragment.getClass(), kx0Var.getClass())) {
            ru0Var.c(b2, kx0Var);
        }
    }

    public static final void i(Fragment fragment, ViewGroup viewGroup) {
        k61.e(fragment, "fragment");
        k61.e(viewGroup, "container");
        ll3 ll3Var = new ll3(fragment, viewGroup);
        ru0 ru0Var = a;
        ru0Var.e(ll3Var);
        c b2 = ru0Var.b(fragment);
        if (b2.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && ru0Var.l(b2, fragment.getClass(), ll3Var.getClass())) {
            ru0Var.c(b2, ll3Var);
        }
    }

    public static final void j(Fragment fragment, Fragment fragment2, int i) {
        k61.e(fragment, "fragment");
        k61.e(fragment2, "expectedParentFragment");
        ml3 ml3Var = new ml3(fragment, fragment2, i);
        ru0 ru0Var = a;
        ru0Var.e(ml3Var);
        c b2 = ru0Var.b(fragment);
        if (b2.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && ru0Var.l(b2, fragment.getClass(), ml3Var.getClass())) {
            ru0Var.c(b2, ml3Var);
        }
    }

    private final void k(Fragment fragment, Runnable runnable) {
        if (!fragment.y0()) {
            runnable.run();
            return;
        }
        Handler i = fragment.c0().w0().i();
        k61.d(i, "fragment.parentFragmentManager.host.handler");
        if (k61.a(i.getLooper(), Looper.myLooper())) {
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
        if (k61.a(cls2.getSuperclass(), hd3.class) || !j20.Q(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
