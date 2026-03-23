package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class q9 {
    private final n4 a;

    public q9(n4 n4Var) {
        this.a = n4Var;
    }

    final void a(String str, Bundle bundle) {
        String uri;
        this.a.a().h();
        if (this.a.o()) {
            return;
        }
        if (bundle.isEmpty()) {
            uri = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            uri = builder.build().toString();
        }
        if (TextUtils.isEmpty(uri)) {
            return;
        }
        this.a.F().u.b(uri);
        this.a.F().v.b(this.a.c().a());
    }

    final void b() {
        this.a.a().h();
        if (d()) {
            if (e()) {
                this.a.F().u.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.a.I().u("auto", "_cmpx", bundle);
            } else {
                String a = this.a.F().u.a();
                if (TextUtils.isEmpty(a)) {
                    this.a.b().t().a("Cache still valid but referrer not found");
                } else {
                    long a2 = ((this.a.F().v.a() / 3600000) - 1) * 3600000;
                    Uri parse = Uri.parse(a);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(parse.getPath(), bundle2);
                    for (String str : parse.getQueryParameterNames()) {
                        bundle2.putString(str, parse.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", a2);
                    Object obj = pair.first;
                    this.a.I().u(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                this.a.F().u.b(null);
            }
            this.a.F().v.b(0L);
        }
    }

    final void c() {
        if (d() && e()) {
            this.a.F().u.b(null);
        }
    }

    final boolean d() {
        return this.a.F().v.a() > 0;
    }

    final boolean e() {
        return d() && this.a.c().a() - this.a.F().v.a() > this.a.z().r(null, z2.S);
    }
}
