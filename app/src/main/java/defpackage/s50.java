package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class s50 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(0);
        final /* synthetic */ boolean b;

        a(boolean z) {
            this.b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            k61.e(runnable, "runnable");
            return new Thread(runnable, (this.b ? "WM.task-" : "androidx.work-") + this.a.incrementAndGet());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements k33 {
        b() {
        }

        @Override // defpackage.k33
        public void a(String str) {
            k61.e(str, "label");
            g33.c(str);
        }

        @Override // defpackage.k33
        public void b() {
            g33.f();
        }

        @Override // defpackage.k33
        public void c(String str, int i) {
            k61.e(str, "methodName");
            g33.d(str, i);
        }

        @Override // defpackage.k33
        public void d(String str, int i) {
            k61.e(str, "methodName");
            g33.a(str, i);
        }

        @Override // defpackage.k33
        public boolean isEnabled() {
            return g33.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor d(f90 f90Var) {
        v80 v80Var = f90Var != null ? (v80) f90Var.c(v80.b) : null;
        m90 m90Var = v80Var instanceof m90 ? (m90) v80Var : null;
        if (m90Var != null) {
            return ym0.a(m90Var);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor e(boolean z) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(z));
        k61.d(newFixedThreadPool, "newFixedThreadPool(...)");
        return newFixedThreadPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k33 f() {
        return new b();
    }
}
