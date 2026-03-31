package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wt1 {
    private static final String a;

    static {
        String i = ge1.i("NetworkStateTracker");
        k61.d(i, "tagWithPrefix(...)");
        a = i;
    }

    public static final s60 a(Context context, kz2 kz2Var) {
        k61.e(context, "context");
        k61.e(kz2Var, "taskExecutor");
        return Build.VERSION.SDK_INT >= 24 ? new vt1(context, kz2Var) : new xt1(context, kz2Var);
    }

    public static final ut1 c(ConnectivityManager connectivityManager) {
        k61.e(connectivityManager, "<this>");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return new ut1(activeNetworkInfo != null && activeNetworkInfo.isConnected(), e(connectivityManager), m60.a(connectivityManager), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
        } catch (SecurityException e) {
            ge1.e().d(a, "Unable to get active network state", e);
            return new ut1(false, false, false, true);
        }
    }

    public static final ut1 d(NetworkCapabilities networkCapabilities) {
        k61.e(networkCapabilities, "<this>");
        return new ut1(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18));
    }

    public static final boolean e(ConnectivityManager connectivityManager) {
        k61.e(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (SecurityException e) {
            ge1.e().d(a, "Unable to validate active network", e);
            return false;
        }
    }
}
