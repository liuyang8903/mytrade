package defpackage;

import androidx.work.WorkerParameters;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class h33 implements f33 {
    private final mx1 a;
    private final hn2 b;

    public h33(mx1 mx1Var, hn2 hn2Var) {
        v11.e(mx1Var, "processor");
        v11.e(hn2Var, "workTaskExecutor");
        this.a = mx1Var;
        this.b = hn2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(h33 h33Var, gh2 gh2Var, WorkerParameters.a aVar) {
        h33Var.a.p(gh2Var, aVar);
    }

    @Override // defpackage.f33
    public void a(gh2 gh2Var, int i) {
        v11.e(gh2Var, "workSpecId");
        this.b.d(new ii2(this.a, gh2Var, false, i));
    }

    @Override // defpackage.f33
    public /* synthetic */ void b(gh2 gh2Var) {
        e33.b(this, gh2Var);
    }

    @Override // defpackage.f33
    public /* synthetic */ void c(gh2 gh2Var) {
        e33.a(this, gh2Var);
    }

    @Override // defpackage.f33
    public /* synthetic */ void d(gh2 gh2Var, int i) {
        e33.c(this, gh2Var, i);
    }

    @Override // defpackage.f33
    public void e(final gh2 gh2Var, final WorkerParameters.a aVar) {
        v11.e(gh2Var, "workSpecId");
        this.b.d(new Runnable() { // from class: g33
            @Override // java.lang.Runnable
            public final void run() {
                h33.g(h33.this, gh2Var, aVar);
            }
        });
    }
}
