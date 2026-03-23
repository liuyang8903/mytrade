package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import defpackage.e91;
import defpackage.l33;
import defpackage.ls1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    static final String a = e91.i("ConstrntProxyUpdtRecvr");

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        final /* synthetic */ Intent m;
        final /* synthetic */ Context n;
        final /* synthetic */ BroadcastReceiver.PendingResult o;

        a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.m = intent;
            this.n = context;
            this.o = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.m.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.m.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.m.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.m.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                e91.e().a(ConstraintProxyUpdateReceiver.a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                ls1.c(this.n, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                ls1.c(this.n, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                ls1.c(this.n, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                ls1.c(this.n, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.o.finish();
            }
        }
    }

    public static Intent a(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            l33.m(context).s().d(new a(intent, context, goAsync()));
            return;
        }
        e91.e().a(a, "Ignoring unknown action " + action);
    }
}
