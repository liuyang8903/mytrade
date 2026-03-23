package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class tr3 extends vr3 {
    /* synthetic */ tr3(rr3 rr3Var) {
        super(null);
    }

    @Override // defpackage.vr3
    final void a(Object obj, long j) {
        ((hr3) qt3.k(obj, j)).b();
    }

    @Override // defpackage.vr3
    final void b(Object obj, Object obj2, long j) {
        hr3 hr3Var = (hr3) qt3.k(obj, j);
        hr3 hr3Var2 = (hr3) qt3.k(obj2, j);
        int size = hr3Var.size();
        int size2 = hr3Var2.size();
        if (size > 0 && size2 > 0) {
            if (!hr3Var.c()) {
                hr3Var = hr3Var.j(size2 + size);
            }
            hr3Var.addAll(hr3Var2);
        }
        if (size > 0) {
            hr3Var2 = hr3Var;
        }
        qt3.x(obj, j, hr3Var2);
    }
}
