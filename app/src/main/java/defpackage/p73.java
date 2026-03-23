package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.a;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class p73 extends d83 {
    protected final a b;

    public p73(int i, a aVar) {
        super(i);
        this.b = (a) kw1.m(aVar, "Null methods are not runnable.");
    }

    @Override // defpackage.d83
    public final void a(Status status) {
        try {
            this.b.o(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.d83
    public final void b(Exception exc) {
        try {
            this.b.o(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // defpackage.d83
    public final void c(n63 n63Var) {
        try {
            this.b.m(n63Var.v());
        } catch (RuntimeException e) {
            b(e);
        }
    }

    @Override // defpackage.d83
    public final void d(a63 a63Var, boolean z) {
        a63Var.c(this.b, z);
    }
}
