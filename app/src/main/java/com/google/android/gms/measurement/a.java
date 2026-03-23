package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.m6;
import com.google.android.gms.measurement.internal.n4;
import defpackage.kw1;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class a extends c {
    private final n4 a;
    private final m6 b;

    public a(n4 n4Var) {
        super(null);
        kw1.l(n4Var);
        this.a = n4Var;
        this.b = n4Var.I();
    }

    @Override // defpackage.vo3
    public final long b() {
        return this.a.N().r0();
    }

    @Override // defpackage.vo3
    public final String e() {
        return this.b.V();
    }

    @Override // defpackage.vo3
    public final String f() {
        return this.b.W();
    }

    @Override // defpackage.vo3
    public final String j() {
        return this.b.X();
    }

    @Override // defpackage.vo3
    public final String k() {
        return this.b.V();
    }

    @Override // defpackage.vo3
    public final int l(String str) {
        this.b.Q(str);
        return 25;
    }

    @Override // defpackage.vo3
    public final List m(String str, String str2) {
        return this.b.Z(str, str2);
    }

    @Override // defpackage.vo3
    public final Map n(String str, String str2, boolean z) {
        return this.b.a0(str, str2, z);
    }

    @Override // defpackage.vo3
    public final void o(Bundle bundle) {
        this.b.D(bundle);
    }

    @Override // defpackage.vo3
    public final void p(String str, String str2, Bundle bundle) {
        this.b.r(str, str2, bundle);
    }

    @Override // defpackage.vo3
    public final void q(String str) {
        this.a.y().l(str, this.a.c().b());
    }

    @Override // defpackage.vo3
    public final void r(String str, String str2, Bundle bundle) {
        this.a.I().o(str, str2, bundle);
    }

    @Override // defpackage.vo3
    public final void s(String str) {
        this.a.y().m(str, this.a.c().b());
    }
}
