package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xb0 extends p43 {
    public static final xb0 a = new xb0();

    private xb0() {
    }

    @Override // defpackage.p43
    public /* bridge */ /* synthetic */ c a(Context context, String str, WorkerParameters workerParameters) {
        return (c) e(context, str, workerParameters);
    }

    public Void e(Context context, String str, WorkerParameters workerParameters) {
        v11.e(context, "appContext");
        v11.e(str, "workerClassName");
        v11.e(workerParameters, "workerParameters");
        return null;
    }
}
