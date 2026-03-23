package defpackage;

import android.content.Context;
import android.os.PowerManager;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class vz2 {
    private static final String a;

    static {
        String i = e91.i("WakeLocks");
        v11.d(i, "tagWithPrefix(\"WakeLocks\")");
        a = i;
    }

    public static final void a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        wz2 wz2Var = wz2.a;
        synchronized (wz2Var) {
            linkedHashMap.putAll(wz2Var.a());
            qu2 qu2Var = qu2.a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                e91.e().k(a, "WakeLock held for " + str);
            }
        }
    }

    public static final PowerManager.WakeLock b(Context context, String str) {
        v11.e(context, "context");
        v11.e(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        v11.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str2 = "WorkManager: " + str;
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, str2);
        wz2 wz2Var = wz2.a;
        synchronized (wz2Var) {
        }
        v11.d(newWakeLock, "wakeLock");
        return newWakeLock;
    }
}
