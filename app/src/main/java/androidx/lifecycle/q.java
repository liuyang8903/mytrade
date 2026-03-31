package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.mi2;
import defpackage.ob1;
import defpackage.r7;
import defpackage.zx1;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class q {
    static final Object k = new Object();
    final Object a;
    private mi2 b;
    int c;
    private boolean d;
    private volatile Object e;
    volatile Object f;
    private int g;
    private boolean h;
    private boolean i;
    private final Runnable j;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b extends d {
        b(zx1 zx1Var) {
            super(zx1Var);
        }

        @Override // androidx.lifecycle.q.d
        boolean h() {
            return true;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends d implements l {
        final ob1 q;

        c(ob1 ob1Var, zx1 zx1Var) {
            super(zx1Var);
            this.q = ob1Var;
        }

        @Override // androidx.lifecycle.l
        public void b(ob1 ob1Var, i.a aVar) {
            i.b b = this.q.G().b();
            if (b == i.b.m) {
                q.this.o(this.m);
                return;
            }
            i.b bVar = null;
            while (bVar != b) {
                a(h());
                bVar = b;
                b = this.q.G().b();
            }
        }

        @Override // androidx.lifecycle.q.d
        void d() {
            this.q.G().d(this);
        }

        @Override // androidx.lifecycle.q.d
        boolean f(ob1 ob1Var) {
            return this.q == ob1Var;
        }

        @Override // androidx.lifecycle.q.d
        boolean h() {
            return this.q.G().b().e(i.b.p);
        }
    }

    public q(Object obj) {
        this.a = new Object();
        this.b = new mi2();
        this.c = 0;
        this.f = k;
        this.j = new a();
        this.e = obj;
        this.g = 0;
    }

    static void b(String str) {
        if (r7.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(d dVar) {
        if (dVar.n) {
            if (!dVar.h()) {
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
                mi2.d f = this.b.f();
                while (f.hasNext()) {
                    d((d) ((Map.Entry) f.next()).getValue());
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

    public void j(ob1 ob1Var, zx1 zx1Var) {
        b("observe");
        if (ob1Var.G().b() == i.b.m) {
            return;
        }
        c cVar = new c(ob1Var, zx1Var);
        d dVar = (d) this.b.k(zx1Var, cVar);
        if (dVar != null && !dVar.f(ob1Var)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (dVar != null) {
            return;
        }
        ob1Var.G().a(cVar);
    }

    public void k(zx1 zx1Var) {
        b("observeForever");
        b bVar = new b(zx1Var);
        d dVar = (d) this.b.k(zx1Var, bVar);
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
            r7.g().c(this.j);
        }
    }

    public void o(zx1 zx1Var) {
        b("removeObserver");
        d dVar = (d) this.b.m(zx1Var);
        if (dVar == null) {
            return;
        }
        dVar.d();
        dVar.a(false);
    }

    public void p(ob1 ob1Var) {
        b("removeObservers");
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((d) entry.getValue()).f(ob1Var)) {
                o((zx1) entry.getKey());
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
        this.b = new mi2();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new a();
        this.e = obj;
        this.g = -1;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private abstract class d {
        final zx1 m;
        boolean n;
        int o = -1;

        d(zx1 zx1Var) {
            this.m = zx1Var;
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

        boolean f(ob1 ob1Var) {
            return false;
        }

        abstract boolean h();

        void d() {
        }
    }

    protected void l() {
    }

    protected void m() {
    }
}
