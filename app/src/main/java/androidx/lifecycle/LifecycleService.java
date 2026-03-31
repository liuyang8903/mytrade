package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.k61;
import defpackage.ob1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class LifecycleService extends Service implements ob1 {
    private final c0 m = new c0(this);

    @Override // defpackage.ob1
    public i G() {
        return this.m.a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        k61.e(intent, "intent");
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
