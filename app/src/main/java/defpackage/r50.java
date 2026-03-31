package defpackage;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class r50 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    public static gd1 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? gd1.i(a.a(configuration)) : gd1.a(configuration.locale);
    }
}
