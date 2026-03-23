package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class od1 {
    static x70 a(int i) {
        return i != 0 ? i != 1 ? b() : new o90() : new z52();
    }

    static x70 b() {
        return new z52();
    }

    static yg0 c() {
        return new yg0();
    }

    public static void d(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof nd1) {
            ((nd1) background).a0(f);
        }
    }

    public static void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof nd1) {
            f(view, (nd1) background);
        }
    }

    public static void f(View view, nd1 nd1Var) {
        if (nd1Var.S()) {
            nd1Var.f0(az2.m(view));
        }
    }
}
