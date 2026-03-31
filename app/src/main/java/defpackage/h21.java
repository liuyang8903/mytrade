package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class h21 {
    private final WorkDatabase a;

    public h21(WorkDatabase workDatabase) {
        k61.e(workDatabase, "workDatabase");
        this.a = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer c(h21 h21Var, int i, int i2) {
        int d;
        d = i21.d(h21Var.a, "next_job_scheduler_id");
        if (i > d || d > i2) {
            i21.e(h21Var.a, "next_job_scheduler_id", i + 1);
        } else {
            i = d;
        }
        return Integer.valueOf(i);
    }

    public final int b(final int i, final int i2) {
        Object N = this.a.N(new Callable() { // from class: g21
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer c;
                c = h21.c(h21.this, i, i2);
                return c;
            }
        });
        k61.d(N, "runInTransaction(...)");
        return ((Number) N).intValue();
    }
}
