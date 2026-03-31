package defpackage;

import android.os.Build;
import android.util.Log;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e12 {
    public static final e12 a = new e12();

    private e12() {
    }

    public final boolean a(int i) {
        return Build.ID != null && Log.isLoggable("Paging", i);
    }

    public final void b(int i, String str, Throwable th) {
        k61.e(str, "message");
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
