package com.google.android.gms.auth.api.signin;

import android.content.Context;
import android.content.Intent;
import defpackage.c6;
import defpackage.gz2;
import defpackage.ky0;
import defpackage.lq3;
import defpackage.pz2;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class a {
    public static b a(Context context, GoogleSignInOptions googleSignInOptions) {
        return new b(context, (GoogleSignInOptions) x42.l(googleSignInOptions));
    }

    public static gz2 b(Intent intent) {
        ky0 f = lq3.f(intent);
        GoogleSignInAccount a = f.a();
        return (!f.c0().q0() || a == null) ? pz2.d(c6.a(f.c0())) : pz2.e(a);
    }
}
