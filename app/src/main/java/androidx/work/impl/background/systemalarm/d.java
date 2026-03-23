package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.e;
import defpackage.a43;
import defpackage.br2;
import defpackage.c80;
import defpackage.cc0;
import defpackage.dc0;
import defpackage.e91;
import defpackage.gh2;
import defpackage.l23;
import defpackage.l43;
import defpackage.lq1;
import defpackage.m23;
import defpackage.s50;
import defpackage.t21;
import defpackage.vz2;
import defpackage.x23;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d implements lq1, l43.a {
    private static final String A = e91.i("DelayMetCommandHandler");
    private final Context m;
    private final int n;
    private final x23 o;
    private final e p;
    private final l23 q;
    private final Object r;
    private int s;
    private final Executor t;
    private final Executor u;
    private PowerManager.WakeLock v;
    private boolean w;
    private final gh2 x;
    private final c80 y;
    private volatile t21 z;

    d(Context context, int i, e eVar, gh2 gh2Var) {
        this.m = context;
        this.n = i;
        this.p = eVar;
        this.o = gh2Var.a();
        this.x = gh2Var;
        br2 q = eVar.g().q();
        this.t = eVar.f().c();
        this.u = eVar.f().b();
        this.y = eVar.f().a();
        this.q = new l23(q);
        this.w = false;
        this.s = 0;
        this.r = new Object();
    }

    private void e() {
        synchronized (this.r) {
            try {
                if (this.z != null) {
                    this.z.c(null);
                }
                this.p.h().b(this.o);
                PowerManager.WakeLock wakeLock = this.v;
                if (wakeLock != null && wakeLock.isHeld()) {
                    e91.e().a(A, "Releasing wakelock " + this.v + "for WorkSpec " + this.o);
                    this.v.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.s != 0) {
            e91.e().a(A, "Already started work for " + this.o);
            return;
        }
        this.s = 1;
        e91.e().a(A, "onAllConstraintsMet for " + this.o);
        if (this.p.e().o(this.x)) {
            this.p.h().a(this.o, 600000L, this);
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        String b = this.o.b();
        if (this.s >= 2) {
            e91.e().a(A, "Already stopped work for " + b);
            return;
        }
        this.s = 2;
        e91 e = e91.e();
        String str = A;
        e.a(str, "Stopping work for WorkSpec " + b);
        this.u.execute(new e.b(this.p, b.g(this.m, this.o), this.n));
        if (!this.p.e().k(this.o.b())) {
            e91.e().a(str, "Processor does not have WorkSpec " + b + ". No need to reschedule");
            return;
        }
        e91.e().a(str, "WorkSpec " + b + " needs to be rescheduled");
        this.u.execute(new e.b(this.p, b.f(this.m, this.o), this.n));
    }

    @Override // defpackage.lq1
    public void a(a43 a43Var, s50 s50Var) {
        if (s50Var instanceof s50.a) {
            this.t.execute(new dc0(this));
        } else {
            this.t.execute(new cc0(this));
        }
    }

    @Override // l43.a
    public void b(x23 x23Var) {
        e91.e().a(A, "Exceeded time limits on execution for " + x23Var);
        this.t.execute(new cc0(this));
    }

    void f() {
        String b = this.o.b();
        this.v = vz2.b(this.m, b + " (" + this.n + ")");
        e91 e = e91.e();
        String str = A;
        e.a(str, "Acquiring wakelock " + this.v + "for WorkSpec " + b);
        this.v.acquire();
        a43 r = this.p.g().r().K().r(b);
        if (r == null) {
            this.t.execute(new cc0(this));
            return;
        }
        boolean l = r.l();
        this.w = l;
        if (l) {
            this.z = m23.c(this.q, r, this.y, this);
            return;
        }
        e91.e().a(str, "No constraints for " + b);
        this.t.execute(new dc0(this));
    }

    void g(boolean z) {
        e91.e().a(A, "onExecuted " + this.o + ", " + z);
        e();
        if (z) {
            this.u.execute(new e.b(this.p, b.f(this.m, this.o), this.n));
        }
        if (this.w) {
            this.u.execute(new e.b(this.p, b.a(this.m), this.n));
        }
    }
}
