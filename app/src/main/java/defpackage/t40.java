package defpackage;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class t40 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }

        static void b(Configuration configuration, d81 d81Var) {
            configuration.setLocales((LocaleList) d81Var.i());
        }
    }

    public static d81 a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? d81.j(a.a(configuration)) : d81.a(configuration.locale);
    }
}
