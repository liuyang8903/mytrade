package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import defpackage.b52;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class uu0 {
    public static final tu0 a;
    private static volatile Choreographer choreographer;

    static {
        Object a2;
        try {
            b52.a aVar = b52.m;
            a2 = b52.a(new su0(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            b52.a aVar2 = b52.m;
            a2 = b52.a(g52.a(th));
        }
        a = (tu0) (b52.c(a2) ? null : a2);
    }

    public static final Handler a(Looper looper, boolean z) {
        if (!z) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        v11.c(invoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) invoke;
    }
}
