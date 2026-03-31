package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import defpackage.u44;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class l6 implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ m6 m;

    /* synthetic */ l6(m6 m6Var, u44 u44Var) {
        this.m = m6Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        l6 l6Var;
        n4 n4Var;
        Intent intent;
        try {
            try {
                this.m.a.b().v().a("onActivityCreated");
                intent = activity.getIntent();
            } catch (RuntimeException e) {
                e = e;
                l6Var = this;
            } catch (Throwable th) {
                th = th;
                l6Var = this;
                l6Var.m.a.K().y(activity, bundle);
                throw th;
            }
            if (intent == null) {
                n4Var = this.m.a;
            } else {
                Uri data = intent.getData();
                if (data == null || !data.isHierarchical()) {
                    n4Var = this.m.a;
                } else {
                    this.m.a.N();
                    String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                    String str = ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto";
                    String queryParameter = data.getQueryParameter("referrer");
                    l6Var = this;
                    try {
                        this.m.a.a().z(new k6(l6Var, bundle == null, data, str, queryParameter));
                        n4Var = l6Var.m.a;
                    } catch (RuntimeException e2) {
                        e = e2;
                        l6Var.m.a.b().r().b("Throwable caught in onActivityCreated", e);
                        n4Var = l6Var.m.a;
                        n4Var.K().y(activity, bundle);
                    }
                }
            }
            n4Var.K().y(activity, bundle);
        } catch (Throwable th2) {
            th = th2;
            l6Var.m.a.K().y(activity, bundle);
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.m.a.K().z(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.m.a.K().A(activity);
        o8 M = this.m.a.M();
        M.a.a().z(new h8(M, M.a.c().b()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        o8 M = this.m.a.M();
        M.a.a().z(new g8(M, M.a.c().b()));
        this.m.a.K().B(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.m.a.K().C(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
