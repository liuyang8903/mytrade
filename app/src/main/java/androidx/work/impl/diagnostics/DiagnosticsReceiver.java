package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.br1;
import defpackage.e91;
import defpackage.i33;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String a = e91.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        e91.e().a(a, "Requesting diagnostics");
        try {
            i33.e(context).c(br1.e(DiagnosticsWorker.class));
        } catch (IllegalStateException e) {
            e91.e().d(a, "WorkManager is not initialized", e);
        }
    }
}
