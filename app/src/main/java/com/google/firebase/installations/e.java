package com.google.firebase.installations;

import defpackage.f22;
import defpackage.iz2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class e implements h {
    private final i a;
    private final iz2 b;

    public e(i iVar, iz2 iz2Var) {
        this.a = iVar;
        this.b = iz2Var;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(f22 f22Var) {
        if (!f22Var.k() || this.a.f(f22Var)) {
            return false;
        }
        this.b.c(g.a().b(f22Var.b()).d(f22Var.c()).c(f22Var.h()).a());
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        this.b.d(exc);
        return true;
    }
}
