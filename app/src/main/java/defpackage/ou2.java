package defpackage;

import android.content.Context;
import net.metaquotes.metatrader4.MT4Application;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ou2 {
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
        return new tw1(context).e();
    }

    public static synchronized void c(Context context, String str) {
        synchronized (ou2.class) {
            if (context == null || str == null) {
                return;
            }
            try {
                if (!new pu2().b(str)) {
                    throw new z11(str);
                }
                synchronized (a) {
                    try {
                        tw1 tw1Var = new tw1(context);
                        if (!tw1Var.f()) {
                            tw1Var.p(str, true);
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
        new tw1(context).o();
    }

    public static void e(Context context) {
        new tw1(context).n();
    }

    public static void f(Context context) {
        if (context == null) {
            return;
        }
        synchronized (a) {
            try {
                tw1 tw1Var = new tw1(context);
                if (tw1Var.f()) {
                    return;
                }
                if (tw1Var.g() && tw1Var.h()) {
                    String b = new mu2().b(context);
                    tw1Var.p(b, false);
                    MT4Application.k(b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
