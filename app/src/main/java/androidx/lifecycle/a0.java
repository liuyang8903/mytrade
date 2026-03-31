package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import defpackage.aj2;
import defpackage.fj2;
import defpackage.k61;
import defpackage.kd2;
import defpackage.kj2;
import defpackage.la0;
import defpackage.lb3;
import defpackage.sb3;
import defpackage.w81;
import defpackage.yb3;
import defpackage.zi2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a0 {
    public static final la0.c a;
    public static final la0.c b;
    public static final la0.c c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements f0.c {
        a() {
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ lb3 a(Class cls) {
            return sb3.b(this, cls);
        }

        @Override // androidx.lifecycle.f0.c
        public /* synthetic */ lb3 b(Class cls, la0 la0Var) {
            return sb3.c(this, cls, la0Var);
        }

        @Override // androidx.lifecycle.f0.c
        public lb3 c(w81 w81Var, la0 la0Var) {
            k61.e(w81Var, "modelClass");
            k61.e(la0Var, "extras");
            return new aj2();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements la0.c {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements la0.c {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d implements la0.c {
    }

    static {
        la0.a aVar = la0.b;
        a = new b();
        b = new c();
        c = new d();
    }

    public static final x a(la0 la0Var) {
        k61.e(la0Var, "<this>");
        kj2 kj2Var = (kj2) la0Var.a(a);
        if (kj2Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        yb3 yb3Var = (yb3) la0Var.a(b);
        if (yb3Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) la0Var.a(c);
        String str = (String) la0Var.a(f0.c);
        if (str != null) {
            return b(kj2Var, yb3Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final x b(kj2 kj2Var, yb3 yb3Var, String str, Bundle bundle) {
        zi2 d2 = d(kj2Var);
        aj2 e = e(yb3Var);
        x xVar = (x) e.g().get(str);
        if (xVar != null) {
            return xVar;
        }
        x a2 = x.c.a(d2.c(str), bundle);
        e.g().put(str, a2);
        return a2;
    }

    public static final void c(kj2 kj2Var) {
        k61.e(kj2Var, "<this>");
        i.b b2 = kj2Var.G().b();
        if (b2 != i.b.n && b2 != i.b.o) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (kj2Var.u().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            zi2 zi2Var = new zi2(kj2Var.u(), (yb3) kj2Var);
            kj2Var.u().c("androidx.lifecycle.internal.SavedStateHandlesProvider", zi2Var);
            kj2Var.G().a(new y(zi2Var));
        }
    }

    public static final zi2 d(kj2 kj2Var) {
        k61.e(kj2Var, "<this>");
        fj2.b b2 = kj2Var.u().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        zi2 zi2Var = b2 instanceof zi2 ? (zi2) b2 : null;
        if (zi2Var != null) {
            return zi2Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final aj2 e(yb3 yb3Var) {
        k61.e(yb3Var, "<this>");
        return (aj2) f0.b.d(f0.b, yb3Var, new a(), null, 4, null).c("androidx.lifecycle.internal.SavedStateHandlesVM", kd2.b(aj2.class));
    }
}
