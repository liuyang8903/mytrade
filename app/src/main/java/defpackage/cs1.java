package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cs1 {
    public static final cs1 a = new cs1();

    private cs1() {
    }

    public static final qp1 c(View view) {
        k61.e(view, "view");
        qp1 d = a.d(view);
        if (d != null) {
            return d;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    private final qp1 d(View view) {
        return (qp1) xm2.n(xm2.u(xm2.f(view, new nv0() { // from class: as1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                View e;
                e = cs1.e((View) obj);
                return e;
            }
        }), new nv0() { // from class: bs1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                qp1 f;
                f = cs1.f((View) obj);
                return f;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View e(View view) {
        k61.e(view, "it");
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qp1 f(View view) {
        k61.e(view, "it");
        return a.g(view);
    }

    private final qp1 g(View view) {
        Object tag = view.getTag(ga2.a);
        if (tag instanceof WeakReference) {
            return (qp1) ((WeakReference) tag).get();
        }
        if (tag instanceof qp1) {
            return (qp1) tag;
        }
        return null;
    }

    public static final void h(View view, qp1 qp1Var) {
        k61.e(view, "view");
        view.setTag(ga2.a, qp1Var);
    }
}
