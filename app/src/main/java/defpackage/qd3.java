package defpackage;

import android.content.Context;
import android.os.PowerManager;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qd3 {
    private static final String a;

    static {
        String i = ge1.i("WakeLocks");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    public static final PowerManager.WakeLock a(Context context, String str) {
        k61.e(context, "context");
        k61.e(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        k61.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str2 = "WorkManager: " + str;
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, str2);
        rd3 rd3Var = rd3.a;
        synchronized (rd3Var) {
        }
        k61.b(newWakeLock);
        return newWakeLock;
    }
}
