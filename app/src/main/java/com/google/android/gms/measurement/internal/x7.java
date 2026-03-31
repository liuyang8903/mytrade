package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.b;
import defpackage.jz3;
import defpackage.k60;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x7 implements ServiceConnection, b.a, b.InterfaceC0064b {
    private volatile boolean a;
    private volatile f3 b;
    final /* synthetic */ y7 c;

    protected x7(y7 y7Var) {
        this.c = y7Var;
    }

    public final void b(Intent intent) {
        x7 x7Var;
        this.c.h();
        Context f = this.c.a.f();
        k60 b = k60.b();
        synchronized (this) {
            try {
                if (this.a) {
                    this.c.a.b().v().a("Connection attempt already in progress");
                    return;
                }
                this.c.a.b().v().a("Using local app measurement service");
                this.a = true;
                x7Var = this.c.c;
                b.a(f, intent, x7Var, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        this.c.h();
        Context f = this.c.a.f();
        synchronized (this) {
            try {
                if (this.a) {
                    this.c.a.b().v().a("Connection attempt already in progress");
                    return;
                }
                if (this.b != null && (this.b.e() || this.b.i())) {
                    this.c.a.b().v().a("Already awaiting connection attempt");
                    return;
                }
                this.b = new f3(f, Looper.getMainLooper(), this, this);
                this.c.a.b().v().a("Connecting to remote service");
                this.a = true;
                x42.l(this.b);
                this.b.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.b != null && (this.b.i() || this.b.e())) {
            this.b.disconnect();
        }
        this.b = null;
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void e(int i) {
        x42.e("MeasurementServiceConnection.onConnectionSuspended");
        this.c.a.b().q().a("Service connection suspended");
        this.c.a.a().z(new v7(this));
    }

    @Override // com.google.android.gms.common.internal.b.InterfaceC0064b
    public final void g(ConnectionResult connectionResult) {
        x42.e("MeasurementServiceConnection.onConnectionFailed");
        j3 E = this.c.a.E();
        if (E != null) {
            E.w().b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.a = false;
            this.b = null;
        }
        this.c.a.a().z(new w7(this));
    }

    @Override // com.google.android.gms.common.internal.b.a
    public final void h(Bundle bundle) {
        x42.e("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                x42.l(this.b);
                this.c.a.a().z(new u7(this, (jz3) this.b.C()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        x7 x7Var;
        x42.e("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.a = false;
                this.c.a.b().r().a("Service connected with null binder");
                return;
            }
            jz3 jz3Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    jz3Var = queryLocalInterface instanceof jz3 ? (jz3) queryLocalInterface : new a3(iBinder);
                    this.c.a.b().v().a("Bound to IMeasurementService interface");
                } else {
                    this.c.a.b().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.c.a.b().r().a("Service connect failed to get IMeasurementService");
            }
            if (jz3Var == null) {
                this.a = false;
                try {
                    k60 b = k60.b();
                    Context f = this.c.a.f();
                    x7Var = this.c.c;
                    b.c(f, x7Var);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.c.a.a().z(new s7(this, jz3Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        x42.e("MeasurementServiceConnection.onServiceDisconnected");
        this.c.a.b().q().a("Service disconnected");
        this.c.a.a().z(new t7(this, componentName));
    }
}
