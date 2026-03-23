package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class pm1 {
    public static final Network a(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        v11.e(connectivityManager, "<this>");
        activeNetwork = connectivityManager.getActiveNetwork();
        return activeNetwork;
    }
}
