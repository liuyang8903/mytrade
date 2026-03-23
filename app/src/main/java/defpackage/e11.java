package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import defpackage.ex0;
import java.util.List;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class e11 extends d11 {
    private int a = 0;
    private final Context b;
    private ex0 c;
    private ServiceConnection d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class b implements ServiceConnection {
        private final g11 a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            f11.a("InstallReferrerClient", "Install Referrer service connected.");
            e11.this.c = ex0.a.e(iBinder);
            e11.this.a = 2;
            this.a.a(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            f11.b("InstallReferrerClient", "Install Referrer service disconnected.");
            e11.this.c = null;
            e11.this.a = 0;
            this.a.b();
        }

        private b(g11 g11Var) {
            if (g11Var == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.a = g11Var;
        }
    }

    public e11(Context context) {
        this.b = context.getApplicationContext();
    }

    private boolean g() {
        return this.b.getPackageManager().getPackageInfo("com.android.vending", ChatMessage.IS_IMAGE).versionCode >= 80837300;
    }

    @Override // defpackage.d11
    public void a() {
        this.a = 3;
        if (this.d != null) {
            f11.a("InstallReferrerClient", "Unbinding from service.");
            this.b.unbindService(this.d);
            this.d = null;
        }
        this.c = null;
    }

    @Override // defpackage.d11
    public q32 b() {
        if (!h()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.b.getPackageName());
        try {
            return new q32(this.c.B(bundle));
        } catch (RemoteException e) {
            f11.b("InstallReferrerClient", "RemoteException getting install referrer information");
            this.a = 0;
            throw e;
        }
    }

    @Override // defpackage.d11
    public void d(g11 g11Var) {
        ServiceInfo serviceInfo;
        if (h()) {
            f11.a("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            g11Var.a(0);
            return;
        }
        int i = this.a;
        if (i == 1) {
            f11.b("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            g11Var.a(3);
            return;
        }
        if (i == 3) {
            f11.b("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            g11Var.a(3);
            return;
        }
        f11.a("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> queryIntentServices = this.b.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
            this.a = 0;
            f11.a("InstallReferrerClient", "Install Referrer service unavailable on device.");
            g11Var.a(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.android.vending".equals(str) || str2 == null || !g()) {
            f11.b("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.a = 0;
            g11Var.a(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        b bVar = new b(g11Var);
        this.d = bVar;
        try {
            if (this.b.bindService(intent2, bVar, 1)) {
                f11.a("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            f11.b("InstallReferrerClient", "Connection to service is blocked.");
            this.a = 0;
            g11Var.a(1);
        } catch (SecurityException unused) {
            f11.b("InstallReferrerClient", "No permission to connect to service.");
            this.a = 0;
            g11Var.a(4);
        }
    }

    public boolean h() {
        return (this.a != 2 || this.c == null || this.d == null) ? false : true;
    }
}
