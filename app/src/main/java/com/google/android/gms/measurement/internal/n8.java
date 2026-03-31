package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import defpackage.bc4;
import defpackage.sa4;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class n8 {
    final /* synthetic */ o8 a;

    n8(o8 o8Var) {
        this.a = o8Var;
    }

    final void a() {
        this.a.h();
        if (this.a.a.F().v(this.a.a.c().a())) {
            this.a.a.F().l.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.a.a.b().v().a("Detected application was in foreground");
                c(this.a.a.c().a(), false);
            }
        }
    }

    final void b(long j, boolean z) {
        this.a.h();
        this.a.s();
        if (this.a.a.F().v(j)) {
            this.a.a.F().l.a(true);
            bc4.c();
            if (this.a.a.z().B(null, z2.u0)) {
                this.a.a.B().v();
            }
        }
        this.a.a.F().o.b(j);
        if (this.a.a.F().l.b()) {
            c(j, z);
        }
    }

    final void c(long j, boolean z) {
        this.a.h();
        if (this.a.a.o()) {
            this.a.a.F().o.b(j);
            this.a.a.b().v().b("Session started, time", Long.valueOf(this.a.a.c().b()));
            long j2 = j / 1000;
            this.a.a.I().M("auto", "_sid", Long.valueOf(j2), j);
            this.a.a.F().l.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            if (this.a.a.z().B(null, z2.b0) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.a.a.I().v("auto", "_s", j, bundle);
            sa4.c();
            if (this.a.a.z().B(null, z2.e0)) {
                String a = this.a.a.F().t.a();
                if (TextUtils.isEmpty(a)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", a);
                this.a.a.I().v("auto", "_ssr", j, bundle2);
            }
        }
    }
}
