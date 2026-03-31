package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class qg1 {
    private static qg1 b;
    private final Handler a = new Handler(Looper.getMainLooper());

    private qg1() {
    }

    public static qg1 a() {
        if (b == null) {
            b = new qg1();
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
