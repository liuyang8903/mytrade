package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import defpackage.kw1;
import defpackage.qb3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r extends qb3 {
    private b e;
    private final int f;

    public r(b bVar, int i) {
        this.e = bVar;
        this.f = i;
    }

    @Override // defpackage.fx0
    public final void A(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // defpackage.fx0
    public final void H(int i, IBinder iBinder, Bundle bundle) {
        kw1.m(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
        this.e.M(i, iBinder, bundle, this.f);
        this.e = null;
    }

    @Override // defpackage.fx0
    public final void T(int i, IBinder iBinder, zzk zzkVar) {
        b bVar = this.e;
        kw1.m(bVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        kw1.l(zzkVar);
        b.b0(bVar, zzkVar);
        H(i, iBinder, zzkVar.m);
    }
}
