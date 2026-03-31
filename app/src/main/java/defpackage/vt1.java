package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class vt1 extends s60 {
    private final ConnectivityManager f;
    private final a g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            String str;
            k61.e(network, "network");
            k61.e(networkCapabilities, "capabilities");
            ge1 e = ge1.e();
            str = wt1.a;
            e.a(str, "Network capabilities changed: " + networkCapabilities);
            vt1 vt1Var = vt1.this;
            vt1Var.g(Build.VERSION.SDK_INT >= 28 ? wt1.d(networkCapabilities) : wt1.c(vt1Var.f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            String str;
            k61.e(network, "network");
            ge1 e = ge1.e();
            str = wt1.a;
            e.a(str, "Network connection lost");
            vt1 vt1Var = vt1.this;
            vt1Var.g(wt1.c(vt1Var.f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt1(Context context, kz2 kz2Var) {
        super(context, kz2Var);
        k61.e(context, "context");
        k61.e(kz2Var, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        k61.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f = (ConnectivityManager) systemService;
        this.g = new a();
    }

    @Override // defpackage.s60
    public void h() {
        String str;
        String str2;
        String str3;
        try {
            ge1 e = ge1.e();
            str3 = wt1.a;
            e.a(str3, "Registering network callback");
            at1.a(this.f, this.g);
        } catch (IllegalArgumentException e2) {
            ge1 e3 = ge1.e();
            str2 = wt1.a;
            e3.d(str2, "Received exception while registering network callback", e2);
        } catch (SecurityException e4) {
            ge1 e5 = ge1.e();
            str = wt1.a;
            e5.d(str, "Received exception while registering network callback", e4);
        }
    }

    @Override // defpackage.s60
    public void i() {
        String str;
        String str2;
        String str3;
        try {
            ge1 e = ge1.e();
            str3 = wt1.a;
            e.a(str3, "Unregistering network callback");
            this.f.unregisterNetworkCallback(this.g);
        } catch (IllegalArgumentException e2) {
            ge1 e3 = ge1.e();
            str2 = wt1.a;
            e3.d(str2, "Received exception while unregistering network callback", e2);
        } catch (SecurityException e4) {
            ge1 e5 = ge1.e();
            str = wt1.a;
            e5.d(str, "Received exception while unregistering network callback", e4);
        }
    }

    @Override // defpackage.s60
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public ut1 e() {
        return wt1.c(this.f);
    }
}
