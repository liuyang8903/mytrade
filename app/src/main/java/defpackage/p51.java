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
import defpackage.q11;
import java.util.List;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class p51 extends o51 {
    private int a = 0;
    private final Context b;
    private q11 c;
    private ServiceConnection d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class b implements ServiceConnection {
        private final r51 a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            q51.a("InstallReferrerClient", "Install Referrer service connected.");
            p51.this.c = q11.a.e(iBinder);
            p51.this.a = 2;
            this.a.a(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            q51.b("InstallReferrerClient", "Install Referrer service disconnected.");
            p51.this.c = null;
            p51.this.a = 0;
            this.a.b();
        }

        private b(r51 r51Var) {
            if (r51Var == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.a = r51Var;
        }
    }

    public p51(Context context) {
        this.b = context.getApplicationContext();
    }

    private boolean g() {
        return this.b.getPackageManager().getPackageInfo("com.android.vending", ChatMessage.IS_IMAGE).versionCode >= 80837300;
    }

    @Override // defpackage.o51
    public void a() {
        this.a = 3;
        if (this.d != null) {
            q51.a("InstallReferrerClient", "Unbinding from service.");
            this.b.unbindService(this.d);
            this.d = null;
        }
        this.c = null;
    }

    @Override // defpackage.o51
    public id2 b() {
        if (!h()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.b.getPackageName());
        try {
            return new id2(this.c.B(bundle));
        } catch (RemoteException e) {
            q51.b("InstallReferrerClient", "RemoteException getting install referrer information");
            this.a = 0;
            throw e;
        }
    }

    @Override // defpackage.o51
    public void d(r51 r51Var) {
        ServiceInfo serviceInfo;
        if (h()) {
            q51.a("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            r51Var.a(0);
            return;
        }
        int i = this.a;
        if (i == 1) {
            q51.b("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            r51Var.a(3);
            return;
        }
        if (i == 3) {
            q51.b("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            r51Var.a(3);
            return;
        }
        q51.a("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> queryIntentServices = this.b.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
            this.a = 0;
            q51.a("InstallReferrerClient", "Install Referrer service unavailable on device.");
            r51Var.a(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.android.vending".equals(str) || str2 == null || !g()) {
            q51.b("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.a = 0;
            r51Var.a(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        b bVar = new b(r51Var);
        this.d = bVar;
        try {
            if (this.b.bindService(intent2, bVar, 1)) {
                q51.a("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            q51.b("InstallReferrerClient", "Connection to service is blocked.");
            this.a = 0;
            r51Var.a(1);
        } catch (SecurityException unused) {
            q51.b("InstallReferrerClient", "No permission to connect to service.");
            this.a = 0;
            r51Var.a(4);
        }
    }

    public boolean h() {
        return (this.a != 2 || this.c == null || this.d == null) ? false : true;
    }
}
