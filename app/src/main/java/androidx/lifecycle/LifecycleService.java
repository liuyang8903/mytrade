package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.p61;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class LifecycleService extends Service implements p61 {
    private final c0 m = new c0(this);

    @Override // defpackage.p61
    public i E() {
        return this.m.a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        v11.e(intent, "intent");
        this.m.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.m.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.m.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        this.m.e();
        super.onStart(intent, i);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }
}
