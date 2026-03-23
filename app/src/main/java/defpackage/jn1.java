package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class jn1 extends l50 {
    private final ConnectivityManager f;
    private final a g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            String str;
            v11.e(network, "network");
            v11.e(networkCapabilities, "capabilities");
            e91 e = e91.e();
            str = kn1.a;
            e.a(str, "Network capabilities changed: " + networkCapabilities);
            jn1 jn1Var = jn1.this;
            jn1Var.g(Build.VERSION.SDK_INT >= 28 ? kn1.d(networkCapabilities) : kn1.c(jn1Var.f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            String str;
            v11.e(network, "network");
            e91 e = e91.e();
            str = kn1.a;
            e.a(str, "Network connection lost");
            jn1 jn1Var = jn1.this;
            jn1Var.g(kn1.c(jn1Var.f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn1(Context context, hn2 hn2Var) {
        super(context, hn2Var);
        v11.e(context, "context");
        v11.e(hn2Var, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        v11.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f = (ConnectivityManager) systemService;
        this.g = new a();
    }

    @Override // defpackage.l50
    public void h() {
        String str;
        String str2;
        String str3;
        try {
            e91 e = e91.e();
            str3 = kn1.a;
            e.a(str3, "Registering network callback");
            qm1.a(this.f, this.g);
        } catch (IllegalArgumentException e2) {
            e91 e3 = e91.e();
            str2 = kn1.a;
            e3.d(str2, "Received exception while registering network callback", e2);
        } catch (SecurityException e4) {
            e91 e5 = e91.e();
            str = kn1.a;
            e5.d(str, "Received exception while registering network callback", e4);
        }
    }

    @Override // defpackage.l50
    public void i() {
        String str;
        String str2;
        String str3;
        try {
            e91 e = e91.e();
            str3 = kn1.a;
            e.a(str3, "Unregistering network callback");
            om1.c(this.f, this.g);
        } catch (IllegalArgumentException e2) {
            e91 e3 = e91.e();
            str2 = kn1.a;
            e3.d(str2, "Received exception while unregistering network callback", e2);
        } catch (SecurityException e4) {
            e91 e5 = e91.e();
            str = kn1.a;
            e5.d(str, "Received exception while unregistering network callback", e4);
        }
    }

    @Override // defpackage.l50
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public in1 e() {
        return kn1.c(this.f);
    }
}
