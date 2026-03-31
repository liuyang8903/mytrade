package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.zzcl;
import defpackage.e34;
import defpackage.e54;
import defpackage.hx3;
import defpackage.lx3;
import defpackage.nx3;
import defpackage.px3;
import defpackage.qx1;
import defpackage.u11;
import defpackage.x42;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends hx3 {
    n4 e = null;
    private final Map f = new defpackage.z7();

    private final void g() {
        if (this.e == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    private final void h(lx3 lx3Var, String str) {
        g();
        this.e.N().J(lx3Var, str);
    }

    @Override // defpackage.ix3
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        g();
        this.e.y().l(str, j);
    }

    @Override // defpackage.ix3
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        g();
        this.e.I().o(str, str2, bundle);
    }

    @Override // defpackage.ix3
    public void clearMeasurementEnabled(long j) throws RemoteException {
        g();
        this.e.I().I(null);
    }

    @Override // defpackage.ix3
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        g();
        this.e.y().m(str, j);
    }

    @Override // defpackage.ix3
    public void generateEventId(lx3 lx3Var) throws RemoteException {
        g();
        long r0 = this.e.N().r0();
        g();
        this.e.N().I(lx3Var, r0);
    }

    @Override // defpackage.ix3
    public void getAppInstanceId(lx3 lx3Var) throws RemoteException {
        g();
        this.e.a().z(new j6(this, lx3Var));
    }

    @Override // defpackage.ix3
    public void getCachedAppInstanceId(lx3 lx3Var) throws RemoteException {
        g();
        h(lx3Var, this.e.I().V());
    }

    @Override // defpackage.ix3
    public void getConditionalUserProperties(String str, String str2, lx3 lx3Var) throws RemoteException {
        g();
        this.e.a().z(new l9(this, lx3Var, str, str2));
    }

    @Override // defpackage.ix3
    public void getCurrentScreenClass(lx3 lx3Var) throws RemoteException {
        g();
        h(lx3Var, this.e.I().W());
    }

    @Override // defpackage.ix3
    public void getCurrentScreenName(lx3 lx3Var) throws RemoteException {
        g();
        h(lx3Var, this.e.I().X());
    }

    @Override // defpackage.ix3
    public void getGmpAppId(lx3 lx3Var) throws RemoteException {
        String str;
        g();
        m6 I = this.e.I();
        if (I.a.O() != null) {
            str = I.a.O();
        } else {
            try {
                str = e54.b(I.a.f(), "google_app_id", I.a.R());
            } catch (IllegalStateException e) {
                I.a.b().r().b("getGoogleAppId failed with exception", e);
                str = null;
            }
        }
        h(lx3Var, str);
    }

    @Override // defpackage.ix3
    public void getMaxUserProperties(String str, lx3 lx3Var) throws RemoteException {
        g();
        this.e.I().Q(str);
        g();
        this.e.N().H(lx3Var, 25);
    }

    @Override // defpackage.ix3
    public void getTestFlag(lx3 lx3Var, int i) throws RemoteException {
        g();
        if (i == 0) {
            this.e.N().J(lx3Var, this.e.I().Y());
            return;
        }
        if (i == 1) {
            this.e.N().I(lx3Var, this.e.I().U().longValue());
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.e.N().H(lx3Var, this.e.I().T().intValue());
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.e.N().D(lx3Var, this.e.I().R().booleanValue());
                return;
            }
        }
        k9 N = this.e.N();
        double doubleValue = this.e.I().S().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", doubleValue);
        try {
            lx3Var.a(bundle);
        } catch (RemoteException e) {
            N.a.b().w().b("Error returning double value to wrapper", e);
        }
    }

    @Override // defpackage.ix3
    public void getUserProperties(String str, String str2, boolean z, lx3 lx3Var) throws RemoteException {
        g();
        this.e.a().z(new f8(this, lx3Var, str, str2, z));
    }

    @Override // defpackage.ix3
    public void initForTests(Map map) throws RemoteException {
        g();
    }

    @Override // defpackage.ix3
    public void initialize(u11 u11Var, zzcl zzclVar, long j) throws RemoteException {
        n4 n4Var = this.e;
        if (n4Var == null) {
            this.e = n4.H((Context) x42.l((Context) qx1.h(u11Var)), zzclVar, Long.valueOf(j));
        } else {
            n4Var.b().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // defpackage.ix3
    public void isDataCollectionEnabled(lx3 lx3Var) throws RemoteException {
        g();
        this.e.a().z(new m9(this, lx3Var));
    }

    @Override // defpackage.ix3
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        g();
        this.e.I().s(str, str2, bundle, z, z2, j);
    }

    @Override // defpackage.ix3
    public void logEventAndBundle(String str, String str2, Bundle bundle, lx3 lx3Var, long j) throws RemoteException {
        g();
        x42.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.e.a().z(new f7(this, lx3Var, new zzaw(str2, new zzau(bundle), "app", j), str));
    }

    @Override // defpackage.ix3
    public void logHealthData(int i, String str, u11 u11Var, u11 u11Var2, u11 u11Var3) throws RemoteException {
        g();
        this.e.b().F(i, true, false, str, u11Var == null ? null : qx1.h(u11Var), u11Var2 == null ? null : qx1.h(u11Var2), u11Var3 != null ? qx1.h(u11Var3) : null);
    }

    @Override // defpackage.ix3
    public void onActivityCreated(u11 u11Var, Bundle bundle, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivityCreated((Activity) qx1.h(u11Var), bundle);
        }
    }

    @Override // defpackage.ix3
    public void onActivityDestroyed(u11 u11Var, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivityDestroyed((Activity) qx1.h(u11Var));
        }
    }

    @Override // defpackage.ix3
    public void onActivityPaused(u11 u11Var, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivityPaused((Activity) qx1.h(u11Var));
        }
    }

    @Override // defpackage.ix3
    public void onActivityResumed(u11 u11Var, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivityResumed((Activity) qx1.h(u11Var));
        }
    }

    @Override // defpackage.ix3
    public void onActivitySaveInstanceState(u11 u11Var, lx3 lx3Var, long j) throws RemoteException {
        g();
        l6 l6Var = this.e.I().c;
        Bundle bundle = new Bundle();
        if (l6Var != null) {
            this.e.I().p();
            l6Var.onActivitySaveInstanceState((Activity) qx1.h(u11Var), bundle);
        }
        try {
            lx3Var.a(bundle);
        } catch (RemoteException e) {
            this.e.b().w().b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // defpackage.ix3
    public void onActivityStarted(u11 u11Var, long j) throws RemoteException {
        g();
        if (this.e.I().c != null) {
            this.e.I().p();
        }
    }

    @Override // defpackage.ix3
    public void onActivityStopped(u11 u11Var, long j) throws RemoteException {
        g();
        if (this.e.I().c != null) {
            this.e.I().p();
        }
    }

    @Override // defpackage.ix3
    public void performAction(Bundle bundle, lx3 lx3Var, long j) throws RemoteException {
        g();
        lx3Var.a(null);
    }

    @Override // defpackage.ix3
    public void registerOnMeasurementEventListener(nx3 nx3Var) throws RemoteException {
        e34 e34Var;
        g();
        synchronized (this.f) {
            try {
                e34Var = (e34) this.f.get(Integer.valueOf(nx3Var.d()));
                if (e34Var == null) {
                    e34Var = new o9(this, nx3Var);
                    this.f.put(Integer.valueOf(nx3Var.d()), e34Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e.I().x(e34Var);
    }

    @Override // defpackage.ix3
    public void resetAnalyticsData(long j) throws RemoteException {
        g();
        this.e.I().y(j);
    }

    @Override // defpackage.ix3
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        g();
        if (bundle == null) {
            this.e.b().r().a("Conditional user property must not be null");
        } else {
            this.e.I().E(bundle, j);
        }
    }

    @Override // defpackage.ix3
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

    @Override // defpackage.ix3
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        g();
        this.e.I().F(bundle, -20, j);
    }

    @Override // defpackage.ix3
    public void setCurrentScreen(u11 u11Var, String str, String str2, long j) throws RemoteException {
        g();
        this.e.K().D((Activity) qx1.h(u11Var), str, str2);
    }

    @Override // defpackage.ix3
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        g();
        m6 I = this.e.I();
        I.i();
        I.a.a().z(new i6(I, z));
    }

    @Override // defpackage.ix3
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

    @Override // defpackage.ix3
    public void setEventInterceptor(nx3 nx3Var) throws RemoteException {
        g();
        n9 n9Var = new n9(this, nx3Var);
        if (this.e.a().C()) {
            this.e.I().H(n9Var);
        } else {
            this.e.a().z(new e9(this, n9Var));
        }
    }

    @Override // defpackage.ix3
    public void setInstanceIdProvider(px3 px3Var) throws RemoteException {
        g();
    }

    @Override // defpackage.ix3
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        g();
        this.e.I().I(Boolean.valueOf(z));
    }

    @Override // defpackage.ix3
    public void setMinimumSessionDuration(long j) throws RemoteException {
        g();
    }

    @Override // defpackage.ix3
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        g();
        m6 I = this.e.I();
        I.a.a().z(new r5(I, j));
    }

    @Override // defpackage.ix3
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

    @Override // defpackage.ix3
    public void setUserProperty(String str, String str2, u11 u11Var, boolean z, long j) throws RemoteException {
        g();
        this.e.I().L(str, str2, qx1.h(u11Var), z, j);
    }

    @Override // defpackage.ix3
    public void unregisterOnMeasurementEventListener(nx3 nx3Var) throws RemoteException {
        e34 e34Var;
        g();
        synchronized (this.f) {
            e34Var = (e34) this.f.remove(Integer.valueOf(nx3Var.d()));
        }
        if (e34Var == null) {
            e34Var = new o9(this, nx3Var);
        }
        this.e.I().N(e34Var);
    }
}
