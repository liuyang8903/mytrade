package com.google.android.gms.measurement.internal;

import defpackage.c24;
import defpackage.l14;
import defpackage.s74;
import defpackage.x42;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class b9 {
    c24 a;
    List b;
    List c;
    long d;
    final /* synthetic */ d9 e;

    /* synthetic */ b9(d9 d9Var, s74 s74Var) {
        this.e = d9Var;
    }

    private static final long b(l14 l14Var) {
        return ((l14Var.C() / 1000) / 60) / 60;
    }

    public final boolean a(long j, l14 l14Var) {
        x42.l(l14Var);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (!this.c.isEmpty() && b((l14) this.c.get(0)) != b(l14Var)) {
            return false;
        }
        long h = this.d + l14Var.h();
        this.e.U();
        if (h >= Math.max(0, ((Integer) z2.j.a(null)).intValue())) {
            return false;
        }
        this.d = h;
        this.c.add(l14Var);
        this.b.add(Long.valueOf(j));
        int size = this.c.size();
        this.e.U();
        return size < Math.max(1, ((Integer) z2.k.a(null)).intValue());
    }
}
