package androidx.fragment.app;

import android.view.View;
import defpackage.c8;
import defpackage.v11;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public static final void a(Fragment fragment, Fragment fragment2, boolean z, c8 c8Var, boolean z2) {
        v11.e(fragment, "inFragment");
        v11.e(fragment2, "outFragment");
        v11.e(c8Var, "sharedElements");
        if (z) {
            fragment2.Q();
        } else {
            fragment.Q();
        }
    }

    private final t b() {
        try {
            v11.c(androidx.transition.c.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (t) androidx.transition.c.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void c(c8 c8Var, c8 c8Var2) {
        v11.e(c8Var, "<this>");
        v11.e(c8Var2, "namedViews");
        int size = c8Var.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!c8Var2.containsKey((String) c8Var.m(size))) {
                c8Var.k(size);
            }
        }
    }

    public static final void d(List list, int i) {
        v11.e(list, "views");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }
}
