package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class nl1 {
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
