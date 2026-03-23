package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class db0 implements l62 {
    private final Handler a = ru0.a(Looper.getMainLooper());

    @Override // defpackage.l62
    public void a(long j, Runnable runnable) {
        this.a.postDelayed(runnable, j);
    }

    @Override // defpackage.l62
    public void b(Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }
}
