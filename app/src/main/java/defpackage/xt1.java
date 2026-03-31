package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xt1 extends BroadcastReceiverConstraintTracker {
    private final ConnectivityManager g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt1(Context context, kz2 kz2Var) {
        super(context, kz2Var);
        k61.e(context, "context");
        k61.e(kz2Var, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        k61.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.g = (ConnectivityManager) systemService;
    }

    @Override // androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker
    public IntentFilter j() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    @Override // androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker
    public void k(Intent intent) {
        String str;
        k61.e(intent, "intent");
        if (k61.a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            ge1 e = ge1.e();
            str = wt1.a;
            e.a(str, "Network broadcast received");
            g(wt1.c(this.g));
        }
    }

    @Override // defpackage.s60
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public ut1 e() {
        return wt1.c(this.g);
    }
}
