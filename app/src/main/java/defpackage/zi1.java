package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class zi1 {
    static d90 a(int i) {
        return i != 0 ? i != 1 ? b() : new bb0() : new cg2();
    }

    static d90 b() {
        return new cg2();
    }

    static lj0 c() {
        return new lj0();
    }

    public static void d(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof yi1) {
            ((yi1) background).h0(f);
        }
    }

    public static void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof yi1) {
            f(view, (yi1) background);
        }
    }

    public static void f(View view, yi1 yi1Var) {
        if (yi1Var.Y()) {
            yi1Var.n0(vc3.k(view));
        }
    }
}
