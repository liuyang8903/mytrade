package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.zat;
import defpackage.du2;
import defpackage.f10;
import defpackage.vn3;
import defpackage.wn3;
import defpackage.x42;
import defpackage.yx0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a extends com.google.android.gms.common.internal.c implements vn3 {
    public static final /* synthetic */ int M = 0;
    private final boolean I;
    private final f10 J;
    private final Bundle K;
    private final Integer L;

    public a(Context context, Looper looper, boolean z, f10 f10Var, Bundle bundle, yx0.a aVar, yx0.b bVar) {
        super(context, looper, 44, f10Var, aVar, bVar);
        this.I = true;
        this.J = f10Var;
        this.K = bundle;
        this.L = f10Var.i();
    }

    public static Bundle l0(f10 f10Var) {
        f10Var.h();
        Integer i = f10Var.i();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", f10Var.a());
        if (i != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", i.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.b
    protected final String D() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.b
    protected final String E() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // defpackage.vn3
    public final void c(wn3 wn3Var) {
        x42.m(wn3Var, "Expecting a valid ISignInCallbacks");
        try {
            Account c = this.J.c();
            ((c) C()).W(new zai(1, new zat(c, ((Integer) x42.l(this.L)).intValue(), "<<default account>>".equals(c.name) ? du2.b(x()).c() : null)), wn3Var);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                wn3Var.w(new zak(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.b, v5.f
    public final int k() {
        return com.google.android.gms.common.d.a;
    }

    @Override // com.google.android.gms.common.internal.b, v5.f
    public final boolean n() {
        return this.I;
    }

    @Override // defpackage.vn3
    public final void o() {
        g(new b.d());
    }

    @Override // com.google.android.gms.common.internal.b
    protected final /* synthetic */ IInterface r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof c ? (c) queryLocalInterface : new c(iBinder);
    }

    @Override // com.google.android.gms.common.internal.b
    protected final Bundle z() {
        if (!x().getPackageName().equals(this.J.f())) {
            this.K.putString("com.google.android.gms.signin.internal.realClientPackageName", this.J.f());
        }
        return this.K;
    }
}
