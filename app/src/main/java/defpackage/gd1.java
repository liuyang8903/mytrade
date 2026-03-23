package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class gd1 {
    public static int a(int i, int i2) {
        return z10.k(i, (Color.alpha(i) * i2) / 255);
    }

    public static int b(Context context, int i, int i2) {
        Integer f = f(context, i);
        return f != null ? f.intValue() : i2;
    }

    public static int c(Context context, int i, String str) {
        return m(context, tc1.e(context, i, str));
    }

    public static int d(View view, int i) {
        return m(view.getContext(), tc1.f(view, i));
    }

    public static int e(View view, int i, int i2) {
        return b(view.getContext(), i, i2);
    }

    public static Integer f(Context context, int i) {
        TypedValue a = tc1.a(context, i);
        if (a != null) {
            return Integer.valueOf(m(context, a));
        }
        return null;
    }

    public static ColorStateList g(Context context, int i, ColorStateList colorStateList) {
        TypedValue a = tc1.a(context, i);
        ColorStateList n = a != null ? n(context, a) : null;
        return n == null ? colorStateList : n;
    }

    public static ColorStateList h(Context context, int i) {
        TypedValue a = tc1.a(context, i);
        if (a == null) {
            return null;
        }
        int i2 = a.resourceId;
        if (i2 != 0) {
            return c70.d(context, i2);
        }
        int i3 = a.data;
        if (i3 != 0) {
            return ColorStateList.valueOf(i3);
        }
        return null;
    }

    public static boolean i(int i) {
        return i != 0 && z10.d(i) > 0.5d;
    }

    public static int j(int i, int i2) {
        return z10.g(i2, i);
    }

    public static int k(int i, int i2, float f) {
        return j(i, z10.k(i2, Math.round(Color.alpha(i2) * f)));
    }

    public static int l(View view, int i, int i2, float f) {
        return k(d(view, i), d(view, i2), f);
    }

    private static int m(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? c70.c(context, i) : typedValue.data;
    }

    private static ColorStateList n(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? c70.d(context, i) : ColorStateList.valueOf(typedValue.data);
    }
}
