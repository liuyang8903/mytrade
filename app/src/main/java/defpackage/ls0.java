package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ls0 {
    private static final a[] a = {new a("fonts/Roboto-Regular.ttf", null), new a("fonts/Roboto-Bold.ttf", null), new a("fonts/RobotoCondensed-Regular.ttf", null), new a("fonts/RobotoCondensed-Bold.ttf", null), new a("fonts/Avenir-Regular.ttf", null)};

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a {
        final String a;
        final Typeface b;

        a(String str, Typeface typeface) {
            this.a = str;
            this.b = typeface;
        }
    }

    public static Typeface a(int i, Context context) {
        Typeface typeface;
        if (context == null) {
            return null;
        }
        if (i >= 0) {
            a[] aVarArr = a;
            if (i < aVarArr.length && (typeface = aVarArr[i].b) != null) {
                return typeface;
            }
        }
        return b(i, context.getAssets());
    }

    public static Typeface b(int i, AssetManager assetManager) {
        a aVar;
        String str;
        if (i >= 0) {
            a[] aVarArr = a;
            if (i < aVarArr.length && (str = (aVar = aVarArr[i]).a) != null && assetManager != null) {
                Typeface typeface = aVar.b;
                if (typeface != null) {
                    return typeface;
                }
                try {
                    Typeface createFromAsset = Typeface.createFromAsset(assetManager, str);
                    aVarArr[i] = new a(aVar.a, Typeface.createFromAsset(assetManager, str));
                    return createFromAsset;
                } catch (RuntimeException unused) {
                    return null;
                }
            }
        }
        return null;
    }
}
