package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class kn1 {
    private static final String a;

    static {
        String i = e91.i("NetworkStateTracker");
        v11.d(i, "tagWithPrefix(\"NetworkStateTracker\")");
        a = i;
    }

    public static final l50 a(Context context, hn2 hn2Var) {
        v11.e(context, "context");
        v11.e(hn2Var, "taskExecutor");
        return Build.VERSION.SDK_INT >= 24 ? new jn1(context, hn2Var) : new ln1(context, hn2Var);
    }

    public static final in1 c(ConnectivityManager connectivityManager) {
        v11.e(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z = false;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean e = e(connectivityManager);
        boolean a2 = f50.a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z = true;
        }
        return new in1(z2, e, a2, z);
    }

    public static final in1 d(NetworkCapabilities networkCapabilities) {
        v11.e(networkCapabilities, "<this>");
        return new in1(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18));
    }

    public static final boolean e(ConnectivityManager connectivityManager) {
        v11.e(connectivityManager, "<this>");
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            NetworkCapabilities a2 = om1.a(connectivityManager, pm1.a(connectivityManager));
            if (a2 != null) {
                return om1.b(a2, 16);
            }
            return false;
        } catch (SecurityException e) {
            e91.e().d(a, "Unable to validate active network", e);
            return false;
        }
    }
}
