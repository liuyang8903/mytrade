package com.google.android.gms.auth.api.signin;

import android.content.Context;
import android.content.Intent;
import defpackage.b6;
import defpackage.bn2;
import defpackage.gu0;
import defpackage.ha3;
import defpackage.kw1;
import defpackage.mn2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a {
    public static b a(Context context, GoogleSignInOptions googleSignInOptions) {
        return new b(context, (GoogleSignInOptions) kw1.l(googleSignInOptions));
    }

    public static bn2 b(Intent intent) {
        gu0 f = ha3.f(intent);
        GoogleSignInAccount a = f.a();
        return (!f.W().i0() || a == null) ? mn2.d(b6.a(f.W())) : mn2.e(a);
    }
}
