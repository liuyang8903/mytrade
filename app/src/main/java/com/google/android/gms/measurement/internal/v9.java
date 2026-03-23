package com.google.android.gms.measurement.internal;

import defpackage.hm3;
import defpackage.oj3;
import defpackage.su3;
import defpackage.wj3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class v9 extends u9 {
    private final wj3 g;
    final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v9(b bVar, String str, int i, wj3 wj3Var) {
        super(str, i);
        this.h = bVar;
        this.g = wj3Var;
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

    final boolean k(Long l, Long l2, hm3 hm3Var, boolean z) {
        su3.c();
        boolean B = this.h.a.z().B(this.a, z2.W);
        boolean F = this.g.F();
        boolean G = this.g.G();
        boolean H = this.g.H();
        boolean z2 = F || G || H;
        Boolean bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (z && !z2) {
            this.h.a.b().v().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), this.g.I() ? Integer.valueOf(this.g.z()) : null);
            return true;
        }
        oj3 A = this.g.A();
        boolean F2 = A.F();
        if (hm3Var.P()) {
            if (A.H()) {
                bool = u9.j(u9.h(hm3Var.A(), A.B()), F2);
            } else {
                this.h.a.b().w().b("No number filter for long property. property", this.h.a.D().f(hm3Var.E()));
            }
        } else if (hm3Var.O()) {
            if (A.H()) {
                bool = u9.j(u9.g(hm3Var.z(), A.B()), F2);
            } else {
                this.h.a.b().w().b("No number filter for double property. property", this.h.a.D().f(hm3Var.E()));
            }
        } else if (!hm3Var.R()) {
            this.h.a.b().w().b("User property has no value, property", this.h.a.D().f(hm3Var.E()));
        } else if (A.J()) {
            bool = u9.j(u9.f(hm3Var.F(), A.C(), this.h.a.b()), F2);
        } else if (!A.H()) {
            this.h.a.b().w().b("No string or number filter defined. property", this.h.a.D().f(hm3Var.E()));
        } else if (g9.N(hm3Var.F())) {
            bool = u9.j(u9.i(hm3Var.F(), A.B()), F2);
        } else {
            this.h.a.b().w().c("Invalid user property value for Numeric number filter. property, value", this.h.a.D().f(hm3Var.E()), hm3Var.F());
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
        if (bool.booleanValue() && z2 && hm3Var.Q()) {
            long B2 = hm3Var.B();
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
