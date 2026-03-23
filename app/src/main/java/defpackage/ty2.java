package defpackage;

import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ty2 {
    public static final p61 a(View view) {
        v11.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(k12.a);
            p61 p61Var = tag instanceof p61 ? (p61) tag : null;
            if (p61Var != null) {
                return p61Var;
            }
            Object a = ry2.a(view);
            view = a instanceof View ? (View) a : null;
        }
        return null;
    }

    public static final void b(View view, p61 p61Var) {
        v11.e(view, "<this>");
        view.setTag(k12.a, p61Var);
    }
}
