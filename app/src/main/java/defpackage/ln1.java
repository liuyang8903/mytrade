package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ln1 extends BroadcastReceiverConstraintTracker {
    private final ConnectivityManager g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln1(Context context, hn2 hn2Var) {
        super(context, hn2Var);
        v11.e(context, "context");
        v11.e(hn2Var, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        v11.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.g = (ConnectivityManager) systemService;
    }

    @Override // androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker
    public IntentFilter j() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    @Override // androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker
    public void k(Intent intent) {
        String str;
        v11.e(intent, "intent");
        if (v11.a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            e91 e = e91.e();
            str = kn1.a;
            e.a(str, "Network broadcast received");
            g(kn1.c(this.g));
        }
    }

    @Override // defpackage.l50
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public in1 e() {
        return kn1.c(this.g);
    }
}
