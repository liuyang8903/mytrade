package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ul1 {
    public static final ul1 a = new ul1();

    private ul1() {
    }

    public static final ij1 c(View view) {
        v11.e(view, "view");
        ij1 d = a.d(view);
        if (d != null) {
            return d;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    private final ij1 d(View view) {
        return (ij1) wb2.l(wb2.p(wb2.d(view, new lr0() { // from class: sl1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                View e;
                e = ul1.e((View) obj);
                return e;
            }
        }), new lr0() { // from class: tl1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                ij1 f;
                f = ul1.f((View) obj);
                return f;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View e(View view) {
        v11.e(view, "it");
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ij1 f(View view) {
        v11.e(view, "it");
        return a.g(view);
    }

    private final ij1 g(View view) {
        Object tag = view.getTag(w02.a);
        if (tag instanceof WeakReference) {
            return (ij1) ((WeakReference) tag).get();
        }
        if (tag instanceof ij1) {
            return (ij1) tag;
        }
        return null;
    }

    public static final void h(View view, ij1 ij1Var) {
        v11.e(view, "view");
        view.setTag(w02.a, ij1Var);
    }
}
