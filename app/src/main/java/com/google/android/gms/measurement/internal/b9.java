package com.google.android.gms.measurement.internal;

import defpackage.hl3;
import defpackage.kw1;
import defpackage.pr3;
import defpackage.yl3;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class b9 {
    yl3 a;
    List b;
    List c;
    long d;
    final /* synthetic */ d9 e;

    /* synthetic */ b9(d9 d9Var, pr3 pr3Var) {
        this.e = d9Var;
    }

    private static final long b(hl3 hl3Var) {
        return ((hl3Var.C() / 1000) / 60) / 60;
    }

    public final boolean a(long j, hl3 hl3Var) {
        kw1.l(hl3Var);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (!this.c.isEmpty() && b((hl3) this.c.get(0)) != b(hl3Var)) {
            return false;
        }
        long h = this.d + hl3Var.h();
        this.e.U();
        if (h >= Math.max(0, ((Integer) z2.j.a(null)).intValue())) {
            return false;
        }
        this.d = h;
        this.c.add(hl3Var);
        this.b.add(Long.valueOf(j));
        int size = this.c.size();
        this.e.U();
        return size < Math.max(1, ((Integer) z2.k.a(null)).intValue());
    }
}
