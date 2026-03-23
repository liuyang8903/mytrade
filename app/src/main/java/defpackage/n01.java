package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import defpackage.s50;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class n01 extends ConnectivityManager.NetworkCallback {
    public static final a b = new a(null);
    private final lr0 a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: n01$a$a, reason: collision with other inner class name */
        static final class C0121a extends z41 implements jr0 {
            final /* synthetic */ n32 n;
            final /* synthetic */ ConnectivityManager o;
            final /* synthetic */ n01 p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0121a(n32 n32Var, ConnectivityManager connectivityManager, n01 n01Var) {
                super(0);
                this.n = n32Var;
                this.o = connectivityManager;
                this.p = n01Var;
            }

            public final void a() {
                String str;
                if (this.n.m) {
                    e91 e = e91.e();
                    str = m23.a;
                    e.a(str, "NetworkRequestConstraintController unregister callback");
                    this.o.unregisterNetworkCallback(this.p);
                }
            }

            @Override // defpackage.jr0
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return qu2.a;
            }
        }

        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final jr0 a(ConnectivityManager connectivityManager, NetworkRequest networkRequest, lr0 lr0Var) {
            String str;
            String str2;
            v11.e(connectivityManager, "connManager");
            v11.e(networkRequest, "networkRequest");
            v11.e(lr0Var, "onConstraintState");
            n01 n01Var = new n01(lr0Var, null);
            n32 n32Var = new n32();
            try {
                e91 e = e91.e();
                str2 = m23.a;
                e.a(str2, "NetworkRequestConstraintController register callback");
                connectivityManager.registerNetworkCallback(networkRequest, n01Var);
                n32Var.m = true;
            } catch (RuntimeException e2) {
                String name = e2.getClass().getName();
                v11.d(name, "ex.javaClass.name");
                if (!yi2.q(name, "TooManyRequestsException", false, 2, null)) {
                    throw e2;
                }
                e91 e3 = e91.e();
                str = m23.a;
                e3.b(str, "NetworkRequestConstraintController couldn't register callback", e2);
                lr0Var.g(new s50.b(7));
            }
            return new C0121a(n32Var, connectivityManager, n01Var);
        }

        private a() {
        }
    }

    public /* synthetic */ n01(lr0 lr0Var, sa0 sa0Var) {
        this(lr0Var);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        String str;
        v11.e(network, "network");
        v11.e(networkCapabilities, "networkCapabilities");
        e91 e = e91.e();
        str = m23.a;
        e.a(str, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        this.a.g(s50.a.a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String str;
        v11.e(network, "network");
        e91 e = e91.e();
        str = m23.a;
        e.a(str, "NetworkRequestConstraintController onLost callback");
        this.a.g(new s50.b(7));
    }

    private n01(lr0 lr0Var) {
        this.a = lr0Var;
    }
}
