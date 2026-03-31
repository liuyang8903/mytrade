package defpackage;

import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class oc3 {
    public static final ob1 a(View view) {
        k61.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(ua2.a);
            ob1 ob1Var = tag instanceof ob1 ? (ob1) tag : null;
            if (ob1Var != null) {
                return ob1Var;
            }
            Object a = mc3.a(view);
            view = a instanceof View ? (View) a : null;
        }
        return null;
    }

    public static final void b(View view, ob1 ob1Var) {
        k61.e(view, "<this>");
        view.setTag(ua2.a, ob1Var);
    }
}
