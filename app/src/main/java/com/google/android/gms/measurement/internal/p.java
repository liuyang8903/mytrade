package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import defpackage.x42;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class p {
    final String a;
    final String b;
    final String c;
    final long d;
    final long e;
    final zzau f;

    p(n4 n4Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzau zzauVar;
        x42.f(str2);
        x42.f(str3);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            n4Var.b().w().b("Event created with reverse previous/current timestamps. appId", j3.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzauVar = new zzau(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    n4Var.b().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object o = n4Var.N().o(next, bundle2.get(next));
                    if (o == null) {
                        n4Var.b().w().b("Param value can't be null", n4Var.D().e(next));
                        it.remove();
                    } else {
                        n4Var.N().C(bundle2, next, o);
                    }
                }
            }
            zzauVar = new zzau(bundle2);
        }
        this.f = zzauVar;
    }

    final p a(n4 n4Var, long j) {
        return new p(n4Var, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        return "Event{appId='" + this.a + "', name='" + this.b + "', params=" + this.f.toString() + "}";
    }

    private p(n4 n4Var, String str, String str2, String str3, long j, long j2, zzau zzauVar) {
        x42.f(str2);
        x42.f(str3);
        x42.l(zzauVar);
        this.a = str2;
        this.b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            n4Var.b().w().c("Event created with reverse previous/current timestamps. appId, name", j3.z(str2), j3.z(str3));
        }
        this.f = zzauVar;
    }
}
