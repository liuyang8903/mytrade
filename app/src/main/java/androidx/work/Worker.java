package androidx.work;

import android.content.Context;
import androidx.work.c;
import defpackage.gp0;
import defpackage.j71;
import defpackage.jr0;
import defpackage.u43;
import defpackage.v11;
import defpackage.z41;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class Worker extends c {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        a() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final gp0 b() {
            return Worker.this.p();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements jr0 {
        b() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c.a b() {
            return Worker.this.o();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        v11.e(context, "context");
        v11.e(workerParameters, "workerParams");
    }

    @Override // androidx.work.c
    public j71 c() {
        j71 e;
        Executor b2 = b();
        v11.d(b2, "backgroundExecutor");
        e = u43.e(b2, new a());
        return e;
    }

    @Override // androidx.work.c
    public final j71 m() {
        j71 e;
        Executor b2 = b();
        v11.d(b2, "backgroundExecutor");
        e = u43.e(b2, new b());
        return e;
    }

    public abstract c.a o();

    public gp0 p() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}
