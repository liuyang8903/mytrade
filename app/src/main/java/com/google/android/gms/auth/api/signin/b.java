package com.google.android.gms.auth.api.signin;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.dynamite.DynamiteModule;
import defpackage.a6;
import defpackage.bn2;
import defpackage.ha3;
import defpackage.l9;
import defpackage.ot0;
import defpackage.qt1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class b extends ot0 {
    private static final f k = new f(null);
    static int l = 1;

    b(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, l9.b, googleSignInOptions, new ot0.a.C0166a().b(new a6()).a());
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
            return i2 != 2 ? i2 != 3 ? ha3.c(i, (GoogleSignInOptions) h()) : ha3.a(i, (GoogleSignInOptions) h()) : ha3.b(i, (GoogleSignInOptions) h());
        }
        throw null;
    }

    public bn2 r() {
        return qt1.b(ha3.e(b(), i(), t() == 3));
    }

    public bn2 s() {
        return qt1.b(ha3.d(b(), i(), t() == 3));
    }
}
