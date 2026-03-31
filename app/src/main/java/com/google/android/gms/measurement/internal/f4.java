package com.google.android.gms.measurement.internal;

import defpackage.xc4;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class f4 implements xc4 {
    final /* synthetic */ h4 a;

    f4(h4 h4Var) {
        this.a = h4Var;
    }

    @Override // defpackage.xc4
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
