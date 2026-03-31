package com.google.android.gms.auth.api.signin;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.dynamite.DynamiteModule;
import defpackage.b6;
import defpackage.gz2;
import defpackage.i9;
import defpackage.lq3;
import defpackage.sx0;
import defpackage.y12;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class b extends sx0 {
    private static final f k = new f(null);
    static int l = 1;

    b(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, i9.b, googleSignInOptions, new sx0.a.C0182a().b(new b6()).a());
    }

    private final synchronized int t() {
        int i;
        try {
            i = l;
            if (i == 1) {
                Context i2 = i();
                com.google.android.gms.common.a m = com.google.android.gms.common.a.m();
                int h = m.h(i2, com.google.android.gms.common.d.a);
                if (h == 0) {
                    i = 4;
                    l = 4;
                } else if (m.b(i2, h, null) != null || DynamiteModule.a(i2, "com.google.android.gms.auth.api.fallback") == 0) {
                    i = 2;
                    l = 2;
                } else {
                    i = 3;
                    l = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    public Intent q() {
        Context i = i();
        int t = t();
        int i2 = t - 1;
        if (t != 0) {
            return i2 != 2 ? i2 != 3 ? lq3.c(i, (GoogleSignInOptions) h()) : lq3.a(i, (GoogleSignInOptions) h()) : lq3.b(i, (GoogleSignInOptions) h());
        }
        throw null;
    }

    public gz2 r() {
        return y12.b(lq3.e(b(), i(), t() == 3));
    }

    public gz2 s() {
        return y12.b(lq3.d(b(), i(), t() == 3));
    }
}
