package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import defpackage.g34;
import defpackage.k60;
import defpackage.x42;
import defpackage.xa4;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class a0 extends d {
    private final HashMap g = new HashMap();
    private final Context h;
    private volatile Handler i;
    private final z j;
    private final k60 k;
    private final long l;
    private final long m;
    private volatile Executor n;

    a0(Context context, Looper looper, Executor executor) {
        z zVar = new z(this, null);
        this.j = zVar;
        this.h = context.getApplicationContext();
        this.i = new g34(looper, zVar);
        this.k = k60.b();
        this.l = 5000L;
        this.m = 300000L;
        this.n = executor;
    }

    @Override // com.google.android.gms.common.internal.d
    protected final ConnectionResult c(xa4 xa4Var, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResult;
        x42.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.g) {
            try {
                y yVar = (y) this.g.get(xa4Var);
                if (executor == null) {
                    executor = this.n;
                }
                if (yVar == null) {
                    yVar = new y(this, xa4Var);
                    yVar.e(serviceConnection, serviceConnection, str);
                    connectionResult = y.d(yVar, str, executor);
                    this.g.put(xa4Var, yVar);
                } else {
                    this.i.removeMessages(0, xa4Var);
                    if (yVar.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + xa4Var.toString());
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
    protected final void d(xa4 xa4Var, ServiceConnection serviceConnection, String str) {
        x42.m(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.g) {
            try {
                y yVar = (y) this.g.get(xa4Var);
                if (yVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + xa4Var.toString());
                }
                if (!yVar.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + xa4Var.toString());
                }
                yVar.f(serviceConnection, str);
                if (yVar.i()) {
                    this.i.sendMessageDelayed(this.i.obtainMessage(0, xa4Var), this.l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
