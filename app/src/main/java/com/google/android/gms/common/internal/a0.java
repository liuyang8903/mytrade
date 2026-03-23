package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import defpackage.cn3;
import defpackage.e50;
import defpackage.kw1;
import defpackage.uu3;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class a0 extends d {
    private final HashMap g = new HashMap();
    private final Context h;
    private volatile Handler i;
    private final z j;
    private final e50 k;
    private final long l;
    private final long m;
    private volatile Executor n;

    a0(Context context, Looper looper, Executor executor) {
        z zVar = new z(this, null);
        this.j = zVar;
        this.h = context.getApplicationContext();
        this.i = new cn3(looper, zVar);
        this.k = e50.b();
        this.l = 5000L;
        this.m = 300000L;
        this.n = executor;
    }

    @Override // com.google.android.gms.common.internal.d
    protected final ConnectionResult c(uu3 uu3Var, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResult;
        kw1.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.g) {
            try {
                y yVar = (y) this.g.get(uu3Var);
                if (executor == null) {
                    executor = this.n;
                }
                if (yVar == null) {
                    yVar = new y(this, uu3Var);
                    yVar.e(serviceConnection, serviceConnection, str);
                    connectionResult = y.d(yVar, str, executor);
                    this.g.put(uu3Var, yVar);
                } else {
                    this.i.removeMessages(0, uu3Var);
                    if (yVar.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + uu3Var.toString());
                    }
                    yVar.e(serviceConnection, serviceConnection, str);
                    int a = yVar.a();
                    if (a == 1) {
                        serviceConnection.onServiceConnected(yVar.b(), yVar.c());
                    } else if (a == 2) {
                        connectionResult = y.d(yVar, str, executor);
                    }
                    connectionResult = null;
                }
                if (yVar.j()) {
                    return ConnectionResult.q;
                }
                if (connectionResult == null) {
                    connectionResult = new ConnectionResult(-1);
                }
                return connectionResult;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.d
    protected final void d(uu3 uu3Var, ServiceConnection serviceConnection, String str) {
        kw1.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.g) {
            try {
                y yVar = (y) this.g.get(uu3Var);
                if (yVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + uu3Var.toString());
                }
                if (!yVar.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + uu3Var.toString());
                }
                yVar.f(serviceConnection, str);
                if (yVar.i()) {
                    this.i.sendMessageDelayed(this.i.obtainMessage(0, uu3Var), this.l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
