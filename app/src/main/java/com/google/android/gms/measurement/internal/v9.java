package com.google.android.gms.measurement.internal;

import defpackage.a04;
import defpackage.l24;
import defpackage.sz3;
import defpackage.va4;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class v9 extends u9 {
    private final a04 g;
    final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v9(b bVar, String str, int i, a04 a04Var) {
        super(str, i);
        this.h = bVar;
        this.g = a04Var;
    }

    @Override // com.google.android.gms.measurement.internal.u9
    final int a() {
        return this.g.z();
    }

    @Override // com.google.android.gms.measurement.internal.u9
    final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.u9
    final boolean c() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final boolean k(Long l, Long l2, l24 l24Var, boolean z) {
        va4.c();
        boolean B = this.h.a.z().B(this.a, z2.W);
        boolean F = this.g.F();
        boolean G = this.g.G();
        boolean H = this.g.H();
        byte b = F || G || H;
        Boolean bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (z && b != true) {
            this.h.a.b().v().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), this.g.I() ? Integer.valueOf(this.g.z()) : null);
            return true;
        }
        sz3 A = this.g.A();
        boolean F2 = A.F();
        if (l24Var.P()) {
            if (A.H()) {
                bool = u9.j(u9.h(l24Var.A(), A.B()), F2);
            } else {
                this.h.a.b().w().b("No number filter for long property. property", this.h.a.D().f(l24Var.E()));
            }
        } else if (l24Var.O()) {
            if (A.H()) {
                bool = u9.j(u9.g(l24Var.z(), A.B()), F2);
            } else {
                this.h.a.b().w().b("No number filter for double property. property", this.h.a.D().f(l24Var.E()));
            }
        } else if (!l24Var.R()) {
            this.h.a.b().w().b("User property has no value, property", this.h.a.D().f(l24Var.E()));
        } else if (A.J()) {
            bool = u9.j(u9.f(l24Var.F(), A.C(), this.h.a.b()), F2);
        } else if (!A.H()) {
            this.h.a.b().w().b("No string or number filter defined. property", this.h.a.D().f(l24Var.E()));
        } else if (g9.N(l24Var.F())) {
            bool = u9.j(u9.i(l24Var.F(), A.B()), F2);
        } else {
            this.h.a.b().w().c("Invalid user property value for Numeric number filter. property, value", this.h.a.D().f(l24Var.E()), l24Var.F());
        }
        this.h.a.b().v().b("Property filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (H && !bool.booleanValue()) {
            return true;
        }
        if (!z || this.g.F()) {
            this.d = bool;
        }
        if (bool.booleanValue() && b != false && l24Var.Q()) {
            long B2 = l24Var.B();
            if (l != null) {
                B2 = l.longValue();
            }
            if (B && this.g.F() && !this.g.G() && l2 != null) {
                B2 = l2.longValue();
            }
            if (this.g.G()) {
                this.f = Long.valueOf(B2);
            } else {
                this.e = Long.valueOf(B2);
            }
        }
        return true;
    }
}
