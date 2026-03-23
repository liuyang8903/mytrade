package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class m33 implements hn2 {
    private final nc2 a;
    private final c80 b;
    final Handler c = new Handler(Looper.getMainLooper());
    private final Executor d = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            m33.this.c.post(runnable);
        }
    }

    public m33(Executor executor) {
        nc2 nc2Var = new nc2(executor);
        this.a = nc2Var;
        this.b = jk0.b(nc2Var);
    }

    @Override // defpackage.hn2
    public c80 a() {
        return this.b;
    }

    @Override // defpackage.hn2
    public Executor b() {
        return this.d;
    }

    @Override // defpackage.hn2
    public /* synthetic */ void d(Runnable runnable) {
        gn2.a(this, runnable);
    }

    @Override // defpackage.hn2
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public nc2 c() {
        return this.a;
    }
}
