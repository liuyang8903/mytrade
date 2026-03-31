package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import defpackage.z60;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class bq2 extends ConnectivityManager.NetworkCallback {
    public static final bq2 a = new bq2();
    private static final Object b = new Object();
    private static final Map c = new LinkedHashMap();
    private static NetworkCapabilities d;
    private static boolean e;

    private bq2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 c(nv0 nv0Var, ConnectivityManager connectivityManager) {
        String str;
        synchronized (b) {
            Map map = c;
            map.remove(nv0Var);
            if (map.isEmpty()) {
                ge1 e2 = ge1.e();
                str = sg3.a;
                e2.a(str, "NetworkRequestConstraintController unregister shared callback");
                connectivityManager.unregisterNetworkCallback(a);
                d = null;
                e = false;
            }
        }
        return b83.a;
    }

    public final lv0 b(final ConnectivityManager connectivityManager, NetworkRequest networkRequest, final nv0 nv0Var) {
        String str;
        boolean canBeSatisfiedBy;
        String str2;
        k61.e(connectivityManager, "connManager");
        k61.e(networkRequest, "networkRequest");
        k61.e(nv0Var, "onConstraintState");
        synchronized (b) {
            try {
                Map map = c;
                boolean isEmpty = map.isEmpty();
                map.put(nv0Var, networkRequest);
                if (isEmpty) {
                    ge1 e2 = ge1.e();
                    str2 = sg3.a;
                    e2.a(str2, "NetworkRequestConstraintController register shared callback");
                    connectivityManager.registerDefaultNetworkCallback(a);
                }
                ge1 e3 = ge1.e();
                str = sg3.a;
                e3.a(str, "NetworkRequestConstraintController send initial capabilities");
                canBeSatisfiedBy = networkRequest.canBeSatisfiedBy(a.d(connectivityManager));
                nv0Var.invoke(canBeSatisfiedBy ? z60.a.a : new z60.b(7));
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new lv0() { // from class: aq2
            @Override // defpackage.lv0
            public final Object invoke() {
                b83 c2;
                c2 = bq2.c(nv0.this, connectivityManager);
                return c2;
            }
        };
    }

    public final NetworkCapabilities d(ConnectivityManager connectivityManager) {
        k61.e(connectivityManager, "<this>");
        if (e) {
            return d;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        d = networkCapabilities;
        e = true;
        return networkCapabilities;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        String str;
        boolean canBeSatisfiedBy;
        k61.e(network, "network");
        k61.e(networkCapabilities, "networkCapabilities");
        ge1 e2 = ge1.e();
        str = sg3.a;
        e2.a(str, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (b) {
            try {
                d = networkCapabilities;
                for (Map.Entry entry : c.entrySet()) {
                    nv0 nv0Var = (nv0) entry.getKey();
                    canBeSatisfiedBy = ((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities);
                    nv0Var.invoke(canBeSatisfiedBy ? z60.a.a : new z60.b(7));
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String str;
        k61.e(network, "network");
        ge1 e2 = ge1.e();
        str = sg3.a;
        e2.a(str, "NetworkRequestConstraintController onLost callback");
        synchronized (b) {
            try {
                d = null;
                Iterator it = c.keySet().iterator();
                while (it.hasNext()) {
                    ((nv0) it.next()).invoke(new z60.b(7));
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
