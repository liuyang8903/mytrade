package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.m6;
import com.google.android.gms.measurement.internal.n4;
import defpackage.x42;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class a extends c {
    private final n4 a;
    private final m6 b;

    public a(n4 n4Var) {
        super(null);
        x42.l(n4Var);
        this.a = n4Var;
        this.b = n4Var.I();
    }

    @Override // defpackage.y44
    public final long b() {
        return this.a.N().r0();
    }

    @Override // defpackage.y44
    public final String e() {
        return this.b.V();
    }

    @Override // defpackage.y44
    public final String f() {
        return this.b.W();
    }

    @Override // defpackage.y44
    public final String j() {
        return this.b.X();
    }

    @Override // defpackage.y44
    public final String k() {
        return this.b.V();
    }

    @Override // defpackage.y44
    public final int l(String str) {
        this.b.Q(str);
        return 25;
    }

    @Override // defpackage.y44
    public final List m(String str, String str2) {
        return this.b.Z(str, str2);
    }

    @Override // defpackage.y44
    public final Map n(String str, String str2, boolean z) {
        return this.b.a0(str, str2, z);
    }

    @Override // defpackage.y44
    public final void o(Bundle bundle) {
        this.b.D(bundle);
    }

    @Override // defpackage.y44
    public final void p(String str, String str2, Bundle bundle) {
        this.b.r(str, str2, bundle);
    }

    @Override // defpackage.y44
    public final void q(String str) {
        this.a.y().l(str, this.a.c().b());
    }

    @Override // defpackage.y44
    public final void r(String str, String str2, Bundle bundle) {
        this.a.I().o(str, str2, bundle);
    }

    @Override // defpackage.y44
    public final void s(String str) {
        this.a.y().m(str, this.a.c().b());
    }
}
