package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import defpackage.s11;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class s implements ServiceConnection {
    private final int a;
    final /* synthetic */ b b;

    public s(b bVar, int i) {
        this.b = bVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        b bVar = this.b;
        if (iBinder == null) {
            b.c0(bVar, 16);
            return;
        }
        obj = bVar.n;
        synchronized (obj) {
            try {
                b bVar2 = this.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                bVar2.o = (queryLocalInterface == null || !(queryLocalInterface instanceof s11)) ? new n(iBinder) : (s11) queryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.d0(0, null, this.a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Object obj;
        obj = this.b.n;
        synchronized (obj) {
            this.b.o = null;
        }
        b bVar = this.b;
        int i = this.a;
        Handler handler = bVar.l;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
