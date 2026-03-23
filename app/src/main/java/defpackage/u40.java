package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class u40 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(0);
        final /* synthetic */ boolean b;

        a(boolean z) {
            this.b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            v11.e(runnable, "runnable");
            return new Thread(runnable, (this.b ? "WM.task-" : "androidx.work-") + this.a.incrementAndGet());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements yq2 {
        b() {
        }

        @Override // defpackage.yq2
        public void a(String str) {
            v11.e(str, "label");
            uq2.c(str);
        }

        @Override // defpackage.yq2
        public void b() {
            uq2.f();
        }

        @Override // defpackage.yq2
        public void c(String str, int i) {
            v11.e(str, "methodName");
            uq2.d(str, i);
        }

        @Override // defpackage.yq2
        public void d(String str, int i) {
            v11.e(str, "methodName");
            uq2.a(str, i);
        }

        @Override // defpackage.yq2
        public boolean isEnabled() {
            return uq2.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor d(z70 z70Var) {
        q70 q70Var = z70Var != null ? (q70) z70Var.b(q70.b) : null;
        c80 c80Var = q70Var instanceof c80 ? (c80) q70Var : null;
        if (c80Var != null) {
            return jk0.a(c80Var);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor e(boolean z) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(z));
        v11.d(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yq2 f() {
        return new b();
    }
}
