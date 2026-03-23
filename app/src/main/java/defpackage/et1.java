package defpackage;

import android.os.Build;
import android.util.Log;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class et1 {
    public static final et1 a = new et1();

    private et1() {
    }

    public final boolean a(int i) {
        return Build.ID != null && Log.isLoggable("Paging", i);
    }

    public final void b(int i, String str, Throwable th) {
        v11.e(str, "message");
        if (i == 2) {
            Log.v("Paging", str, th);
            return;
        }
        if (i == 3) {
            Log.d("Paging", str, th);
            return;
        }
        throw new IllegalArgumentException("debug level " + i + " is requested but Paging only supports default logging for level 2 (VERBOSE) or level 3 (DEBUG)");
    }
}
