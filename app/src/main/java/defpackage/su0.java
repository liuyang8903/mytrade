package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class su0 extends tu0 implements ac0 {
    private volatile su0 _immediate;
    private final Handler o;
    private final String p;
    private final boolean q;
    private final su0 r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Runnable {
        final /* synthetic */ wi m;
        final /* synthetic */ su0 n;

        public a(wi wiVar, su0 su0Var) {
            this.m = wiVar;
            this.n = su0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.m.o(this.n, qu2.a);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements lr0 {
        final /* synthetic */ Runnable o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable) {
            super(1);
            this.o = runnable;
        }

        public final void a(Throwable th) {
            su0.this.o.removeCallbacks(this.o);
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((Throwable) obj);
            return qu2.a;
        }
    }

    private su0(Handler handler, String str, boolean z) {
        super(null);
        this.o = handler;
        this.p = str;
        this.q = z;
        this._immediate = z ? this : null;
        su0 su0Var = this._immediate;
        if (su0Var == null) {
            su0Var = new su0(handler, str, true);
            this._immediate = su0Var;
        }
        this.r = su0Var;
    }

    private final void m0(z70 z70Var, Runnable runnable) {
        c31.c(z70Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        ae0.b().X(z70Var, runnable);
    }

    @Override // defpackage.c80
    public void X(z70 z70Var, Runnable runnable) {
        if (this.o.post(runnable)) {
            return;
        }
        m0(z70Var, runnable);
    }

    public boolean equals(Object obj) {
        return (obj instanceof su0) && ((su0) obj).o == this.o;
    }

    @Override // defpackage.c80
    public boolean h0(z70 z70Var) {
        return (this.q && v11.a(Looper.myLooper(), this.o.getLooper())) ? false : true;
    }

    public int hashCode() {
        return System.identityHashCode(this.o);
    }

    @Override // defpackage.jb1
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public su0 j0() {
        return this.r;
    }

    @Override // defpackage.c80
    public String toString() {
        String k0 = k0();
        if (k0 != null) {
            return k0;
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

    @Override // defpackage.ac0
    public void x(long j, wi wiVar) {
        a aVar = new a(wiVar, this);
        if (this.o.postDelayed(aVar, z22.d(j, 4611686018427387903L))) {
            wiVar.k(new b(aVar));
        } else {
            m0(wiVar.e(), aVar);
        }
    }

    public /* synthetic */ su0(Handler handler, String str, int i, sa0 sa0Var) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public su0(Handler handler, String str) {
        this(handler, str, false);
    }
}
