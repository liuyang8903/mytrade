package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.zzcl;
import defpackage.an3;
import defpackage.bp3;
import defpackage.dh3;
import defpackage.hh3;
import defpackage.ix0;
import defpackage.jh3;
import defpackage.kw1;
import defpackage.lh3;
import defpackage.rp1;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends dh3 {
    n4 e = null;
    private final Map f = new defpackage.c8();

    private final void g() {
        if (this.e == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    private final void h(hh3 hh3Var, String str) {
        g();
        this.e.N().J(hh3Var, str);
    }

    @Override // defpackage.eh3
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        g();
        this.e.y().l(str, j);
    }

    @Override // defpackage.eh3
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        g();
        this.e.I().o(str, str2, bundle);
    }

    @Override // defpackage.eh3
    public void clearMeasurementEnabled(long j) throws RemoteException {
        g();
        this.e.I().I(null);
    }

    @Override // defpackage.eh3
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        g();
        this.e.y().m(str, j);
    }

    @Override // defpackage.eh3
    public void generateEventId(hh3 hh3Var) throws RemoteException {
        g();
        long r0 = this.e.N().r0();
        g();
        this.e.N().I(hh3Var, r0);
    }

    @Override // defpackage.eh3
    public void getAppInstanceId(hh3 hh3Var) throws RemoteException {
        g();
        this.e.a().z(new j6(this, hh3Var));
    }

    @Override // defpackage.eh3
    public void getCachedAppInstanceId(hh3 hh3Var) throws RemoteException {
        g();
        h(hh3Var, this.e.I().V());
    }

    @Override // defpackage.eh3
    public void getConditionalUserProperties(String str, String str2, hh3 hh3Var) throws RemoteException {
        g();
        this.e.a().z(new l9(this, hh3Var, str, str2));
    }

    @Override // defpackage.eh3
    public void getCurrentScreenClass(hh3 hh3Var) throws RemoteException {
        g();
        h(hh3Var, this.e.I().W());
    }

    @Override // defpackage.eh3
    public void getCurrentScreenName(hh3 hh3Var) throws RemoteException {
        g();
        h(hh3Var, this.e.I().X());
    }

    @Override // defpackage.eh3
    public void getGmpAppId(hh3 hh3Var) throws RemoteException {
        String str;
        g();
        m6 I = this.e.I();
        if (I.a.O() != null) {
            str = I.a.O();
        } else {
            try {
                str = bp3.b(I.a.f(), "google_app_id", I.a.R());
            } catch (IllegalStateException e) {
                I.a.b().r().b("getGoogleAppId failed with exception", e);
                str = null;
            }
        }
        h(hh3Var, str);
    }

    @Override // defpackage.eh3
    public void getMaxUserProperties(String str, hh3 hh3Var) throws RemoteException {
        g();
        this.e.I().Q(str);
        g();
        this.e.N().H(hh3Var, 25);
    }

    @Override // defpackage.eh3
    public void getTestFlag(hh3 hh3Var, int i) throws RemoteException {
        g();
        if (i == 0) {
            this.e.N().J(hh3Var, this.e.I().Y());
            return;
        }
        if (i == 1) {
            this.e.N().I(hh3Var, this.e.I().U().longValue());
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.e.N().H(hh3Var, this.e.I().T().intValue());
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.e.N().D(hh3Var, this.e.I().R().booleanValue());
                return;
            }
        }
        k9 N = this.e.N();
        double doubleValue = this.e.I().S().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", doubleValue);
        try {
            hh3Var.a(bundle);
        } catch (RemoteException e) {
            N.a.b().w().b("Error returning double value to wrapper", e);
        }
    }

    @Override // defpackage.eh3
    public void getUserProperties(String str, String str2, boolean z, hh3 hh3Var) throws RemoteException {
        g();
        this.e.a().z(new f8(this, hh3Var, str, str2, z));
    }

    @Override // defpackage.eh3
    public void initForTests(Map map) throws RemoteException {
        g();
    }

    @Override // defpackage.eh3
    public void initialize(ix0 ix0Var, zzcl zzclVar, long j) throws RemoteException {
        n4 n4Var = this.e;
        if (n4Var == null) {
            this.e = n4.H((Context) kw1.l((Context) rp1.h(ix0Var)), zzclVar, Long.valueOf(j));
        } else {
            n4Var.b().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // defpackage.eh3
    public void isDataCollectionEnabled(hh3 hh3Var) throws RemoteException {
        g();
        this.e.a().z(new m9(this, hh3Var));
    }

    @Override // defpackage.eh3
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        g();
        this.e.I().s(str, str2, bundle, z, z2, j);
    }

    @Override // defpackage.eh3
    public void logEventAndBundle(String str, String str2, Bundle bundle, hh3 hh3Var, long j) throws RemoteException {
        g();
        kw1.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.e.a().z(new f7(this, hh3Var, new zzaw(str2, new zzau(bundle), "app", j), str));
    }

    @Override // defpackage.eh3
    public void logHealthData(int i, String str, ix0 ix0Var, ix0 ix0Var2, ix0 ix0Var3) throws RemoteException {
        g();
        this.e.b().F(i, true, false, str, ix0Var == null ? null : rp1.h(ix0Var), ix0Var2 == null ? null : rp1.h(ix0Var2), ix0Var3 != null ? rp1.h(ix0Var3) : null);
    }

    @Override // defpackage.eh3
    public void onActivityCreated(ix0 ix0Var, Bundle bundle, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivityCreated((Activity) rp1.h(ix0Var), bundle);
        }
    }

    @Override // defpackage.eh3
    public void onActivityDestroyed(ix0 ix0Var, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivityDestroyed((Activity) rp1.h(ix0Var));
        }
    }

    @Override // defpackage.eh3
    public void onActivityPaused(ix0 ix0Var, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivityPaused((Activity) rp1.h(ix0Var));
        }
    }

    @Override // defpackage.eh3
    public void onActivityResumed(ix0 ix0Var, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivityResumed((Activity) rp1.h(ix0Var));
        }
    }

    @Override // defpackage.eh3
    public void onActivitySaveInstanceState(ix0 ix0Var, hh3 hh3Var, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        Bundle bundle = new Bundle();
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivitySaveInstanceState((Activity) rp1.h(ix0Var), bundle);
        }
        try {
            hh3Var.a(bundle);
        } catch (RemoteException e) {
            this.e.b().w().b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // defpackage.eh3
    public void onActivityStarted(ix0 ix0Var, long j) throws RemoteException {
        g();
        if (this.e.I().c != null) {
            this.e.I().p();
        }
    }

    @Override // defpackage.eh3
    public void onActivityStopped(ix0 ix0Var, long j) throws RemoteException {
        g();
        if (this.e.I().c != null) {
            this.e.I().p();
        }
    }

    @Override // defpackage.eh3
    public void performAction(Bundle bundle, hh3 hh3Var, long j) throws RemoteException {
        g();
        hh3Var.a(null);
    }

    @Override // defpackage.eh3
    public void registerOnMeasurementEventListener(jh3 jh3Var) throws RemoteException {
        an3 an3Var;
        g();
        synchronized (this.f) {
            try {
                an3Var = (an3) this.f.get(Integer.valueOf(jh3Var.d()));
                if (an3Var == null) {
                    an3Var = new o9(this, jh3Var);
                    this.f.put(Integer.valueOf(jh3Var.d()), an3Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e.I().x(an3Var);
    }

    @Override // defpackage.eh3
    public void resetAnalyticsData(long j) throws RemoteException {
        g();
        this.e.I().y(j);
    }

    @Override // defpackage.eh3
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        g();
        if (bundle == null) {
            this.e.b().r().a("Conditional user property must not be null");
        } else {
            this.e.I().E(bundle, j);
        }
    }

    @Override // defpackage.eh3
    public void setConsent(final Bundle bundle, final long j) throws RemoteException {
        g();
        final m6 I = this.e.I();
        I.a.a().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.m5
            @Override // java.lang.Runnable
            public final void run() {
                m6 m6Var = m6.this;
                Bundle bundle2 = bundle;
                long j2 = j;
                if (TextUtils.isEmpty(m6Var.a.B().t())) {
                    m6Var.F(bundle2, 0, j2);
                } else {
                    m6Var.a.b().x().a("Using developer consent only; google app id found");
                }
            }
        });
    }

    @Override // defpackage.eh3
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        g();
        this.e.I().F(bundle, -20, j);
    }

    @Override // defpackage.eh3
    public void setCurrentScreen(ix0 ix0Var, String str, String str2, long j) throws RemoteException {
        g();
        this.e.K().D((Activity) rp1.h(ix0Var), str, str2);
    }

    @Override // defpackage.eh3
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        g();
        m6 I = this.e.I();
        I.i();
        I.a.a().z(new i6(I, z));
    }

    @Override // defpackage.eh3
    public void setDefaultEventParameters(Bundle bundle) {
        g();
        final m6 I = this.e.I();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        I.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.n5
            @Override // java.lang.Runnable
            public final void run() {
                m6.this.q(bundle2);
            }
        });
    }

    @Override // defpackage.eh3
    public void setEventInterceptor(jh3 jh3Var) throws RemoteException {
        g();
        n9 n9Var = new n9(this, jh3Var);
        if (this.e.a().C()) {
            this.e.I().H(n9Var);
        } else {
            this.e.a().z(new e9(this, n9Var));
        }
    }

    @Override // defpackage.eh3
    public void setInstanceIdProvider(lh3 lh3Var) throws RemoteException {
        g();
    }

    @Override // defpackage.eh3
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        g();
        this.e.I().I(Boolean.valueOf(z));
    }

    @Override // defpackage.eh3
    public void setMinimumSessionDuration(long j) throws RemoteException {
        g();
    }

    @Override // defpackage.eh3
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        g();
        m6 I = this.e.I();
        I.a.a().z(new r5(I, j));
    }

    @Override // defpackage.eh3
    public void setUserId(final String str, long j) throws RemoteException {
        g();
        final m6 I = this.e.I();
        if (str != null && TextUtils.isEmpty(str)) {
            I.a.b().w().a("User ID must be non-empty or null");
        } else {
            I.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.o5
                @Override // java.lang.Runnable
                public final void run() {
                    m6 m6Var = m6.this;
                    if (m6Var.a.B().w(str)) {
                        m6Var.a.B().v();
                    }
                }
            });
            I.L(null, "_id", str, true, j);
        }
    }

    @Override // defpackage.eh3
    public void setUserProperty(String str, String str2, ix0 ix0Var, boolean z, long j) throws RemoteException {
        g();
        this.e.I().L(str, str2, rp1.h(ix0Var), z, j);
    }

    @Override // defpackage.eh3
    public void unregisterOnMeasurementEventListener(jh3 jh3Var) throws RemoteException {
        an3 an3Var;
        g();
        synchronized (this.f) {
            an3Var = (an3) this.f.remove(Integer.valueOf(jh3Var.d()));
        }
        if (an3Var == null) {
            an3Var = new o9(this, jh3Var);
        }
        this.e.I().N(an3Var);
    }
}
