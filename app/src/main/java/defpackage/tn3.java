package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class tn3 extends ho3 {
    protected final a b;

    public tn3(int i, a aVar) {
        super(i);
        this.b = (a) x42.m(aVar, "Null methods are not runnable.");
    }

    @Override // defpackage.ho3
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.ho3
    public final void b(Exception exc) {
        try {
            this.b.o(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.ho3
    public final void c(rm3 rm3Var) {
        try {
            this.b.m(rm3Var.v());
        } catch (RuntimeException e) {
            b(e);
        }
    }

    @Override // defpackage.ho3
    public final void d(em3 em3Var, boolean z) {
        em3Var.c(this.b, z);
    }
}
