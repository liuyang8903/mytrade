package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import defpackage.cd4;
import defpackage.ct3;
import defpackage.k60;
import defpackage.xa4;
import defpackage.zw3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class y implements ServiceConnection, cd4 {
    private final Map a = new HashMap();
    private int b = 2;
    private boolean c;
    private IBinder d;
    private final xa4 e;
    private ComponentName f;
    final /* synthetic */ a0 g;

    public y(a0 a0Var, xa4 xa4Var) {
        this.g = a0Var;
        this.e = xa4Var;
    }

    static /* bridge */ /* synthetic */ ConnectionResult d(y yVar, String str, Executor executor) {
        Context context;
        k60 k60Var;
        Context context2;
        k60 k60Var2;
        Context context3;
        Handler handler;
        Handler handler2;
        long j;
        try {
            xa4 xa4Var = yVar.e;
            context = yVar.g.h;
            Intent b = xa4Var.b(context);
            yVar.b = 3;
            StrictMode.VmPolicy a = zw3.a();
            try {
                a0 a0Var = yVar.g;
                k60Var = a0Var.k;
                context2 = a0Var.h;
                boolean d = k60Var.d(context2, str, b, yVar, 4225, executor);
                yVar.c = d;
                if (d) {
                    handler = yVar.g.i;
                    Message obtainMessage = handler.obtainMessage(1, yVar.e);
                    handler2 = yVar.g.i;
                    j = yVar.g.m;
                    handler2.sendMessageDelayed(obtainMessage, j);
                    ConnectionResult connectionResult = ConnectionResult.q;
                    StrictMode.setVmPolicy(a);
                    return connectionResult;
                }
                yVar.b = 2;
                try {
                    a0 a0Var2 = yVar.g;
                    k60Var2 = a0Var2.k;
                    context3 = a0Var2.h;
                    k60Var2.c(context3, yVar);
                } catch (IllegalArgumentException unused) {
                }
                ConnectionResult connectionResult2 = new ConnectionResult(16);
                StrictMode.setVmPolicy(a);
                return connectionResult2;
            } catch (Throwable th) {
                StrictMode.setVmPolicy(a);
                throw th;
            }
        } catch (ct3 e) {
            return e.m;
        }
    }

    public final int a() {
        return this.b;
    }

    public final ComponentName b() {
        return this.f;
    }

    public final IBinder c() {
        return this.d;
    }

    public final void e(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.a.put(serviceConnection, serviceConnection2);
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.a.remove(serviceConnection);
    }

    public final void g(String str) {
        Handler handler;
        k60 k60Var;
        Context context;
        xa4 xa4Var = this.e;
        handler = this.g.i;
        handler.removeMessages(1, xa4Var);
        a0 a0Var = this.g;
        k60Var = a0Var.k;
        context = a0Var.h;
        k60Var.c(context, this);
        this.c = false;
        this.b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.a.isEmpty();
    }

    public final boolean j() {
        return this.c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.g.g;
        synchronized (hashMap) {
            try {
                handler = this.g.i;
                handler.removeMessages(1, this.e);
                this.d = iBinder;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.g.g;
        synchronized (hashMap) {
            try {
                handler = this.g.i;
                handler.removeMessages(1, this.e);
                this.d = null;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
