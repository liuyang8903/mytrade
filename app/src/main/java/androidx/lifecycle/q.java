package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.p61;
import defpackage.u7;
import defpackage.w72;
import defpackage.yp1;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class q {
    static final Object k = new Object();
    final Object a;
    private w72 b;
    int c;
    private boolean d;
    private volatile Object e;
    volatile Object f;
    private int g;
    private boolean h;
    private boolean i;
    private final Runnable j;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (q.this.a) {
                obj = q.this.f;
                q.this.f = q.k;
            }
            q.this.q(obj);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class b extends d {
        b(yp1 yp1Var) {
            super(yp1Var);
        }

        @Override // androidx.lifecycle.q.d
        boolean i() {
            return true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends d implements l {
        final p61 q;

        c(p61 p61Var, yp1 yp1Var) {
            super(yp1Var);
            this.q = p61Var;
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            i.b b = this.q.E().b();
            if (b == i.b.m) {
                q.this.o(this.m);
                return;
            }
            i.b bVar = null;
            while (bVar != b) {
                a(i());
                bVar = b;
                b = this.q.E().b();
            }
        }

        @Override // androidx.lifecycle.q.d
        void f() {
            this.q.E().d(this);
        }

        @Override // androidx.lifecycle.q.d
        boolean h(p61 p61Var) {
            return this.q == p61Var;
        }

        @Override // androidx.lifecycle.q.d
        boolean i() {
            return this.q.E().b().b(i.b.p);
        }
    }

    public q(Object obj) {
        this.a = new Object();
        this.b = new w72();
        this.c = 0;
        this.f = k;
        this.j = new a();
        this.e = obj;
        this.g = 0;
    }

    static void b(String str) {
        if (u7.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(d dVar) {
        if (dVar.n) {
            if (!dVar.i()) {
                dVar.a(false);
                return;
            }
            int i = dVar.o;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            dVar.o = i2;
            dVar.m.d(this.e);
        }
    }

    void c(int i) {
        int i2 = this.c;
        this.c = i + i2;
        if (this.d) {
            return;
        }
        this.d = true;
        while (true) {
            try {
                int i3 = this.c;
                if (i2 == i3) {
                    this.d = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    l();
                } else if (z2) {
                    m();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
    }

    void e(d dVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (dVar != null) {
                d(dVar);
                dVar = null;
            } else {
                w72.d h = this.b.h();
                while (h.hasNext()) {
                    d((d) ((Map.Entry) h.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object f() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    int g() {
        return this.g;
    }

    public boolean h() {
        return this.c > 0;
    }

    public boolean i() {
        return this.e != k;
    }

    public void j(p61 p61Var, yp1 yp1Var) {
        b("observe");
        if (p61Var.E().b() == i.b.m) {
            return;
        }
        c cVar = new c(p61Var, yp1Var);
        d dVar = (d) this.b.l(yp1Var, cVar);
        if (dVar != null && !dVar.h(p61Var)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        p61Var.E().a(cVar);
    }

    public void k(yp1 yp1Var) {
        b("observeForever");
        b bVar = new b(yp1Var);
        d dVar = (d) this.b.l(yp1Var, bVar);
        if (dVar instanceof c) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        bVar.a(true);
    }

    protected void n(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            u7.g().c(this.j);
        }
    }

    public void o(yp1 yp1Var) {
        b("removeObserver");
        d dVar = (d) this.b.m(yp1Var);
        if (dVar == null) {
            return;
        }
        dVar.f();
        dVar.a(false);
    }

    public void p(p61 p61Var) {
        b("removeObservers");
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((d) entry.getValue()).h(p61Var)) {
                o((yp1) entry.getKey());
            }
        }
    }

    protected void q(Object obj) {
        b("setValue");
        this.g++;
        this.e = obj;
        e(null);
    }

    public q() {
        this.a = new Object();
        this.b = new w72();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new a();
        this.e = obj;
        this.g = -1;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private abstract class d {
        final yp1 m;
        boolean n;
        int o = -1;

        d(yp1 yp1Var) {
            this.m = yp1Var;
        }

        void a(boolean z) {
            if (z == this.n) {
                return;
            }
            this.n = z;
            q.this.c(z ? 1 : -1);
            if (this.n) {
                q.this.e(this);
            }
        }

        boolean h(p61 p61Var) {
            return false;
        }

        abstract boolean i();

        void f() {
        }
    }

    protected void l() {
    }

    protected void m() {
    }
}
