package com.google.firebase.installations;

import defpackage.f22;
import defpackage.iz2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class f implements h {
    final iz2 a;

    public f(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(f22 f22Var) {
        if (!f22Var.l() && !f22Var.k() && !f22Var.i()) {
            return false;
        }
        this.a.e(f22Var.d());
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        return false;
    }
}
