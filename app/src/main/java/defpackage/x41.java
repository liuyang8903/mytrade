package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import defpackage.x41;
import defpackage.z60;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class x41 extends ConnectivityManager.NetworkCallback {
    public static final a b = new a(null);
    private final nv0 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b83 c(ed2 ed2Var, ConnectivityManager connectivityManager, x41 x41Var) {
            String str;
            if (ed2Var.m) {
                ge1 e = ge1.e();
                str = sg3.a;
                e.a(str, "NetworkRequestConstraintController unregister callback");
                connectivityManager.unregisterNetworkCallback(x41Var);
            }
            return b83.a;
        }

        public final lv0 b(final ConnectivityManager connectivityManager, NetworkRequest networkRequest, nv0 nv0Var) {
            String str;
            String str2;
            k61.e(connectivityManager, "connManager");
            k61.e(networkRequest, "networkRequest");
            k61.e(nv0Var, "onConstraintState");
            final x41 x41Var = new x41(nv0Var, null);
            final ed2 ed2Var = new ed2();
            try {
                ge1 e = ge1.e();
                str2 = sg3.a;
                e.a(str2, "NetworkRequestConstraintController register callback");
                connectivityManager.registerNetworkCallback(networkRequest, x41Var);
                ed2Var.m = true;
            } catch (RuntimeException e2) {
                String name = e2.getClass().getName();
                k61.d(name, "getName(...)");
                if (!vu2.w(name, "TooManyRequestsException", false, 2, null)) {
                    throw e2;
                }
                ge1 e3 = ge1.e();
                str = sg3.a;
                e3.b(str, "NetworkRequestConstraintController couldn't register callback", e2);
                nv0Var.invoke(new z60.b(7));
            }
            return new lv0() { // from class: w41
                @Override // defpackage.lv0
                public final Object invoke() {
                    b83 c;
                    c = x41.a.c(ed2.this, connectivityManager, x41Var);
                    return c;
                }
            };
        }

        private a() {
        }
    }

    public /* synthetic */ x41(nv0 nv0Var, qc0 qc0Var) {
        this(nv0Var);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        String str;
        k61.e(network, "network");
        k61.e(networkCapabilities, "networkCapabilities");
        ge1 e = ge1.e();
        str = sg3.a;
        e.a(str, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        this.a.invoke(z60.a.a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String str;
        k61.e(network, "network");
        ge1 e = ge1.e();
        str = sg3.a;
        e.a(str, "NetworkRequestConstraintController onLost callback");
        this.a.invoke(new z60.b(7));
    }

    private x41(nv0 nv0Var) {
        this.a = nv0Var;
    }
}
