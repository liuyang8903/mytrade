package com.google.firebase.installations;

import defpackage.dn2;
import defpackage.zt1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class e implements h {
    private final i a;
    private final dn2 b;

    public e(i iVar, dn2 dn2Var) {
        this.a = iVar;
        this.b = dn2Var;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(zt1 zt1Var) {
        if (!zt1Var.k() || this.a.f(zt1Var)) {
            return false;
        }
        this.b.c(g.a().b(zt1Var.b()).d(zt1Var.c()).c(zt1Var.h()).a());
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        this.b.d(exc);
        return true;
    }
}
