package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vd0 extends tk3 {
    public static final vd0 a = new vd0();

    private vd0() {
    }

    @Override // defpackage.tk3
    public /* bridge */ /* synthetic */ c a(Context context, String str, WorkerParameters workerParameters) {
        return (c) e(context, str, workerParameters);
    }

    public Void e(Context context, String str, WorkerParameters workerParameters) {
        k61.e(context, "appContext");
        k61.e(str, "workerClassName");
        k61.e(workerParameters, "workerParameters");
        return null;
    }
}
