package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class u extends m {
    final /* synthetic */ b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(b bVar, int i, Bundle bundle) {
        super(bVar, i, bundle);
        this.g = bVar;
    }

    @Override // com.google.android.gms.common.internal.m
    protected final void f(ConnectionResult connectionResult) {
        if (this.g.s() && b.g0(this.g)) {
            b.c0(this.g, 16);
        } else {
            this.g.p.a(connectionResult);
            this.g.K(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.internal.m
    protected final boolean g() {
        this.g.p.a(ConnectionResult.q);
        return true;
    }
}
