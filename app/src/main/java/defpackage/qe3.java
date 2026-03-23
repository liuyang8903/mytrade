package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class qe3 implements Runnable {
    final /* synthetic */ l61 m;
    final /* synthetic */ String n;
    final /* synthetic */ ug3 o;

    qe3(ug3 ug3Var, l61 l61Var, String str) {
        this.m = l61Var;
        this.n = str;
        this.o = ug3Var;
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
        ug3 ug3Var = this.o;
        i = ug3Var.b;
        if (i > 0) {
            l61 l61Var = this.m;
            bundle = ug3Var.c;
            if (bundle != null) {
                String str = this.n;
                bundle3 = ug3Var.c;
                bundle2 = bundle3.getBundle(str);
            } else {
                bundle2 = null;
            }
            l61Var.f(bundle2);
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
