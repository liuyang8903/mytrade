package androidx.fragment.app;

import android.view.View;
import defpackage.k61;
import defpackage.z7;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r {
    public static final r a;
    public static final t b;
    public static final t c;

    static {
        r rVar = new r();
        a = rVar;
        b = new s();
        c = rVar.b();
    }

    private r() {
    }

    public static final void a(Fragment fragment, Fragment fragment2, boolean z, z7 z7Var, boolean z2) {
        k61.e(fragment, "inFragment");
        k61.e(fragment2, "outFragment");
        k61.e(z7Var, "sharedElements");
        if (z) {
            fragment2.Q();
        } else {
            fragment.Q();
        }
    }

    private final t b() {
        try {
            k61.c(androidx.transition.c.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (t) androidx.transition.c.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void c(z7 z7Var, z7 z7Var2) {
        k61.e(z7Var, "<this>");
        k61.e(z7Var2, "namedViews");
        int size = z7Var.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!z7Var2.containsKey((String) z7Var.m(size))) {
                z7Var.k(size);
            }
        }
    }

    public static final void d(List list, int i) {
        k61.e(list, "views");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }
}
