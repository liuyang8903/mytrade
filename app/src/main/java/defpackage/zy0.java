package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zy0 extends az0 implements yd0 {
    private final Handler o;
    private final String p;
    private final boolean q;
    private final zy0 r;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Runnable {
        final /* synthetic */ mj m;
        final /* synthetic */ zy0 n;

        public a(mj mjVar, zy0 zy0Var) {
            this.m = mjVar;
            this.n = zy0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.m.i(this.n, b83.a);
        }
    }

    private zy0(Handler handler, String str, boolean z) {
        super(null);
        this.o = handler;
        this.p = str;
        this.q = z;
        this.r = z ? this : new zy0(handler, str, true);
    }

    private final void w0(f90 f90Var, Runnable runnable) {
        x71.c(f90Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        dg0.b().m0(f90Var, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(zy0 zy0Var, Runnable runnable) {
        zy0Var.o.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 z0(zy0 zy0Var, Runnable runnable, Throwable th) {
        zy0Var.o.removeCallbacks(runnable);
        return b83.a;
    }

    @Override // defpackage.yd0
    public void E(long j, mj mjVar) {
        final a aVar = new a(mjVar, this);
        if (this.o.postDelayed(aVar, jc2.d(j, 4611686018427387903L))) {
            mjVar.f(new nv0() { // from class: xy0
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 z0;
                    z0 = zy0.z0(zy0.this, aVar, (Throwable) obj);
                    return z0;
                }
            });
        } else {
            w0(mjVar.getContext(), aVar);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zy0)) {
            return false;
        }
        zy0 zy0Var = (zy0) obj;
        return zy0Var.o == this.o && zy0Var.q == this.q;
    }

    public int hashCode() {
        return System.identityHashCode(this.o) ^ (this.q ? 1231 : 1237);
    }

    @Override // defpackage.m90
    public void m0(f90 f90Var, Runnable runnable) {
        if (this.o.post(runnable)) {
            return;
        }
        w0(f90Var, runnable);
    }

    @Override // defpackage.m90
    public boolean o0(f90 f90Var) {
        return (this.q && k61.a(Looper.myLooper(), this.o.getLooper())) ? false : true;
    }

    @Override // defpackage.m90
    public String toString() {
        String t0 = t0();
        if (t0 != null) {
            return t0;
        }
        String str = this.p;
        if (str == null) {
            str = this.o.toString();
        }
        if (!this.q) {
            return str;
        }
        return str + ".immediate";
    }

    @Override // defpackage.yd0
    public og0 w(long j, final Runnable runnable, f90 f90Var) {
        if (this.o.postDelayed(runnable, jc2.d(j, 4611686018427387903L))) {
            return new og0() { // from class: yy0
                @Override // defpackage.og0
                public final void f() {
                    zy0.y0(zy0.this, runnable);
                }
            };
        }
        w0(f90Var, runnable);
        return bw1.m;
    }

    @Override // defpackage.lg1
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public zy0 s0() {
        return this.r;
    }

    public /* synthetic */ zy0(Handler handler, String str, int i, qc0 qc0Var) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public zy0(Handler handler, String str) {
        this(handler, str, false);
    }
}
