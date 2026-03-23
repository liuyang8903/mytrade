package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class pf1 {
    private static float a;

    public static float a() {
        return a;
    }

    public static float b(float f) {
        return f * (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static float c() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    public static float d() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public static void e(Context context) {
        DisplayMetrics displayMetrics;
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        a = displayMetrics.density;
    }
}
