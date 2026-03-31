package defpackage;

import com.google.android.gms.common.api.Status;
import defpackage.x12;
import defpackage.y12;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class vo3 implements x12.a {
    final /* synthetic */ x12 a;
    final /* synthetic */ iz2 b;
    final /* synthetic */ y12.a c;
    final /* synthetic */ ap3 d;

    vo3(x12 x12Var, iz2 iz2Var, y12.a aVar, ap3 ap3Var) {
        this.a = x12Var;
        this.b = iz2Var;
        this.c = aVar;
        this.d = ap3Var;
    }

    @Override // x12.a
    public final void a(Status status) {
        if (!status.q0()) {
            this.b.b(c6.a(status));
        } else {
            this.b.c(this.c.a(this.a.b(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
