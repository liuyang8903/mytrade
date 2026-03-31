package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ii3 implements kz2 {
    private final on2 a;
    private final m90 b;
    final Handler c = new Handler(Looper.getMainLooper());
    private final Executor d = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            ii3.this.c.post(runnable);
        }
    }

    public ii3(Executor executor) {
        on2 on2Var = new on2(executor);
        this.a = on2Var;
        this.b = ym0.b(on2Var);
    }

    @Override // defpackage.kz2
    public m90 a() {
        return this.b;
    }

    @Override // defpackage.kz2
    public Executor b() {
        return this.d;
    }

    @Override // defpackage.kz2
    public /* synthetic */ void d(Runnable runnable) {
        jz2.a(this, runnable);
    }

    @Override // defpackage.kz2
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public on2 c() {
        return this.a;
    }
}
