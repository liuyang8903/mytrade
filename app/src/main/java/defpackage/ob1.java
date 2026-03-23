package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ob1 {
    private static ob1 b;
    private final Handler a = new Handler(Looper.getMainLooper());

    private ob1() {
    }

    public static ob1 a() {
        if (b == null) {
            b = new ob1();
        }
        return b;
    }

    public static boolean b() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public void c(Runnable runnable) {
        this.a.post(runnable);
    }

    public void d(Runnable runnable, int i) {
        this.a.postDelayed(runnable, i);
    }

    public void e(Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }
}
