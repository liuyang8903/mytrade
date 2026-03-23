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
import defpackage.ki2;
import defpackage.kw1;
import defpackage.m00;
import defpackage.r73;
import defpackage.s73;
import defpackage.ut0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a extends com.google.android.gms.common.internal.c implements r73 {
    public static final /* synthetic */ int M = 0;
    private final boolean I;
    private final m00 J;
    private final Bundle K;
    private final Integer L;

    public a(Context context, Looper looper, boolean z, m00 m00Var, Bundle bundle, ut0.a aVar, ut0.b bVar) {
        super(context, looper, 44, m00Var, aVar, bVar);
        this.I = true;
        this.J = m00Var;
        this.K = bundle;
        this.L = m00Var.i();
    }

    public static Bundle l0(m00 m00Var) {
        m00Var.h();
        Integer i = m00Var.i();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", m00Var.a());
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

    @Override // defpackage.r73
    public final void c(s73 s73Var) {
        kw1.m(s73Var, "Expecting a valid ISignInCallbacks");
        try {
            Account c = this.J.c();
            ((c) C()).W(new zai(1, new zat(c, ((Integer) kw1.l(this.L)).intValue(), "<<default account>>".equals(c.name) ? ki2.b(x()).c() : null)), s73Var);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                s73Var.w(new zak(1, new ConnectionResult(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.b
    public final int k() {
        return com.google.android.gms.common.d.a;
    }

    @Override // com.google.android.gms.common.internal.b, u5.f
    public final boolean n() {
        return this.I;
    }

    @Override // defpackage.r73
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
