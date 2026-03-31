package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import defpackage.ur3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class r extends ur3 {
    private b e;
    private final int f;

    public r(b bVar, int i) {
        this.e = bVar;
        this.f = i;
    }

    @Override // defpackage.r11
    public final void A(int i, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // defpackage.r11
    public final void H(int i, IBinder iBinder, Bundle bundle) {
        x42.m(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
        this.e.M(i, iBinder, bundle, this.f);
        this.e = null;
    }

    @Override // defpackage.r11
    public final void T(int i, IBinder iBinder, zzk zzkVar) {
        b bVar = this.e;
        x42.m(bVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        x42.l(zzkVar);
        b.b0(bVar, zzkVar);
        H(i, iBinder, zzkVar.m);
    }
}
