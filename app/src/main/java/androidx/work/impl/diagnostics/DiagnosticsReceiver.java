package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.cz1;
import defpackage.ei3;
import defpackage.ge1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String a = ge1.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        ge1.e().a(a, "Requesting diagnostics");
        try {
            ei3.e(context).c(cz1.e(DiagnosticsWorker.class));
        } catch (IllegalStateException e) {
            ge1.e().d(a, "WorkManager is not initialized", e);
        }
    }
}
