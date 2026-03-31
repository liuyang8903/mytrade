package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import defpackage.hw3;
import defpackage.iw3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class z3 implements ServiceConnection {
    private final String a;
    final /* synthetic */ a4 b;

    z3(a4 a4Var, String str) {
        this.b = a4Var;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.b.a.b().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            iw3 g = hw3.g(iBinder);
            if (g == null) {
                this.b.a.b().w().a("Install Referrer Service implementation was not found");
            } else {
                this.b.a.b().v().a("Install Referrer Service connected");
                this.b.a.a().z(new y3(this, g, this));
            }
        } catch (RuntimeException e) {
            this.b.a.b().w().b("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.b.a.b().v().a("Install Referrer Service disconnected");
    }
}
