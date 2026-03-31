package defpackage;

import androidx.work.WorkerParameters;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class di3 implements bi3 {
    private final q62 a;
    private final kz2 b;

    public di3(q62 q62Var, kz2 kz2Var) {
        k61.e(q62Var, "processor");
        k61.e(kz2Var, "workTaskExecutor");
        this.a = q62Var;
        this.b = kz2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(di3 di3Var, qs2 qs2Var, WorkerParameters.a aVar) {
        di3Var.a.o(qs2Var, aVar);
    }

    @Override // defpackage.bi3
    public void a(qs2 qs2Var, int i) {
        k61.e(qs2Var, "workSpecId");
        this.b.d(new cu2(this.a, qs2Var, false, i));
    }

    @Override // defpackage.bi3
    public /* synthetic */ void b(qs2 qs2Var) {
        ai3.b(this, qs2Var);
    }

    @Override // defpackage.bi3
    public /* synthetic */ void c(qs2 qs2Var) {
        ai3.a(this, qs2Var);
    }

    @Override // defpackage.bi3
    public /* synthetic */ void d(qs2 qs2Var, int i) {
        ai3.c(this, qs2Var, i);
    }

    @Override // defpackage.bi3
    public void e(final qs2 qs2Var, final WorkerParameters.a aVar) {
        k61.e(qs2Var, "workSpecId");
        this.b.d(new Runnable() { // from class: ci3
            @Override // java.lang.Runnable
            public final void run() {
                di3.g(di3.this, qs2Var, aVar);
            }
        });
    }
}
