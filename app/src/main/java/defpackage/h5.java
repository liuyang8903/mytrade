package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class h5 {
    private static final ThreadLocal j = new ThreadLocal();
    private vu0 e;
    public e i;
    private final br2 a = new br2();
    final ArrayList b = new ArrayList();
    private final b c = new b();
    private final Runnable d = new Runnable() { // from class: g5
        @Override // java.lang.Runnable
        public final void run() {
            h5.this.c.a();
        }
    };
    long f = 0;
    private boolean g = false;
    public float h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            h5.this.f = SystemClock.uptimeMillis();
            h5 h5Var = h5.this;
            h5Var.f(h5Var.f);
            if (h5.this.b.size() > 0) {
                h5.this.e.a(h5.this.d);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface c {
        boolean a(long j);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class d implements e {
        ValueAnimator.DurationScaleChangeListener a;

        public d() {
        }

        @Override // h5.e
        public boolean a() {
            boolean registerDurationScaleChangeListener;
            if (this.a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: k5
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f) {
                    h5.this.h = f;
                }
            };
            this.a = durationScaleChangeListener;
            registerDurationScaleChangeListener = ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
            return registerDurationScaleChangeListener;
        }

        @Override // h5.e
        public boolean b() {
            boolean unregisterDurationScaleChangeListener;
            unregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.a);
            this.a = null;
            return unregisterDurationScaleChangeListener;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface e {
        boolean a();

        boolean b();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class f implements vu0 {
        private final Choreographer a = Choreographer.getInstance();
        private final Looper b = Looper.myLooper();

        f() {
        }

        @Override // defpackage.vu0
        public void a(final Runnable runnable) {
            this.a.postFrameCallback(new Choreographer.FrameCallback() { // from class: l5
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    runnable.run();
                }
            });
        }

        @Override // defpackage.vu0
        public boolean b() {
            return Thread.currentThread() == this.b.getThread();
        }
    }

    public h5(vu0 vu0Var) {
        this.e = vu0Var;
    }

    private void e() {
        if (this.g) {
            for (int size = this.b.size() - 1; size >= 0; size--) {
                if (this.b.get(size) == null) {
                    this.b.remove(size);
                }
            }
            if (this.b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.i.b();
            }
            this.g = false;
        }
    }

    static h5 h() {
        ThreadLocal threadLocal = j;
        if (threadLocal.get() == null) {
            threadLocal.set(new h5(new f()));
        }
        return (h5) threadLocal.get();
    }

    private boolean i(c cVar, long j2) {
        Long l = (Long) this.a.get(cVar);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j2) {
            return false;
        }
        this.a.remove(cVar);
        return true;
    }

    void d(c cVar, long j2) {
        float durationScale;
        if (this.b.size() == 0) {
            this.e.a(this.d);
            if (Build.VERSION.SDK_INT >= 33) {
                durationScale = ValueAnimator.getDurationScale();
                this.h = durationScale;
                if (this.i == null) {
                    this.i = new d();
                }
                this.i.a();
            }
        }
        if (!this.b.contains(cVar)) {
            this.b.add(cVar);
        }
        if (j2 > 0) {
            this.a.put(cVar, Long.valueOf(SystemClock.uptimeMillis() + j2));
        }
    }

    void f(long j2) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.b.size(); i++) {
            c cVar = (c) this.b.get(i);
            if (cVar != null && i(cVar, uptimeMillis)) {
                cVar.a(j2);
            }
        }
        e();
    }

    public float g() {
        return this.h;
    }

    boolean j() {
        return this.e.b();
    }

    void k(c cVar) {
        this.a.remove(cVar);
        int indexOf = this.b.indexOf(cVar);
        if (indexOf >= 0) {
            this.b.set(indexOf, null);
            this.g = true;
        }
    }
}
