package defpackage;

import android.content.Context;
import net.metaquotes.metatrader4.MT4Application;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class z73 {
    private static final Object a = new Object();

    public static long a(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static String b(Context context) {
        return new o52(context).e();
    }

    public static synchronized void c(Context context, String str) {
        synchronized (z73.class) {
            if (context == null || str == null) {
                return;
            }
            try {
                if (!new a83().b(str)) {
                    throw new o61(str);
                }
                synchronized (a) {
                    try {
                        o52 o52Var = new o52(context);
                        if (!o52Var.f()) {
                            o52Var.p(str, true);
                            MT4Application.k(str);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(Context context) {
        if (context == null) {
            return;
        }
        new o52(context).o();
    }

    public static void e(Context context) {
        new o52(context).n();
    }

    public static void f(Context context) {
        if (context == null) {
            return;
        }
        synchronized (a) {
            try {
                o52 o52Var = new o52(context);
                if (o52Var.f()) {
                    return;
                }
                if (o52Var.g() && o52Var.h()) {
                    String b = new x73().b(context);
                    o52Var.p(b, false);
                    MT4Application.k(b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
