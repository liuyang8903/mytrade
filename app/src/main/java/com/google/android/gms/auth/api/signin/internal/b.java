package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.wp3;
import defpackage.yx0;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class b implements dd1.a {
    final /* synthetic */ SignInHubActivity a;

    /* synthetic */ b(SignInHubActivity signInHubActivity, byte[] bArr) {
        Objects.requireNonNull(signInHubActivity);
        this.a = signInHubActivity;
    }

    @Override // dd1.a
    public final /* bridge */ /* synthetic */ void b(cd1 cd1Var, Object obj) {
        SignInHubActivity signInHubActivity = this.a;
        signInHubActivity.setResult(signInHubActivity.i0(), signInHubActivity.j0());
        signInHubActivity.finish();
    }

    @Override // dd1.a
    public final cd1 c(int i, Bundle bundle) {
        return new wp3(this.a, yx0.b());
    }

    @Override // dd1.a
    public final void a(cd1 cd1Var) {
    }
}
