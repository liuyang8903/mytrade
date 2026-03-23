package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import defpackage.a81;
import defpackage.s93;
import defpackage.ut0;
import defpackage.z71;
import java.util.Objects;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class b implements a81.a {
    final /* synthetic */ SignInHubActivity a;

    /* synthetic */ b(SignInHubActivity signInHubActivity, byte[] bArr) {
        Objects.requireNonNull(signInHubActivity);
        this.a = signInHubActivity;
    }

    @Override // a81.a
    public final /* bridge */ /* synthetic */ void b(z71 z71Var, Object obj) {
        SignInHubActivity signInHubActivity = this.a;
        signInHubActivity.setResult(signInHubActivity.g0(), signInHubActivity.h0());
        signInHubActivity.finish();
    }

    @Override // a81.a
    public final z71 c(int i, Bundle bundle) {
        return new s93(this.a, ut0.b());
    }

    @Override // a81.a
    public final void a(z71 z71Var) {
    }
}
