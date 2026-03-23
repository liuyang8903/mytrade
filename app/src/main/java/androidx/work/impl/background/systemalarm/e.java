package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import defpackage.ck0;
import defpackage.e91;
import defpackage.f33;
import defpackage.h33;
import defpackage.hh2;
import defpackage.hn2;
import defpackage.ih2;
import defpackage.l33;
import defpackage.l43;
import defpackage.mc2;
import defpackage.mx1;
import defpackage.vz2;
import defpackage.x23;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class e implements ck0 {
    static final String x = e91.i("SystemAlarmDispatcher");
    final Context m;
    final hn2 n;
    private final l43 o;
    private final mx1 p;
    private final l33 q;
    final androidx.work.impl.background.systemalarm.b r;
    final List s;
    Intent t;
    private c u;
    private ih2 v;
    private final f33 w;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor b;
            d dVar;
            synchronized (e.this.s) {
                e eVar = e.this;
                eVar.t = (Intent) eVar.s.get(0);
            }
            Intent intent = e.this.t;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.t.getIntExtra("KEY_START_ID", 0);
                e91 e = e91.e();
                String str = e.x;
                e.a(str, "Processing command " + e.this.t + ", " + intExtra);
                PowerManager.WakeLock b2 = vz2.b(e.this.m, action + " (" + intExtra + ")");
                try {
                    e91.e().a(str, "Acquiring operation wake lock (" + action + ") " + b2);
                    b2.acquire();
                    e eVar2 = e.this;
                    eVar2.r.q(eVar2.t, intExtra, eVar2);
                    e91.e().a(str, "Releasing operation wake lock (" + action + ") " + b2);
                    b2.release();
                    b = e.this.n.b();
                    dVar = new d(e.this);
                } catch (Throwable th) {
                    try {
                        e91 e2 = e91.e();
                        String str2 = e.x;
                        e2.d(str2, "Unexpected error in onHandleIntent", th);
                        e91.e().a(str2, "Releasing operation wake lock (" + action + ") " + b2);
                        b2.release();
                        b = e.this.n.b();
                        dVar = new d(e.this);
                    } catch (Throwable th2) {
                        e91.e().a(e.x, "Releasing operation wake lock (" + action + ") " + b2);
                        b2.release();
                        e.this.n.b().execute(new d(e.this));
                        throw th2;
                    }
                }
                b.execute(dVar);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b implements Runnable {
        private final e m;
        private final Intent n;
        private final int o;

        b(e eVar, Intent intent, int i) {
            this.m = eVar;
            this.n = intent;
            this.o = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.a(this.n, this.o);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface c {
        void a();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class d implements Runnable {
        private final e m;

        d(e eVar) {
            this.m = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.d();
        }
    }

    e(Context context) {
        this(context, null, null, null);
    }

    private void c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean j(String str) {
        c();
        synchronized (this.s) {
            try {
                Iterator it = this.s.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        c();
        PowerManager.WakeLock b2 = vz2.b(this.m, "ProcessCommand");
        try {
            b2.acquire();
            this.q.s().d(new a());
        } finally {
            b2.release();
        }
    }

    public boolean a(Intent intent, int i) {
        e91 e = e91.e();
        String str = x;
        e.a(str, "Adding command " + intent + " (" + i + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            e91.e().k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.s) {
            try {
                boolean isEmpty = this.s.isEmpty();
                this.s.add(intent);
                if (isEmpty) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // defpackage.ck0
    public void b(x23 x23Var, boolean z) {
        this.n.b().execute(new b(this, androidx.work.impl.background.systemalarm.b.d(this.m, x23Var, z), 0));
    }

    void d() {
        e91 e = e91.e();
        String str = x;
        e.a(str, "Checking if commands are complete.");
        c();
        synchronized (this.s) {
            try {
                if (this.t != null) {
                    e91.e().a(str, "Removing command " + this.t);
                    if (!((Intent) this.s.remove(0)).equals(this.t)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.t = null;
                }
                mc2 c2 = this.n.c();
                if (!this.r.p() && this.s.isEmpty() && !c2.e()) {
                    e91.e().a(str, "No more commands & intents.");
                    c cVar = this.u;
                    if (cVar != null) {
                        cVar.a();
                    }
                } else if (!this.s.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    mx1 e() {
        return this.p;
    }

    hn2 f() {
        return this.n;
    }

    l33 g() {
        return this.q;
    }

    l43 h() {
        return this.o;
    }

    f33 i() {
        return this.w;
    }

    void k() {
        e91.e().a(x, "Destroying SystemAlarmDispatcher");
        this.p.m(this);
        this.u = null;
    }

    void m(c cVar) {
        if (this.u != null) {
            e91.e().c(x, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.u = cVar;
        }
    }

    e(Context context, mx1 mx1Var, l33 l33Var, f33 f33Var) {
        Context applicationContext = context.getApplicationContext();
        this.m = applicationContext;
        this.v = hh2.b();
        l33Var = l33Var == null ? l33.m(context) : l33Var;
        this.q = l33Var;
        this.r = new androidx.work.impl.background.systemalarm.b(applicationContext, l33Var.k().a(), this.v);
        this.o = new l43(l33Var.k().k());
        mx1Var = mx1Var == null ? l33Var.o() : mx1Var;
        this.p = mx1Var;
        hn2 s = l33Var.s();
        this.n = s;
        this.w = f33Var == null ? new h33(mx1Var, s) : f33Var;
        mx1Var.e(this);
        this.s = new ArrayList();
        this.t = null;
    }
}
