package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class bd0 implements sg2 {
    private final Handler a = wy0.a(Looper.getMainLooper());

    @Override // defpackage.sg2
    public void a(long j, Runnable runnable) {
        this.a.postDelayed(runnable, j);
    }

    @Override // defpackage.sg2
    public void b(Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }
}
