package androidx.work;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.c;
import defpackage.dt0;
import defpackage.k61;
import defpackage.lv0;
import defpackage.mc1;
import defpackage.yk3;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class Worker extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k61.e(context, "context");
        k61.e(workerParameters, "workerParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dt0 s(Worker worker) {
        return worker.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c.a t(Worker worker) {
        return worker.q();
    }

    @Override // androidx.work.c
    public mc1 c() {
        mc1 e;
        Executor b = b();
        k61.d(b, "getBackgroundExecutor(...)");
        e = yk3.e(b, new lv0() { // from class: qk3
            @Override // defpackage.lv0
            public final Object invoke() {
                dt0 s;
                s = Worker.s(Worker.this);
                return s;
            }
        });
        return e;
    }

    @Override // androidx.work.c
    public final mc1 m() {
        mc1 e;
        Executor b = b();
        k61.d(b, "getBackgroundExecutor(...)");
        e = yk3.e(b, new lv0() { // from class: pk3
            @Override // defpackage.lv0
            public final Object invoke() {
                c.a t;
                t = Worker.t(Worker.this);
                return t;
            }
        });
        return e;
    }

    public abstract c.a q();

    public dt0 r() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}
