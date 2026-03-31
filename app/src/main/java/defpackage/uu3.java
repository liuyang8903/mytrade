package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class uu3 implements Runnable {
    final /* synthetic */ kb1 m;
    final /* synthetic */ String n;
    final /* synthetic */ yw3 o;

    uu3(yw3 yw3Var, kb1 kb1Var, String str) {
        this.m = kb1Var;
        this.n = str;
        this.o = yw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        yw3 yw3Var = this.o;
        i = yw3Var.b;
        if (i > 0) {
            kb1 kb1Var = this.m;
            bundle = yw3Var.c;
            if (bundle != null) {
                String str = this.n;
                bundle3 = yw3Var.c;
                bundle2 = bundle3.getBundle(str);
            } else {
                bundle2 = null;
            }
            kb1Var.f(bundle2);
        }
        i2 = this.o.b;
        if (i2 >= 2) {
            this.m.j();
        }
        i3 = this.o.b;
        if (i3 >= 3) {
            this.m.h();
        }
        i4 = this.o.b;
        if (i4 >= 4) {
            this.m.k();
        }
        i5 = this.o.b;
        if (i5 >= 5) {
            this.m.g();
        }
    }
}
