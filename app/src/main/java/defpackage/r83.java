package defpackage;

import com.google.android.gms.common.api.Status;
import defpackage.pt1;
import defpackage.qt1;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class r83 implements pt1.a {
    final /* synthetic */ pt1 a;
    final /* synthetic */ dn2 b;
    final /* synthetic */ qt1.a c;
    final /* synthetic */ w83 d;

    r83(pt1 pt1Var, dn2 dn2Var, qt1.a aVar, w83 w83Var) {
        this.a = pt1Var;
        this.b = dn2Var;
        this.c = aVar;
        this.d = w83Var;
    }

    @Override // pt1.a
    public final void a(Status status) {
        if (!status.i0()) {
            this.b.b(b6.a(status));
        } else {
            this.b.c(this.c.a(this.a.b(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
