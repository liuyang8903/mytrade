package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xx0 {
    private final WorkDatabase a;

    public xx0(WorkDatabase workDatabase) {
        v11.e(workDatabase, "workDatabase");
        this.a = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer d(xx0 xx0Var) {
        int d;
        d = yx0.d(xx0Var.a, "next_alarm_manager_id");
        return Integer.valueOf(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer f(xx0 xx0Var, int i, int i2) {
        int d;
        d = yx0.d(xx0Var.a, "next_job_scheduler_id");
        if (i > d || d > i2) {
            yx0.e(xx0Var.a, "next_job_scheduler_id", i + 1);
        } else {
            i = d;
        }
        return Integer.valueOf(i);
    }

    public final int c() {
        Object B = this.a.B(new Callable() { // from class: wx0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer d;
                d = xx0.d(xx0.this);
                return d;
            }
        });
        v11.d(B, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        return ((Number) B).intValue();
    }

    public final int e(final int i, final int i2) {
        Object B = this.a.B(new Callable() { // from class: vx0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer f;
                f = xx0.f(xx0.this, i, i2);
                return f;
            }
        });
        v11.d(B, "workDatabase.runInTransa…d\n            }\n        )");
        return ((Number) B).intValue();
    }
}
