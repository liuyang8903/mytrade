package com.google.android.gms.measurement.internal;

import defpackage.uw3;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class f4 implements uw3 {
    final /* synthetic */ h4 a;

    f4(h4 h4Var) {
        this.a = h4Var;
    }

    @Override // defpackage.uw3
    public final void a(int i, String str, List list, boolean z, boolean z2) {
        int i2 = i - 1;
        h3 u = i2 != 0 ? i2 != 1 ? i2 != 3 ? i2 != 4 ? this.a.a.b().u() : z ? this.a.a.b().y() : !z2 ? this.a.a.b().x() : this.a.a.b().w() : this.a.a.b().v() : z ? this.a.a.b().t() : !z2 ? this.a.a.b().s() : this.a.a.b().r() : this.a.a.b().q();
        int size = list.size();
        if (size == 1) {
            u.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            u.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            u.a(str);
        } else {
            u.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
