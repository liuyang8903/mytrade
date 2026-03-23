package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import defpackage.gx0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
                bVar2.o = (queryLocalInterface == null || !(queryLocalInterface instanceof gx0)) ? new n(iBinder) : (gx0) queryLocalInterface;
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
