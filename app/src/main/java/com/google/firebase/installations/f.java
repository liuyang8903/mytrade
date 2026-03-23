package com.google.firebase.installations;

import defpackage.dn2;
import defpackage.zt1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class f implements h {
    final dn2 a;

    public f(dn2 dn2Var) {
        this.a = dn2Var;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(zt1 zt1Var) {
        if (!zt1Var.l() && !zt1Var.k() && !zt1Var.i()) {
            return false;
        }
        this.a.e(zt1Var.d());
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        return false;
    }
}
