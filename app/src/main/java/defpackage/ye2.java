package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import defpackage.s50;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ye2 extends ConnectivityManager.NetworkCallback {
    public static final ye2 a = new ye2();
    private static final Object b = new Object();
    private static final Map c = new LinkedHashMap();
    private static NetworkCapabilities d;
    private static boolean e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        final /* synthetic */ lr0 n;
        final /* synthetic */ ConnectivityManager o;
        final /* synthetic */ ye2 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(lr0 lr0Var, ConnectivityManager connectivityManager, ye2 ye2Var) {
            super(0);
            this.n = lr0Var;
            this.o = connectivityManager;
            this.p = ye2Var;
        }

        public final void a() {
            String str;
            Object obj = ye2.b;
            lr0 lr0Var = this.n;
            ConnectivityManager connectivityManager = this.o;
            ye2 ye2Var = this.p;
            synchronized (obj) {
                try {
                    ye2.c.remove(lr0Var);
                    if (ye2.c.isEmpty()) {
                        e91 e = e91.e();
                        str = m23.a;
                        e.a(str, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(ye2Var);
                        ye2 ye2Var2 = ye2.a;
                        ye2Var2.e(null);
                        ye2Var2.f(false);
                    }
                    qu2 qu2Var = qu2.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return qu2.a;
        }
    }

    private ye2() {
    }

    public final jr0 c(ConnectivityManager connectivityManager, NetworkRequest networkRequest, lr0 lr0Var) {
        String str;
        boolean canBeSatisfiedBy;
        String str2;
        v11.e(connectivityManager, "connManager");
        v11.e(networkRequest, "networkRequest");
        v11.e(lr0Var, "onConstraintState");
        synchronized (b) {
            try {
                Map map = c;
                boolean isEmpty = map.isEmpty();
                map.put(lr0Var, networkRequest);
                if (isEmpty) {
                    e91 e2 = e91.e();
                    str2 = m23.a;
                    e2.a(str2, "NetworkRequestConstraintController register shared callback");
                    connectivityManager.registerDefaultNetworkCallback(this);
                }
                e91 e3 = e91.e();
                str = m23.a;
                e3.a(str, "NetworkRequestConstraintController send initial capabilities");
                canBeSatisfiedBy = networkRequest.canBeSatisfiedBy(a.d(connectivityManager));
                lr0Var.g(canBeSatisfiedBy ? s50.a.a : new s50.b(7));
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new a(lr0Var, connectivityManager, this);
    }

    public final NetworkCapabilities d(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        v11.e(connectivityManager, "<this>");
        if (e) {
            return d;
        }
        activeNetwork = connectivityManager.getActiveNetwork();
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        d = networkCapabilities;
        e = true;
        return networkCapabilities;
    }

    public final void e(NetworkCapabilities networkCapabilities) {
        d = networkCapabilities;
    }

    public final void f(boolean z) {
        e = z;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        String str;
        boolean canBeSatisfiedBy;
        v11.e(network, "network");
        v11.e(networkCapabilities, "networkCapabilities");
        e91 e2 = e91.e();
        str = m23.a;
        e2.a(str, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (b) {
            try {
                d = networkCapabilities;
                for (Map.Entry entry : c.entrySet()) {
                    lr0 lr0Var = (lr0) entry.getKey();
                    canBeSatisfiedBy = ((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities);
                    lr0Var.g(canBeSatisfiedBy ? s50.a.a : new s50.b(7));
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String str;
        v11.e(network, "network");
        e91 e2 = e91.e();
        str = m23.a;
        e2.a(str, "NetworkRequestConstraintController onLost callback");
        synchronized (b) {
            try {
                d = null;
                Iterator it = c.keySet().iterator();
                while (it.hasNext()) {
                    ((lr0) it.next()).g(new s50.b(7));
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
