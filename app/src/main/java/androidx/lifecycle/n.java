package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.ji1;
import defpackage.o61;
import defpackage.p61;
import defpackage.qh2;
import defpackage.r61;
import defpackage.sa0;
import defpackage.sl0;
import defpackage.v11;
import defpackage.w72;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class n extends i {
    public static final a k = new a(null);
    private final boolean b;
    private sl0 c;
    private i.b d;
    private final WeakReference e;
    private int f;
    private boolean g;
    private boolean h;
    private ArrayList i;
    private final ji1 j;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final i.b a(i.b bVar, i.b bVar2) {
            v11.e(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        private i.b a;
        private l b;

        public b(o61 o61Var, i.b bVar) {
            v11.e(bVar, "initialState");
            v11.b(o61Var);
            this.b = p.f(o61Var);
            this.a = bVar;
        }

        public final void a(p61 p61Var, i.a aVar) {
            v11.e(aVar, "event");
            i.b b = aVar.b();
            this.a = n.k.a(this.a, b);
            l lVar = this.b;
            v11.b(p61Var);
            lVar.b(p61Var, aVar);
            this.a = b;
        }

        public final i.b b() {
            return this.a;
        }
    }

    private n(p61 p61Var, boolean z) {
        this.b = z;
        this.c = new sl0();
        i.b bVar = i.b.n;
        this.d = bVar;
        this.i = new ArrayList();
        this.e = new WeakReference(p61Var);
        this.j = qh2.a(bVar);
    }

    private final void e(p61 p61Var) {
        Iterator descendingIterator = this.c.descendingIterator();
        v11.d(descendingIterator, "descendingIterator(...)");
        while (descendingIterator.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) descendingIterator.next();
            v11.b(entry);
            o61 o61Var = (o61) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) > 0 && !this.h && this.c.contains(o61Var)) {
                i.a a2 = i.a.Companion.a(bVar.b());
                if (a2 == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                m(a2.b());
                bVar.a(p61Var, a2);
                l();
            }
        }
    }

    private final i.b f(o61 o61Var) {
        b bVar;
        Map.Entry o = this.c.o(o61Var);
        i.b bVar2 = null;
        i.b b2 = (o == null || (bVar = (b) o.getValue()) == null) ? null : bVar.b();
        if (!this.i.isEmpty()) {
            bVar2 = (i.b) this.i.get(r0.size() - 1);
        }
        a aVar = k;
        return aVar.a(aVar.a(this.d, b2), bVar2);
    }

    private final void g(String str) {
        if (!this.b || r61.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void h(p61 p61Var) {
        w72.d h = this.c.h();
        v11.d(h, "iteratorWithAdditions(...)");
        while (h.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) h.next();
            o61 o61Var = (o61) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) < 0 && !this.h && this.c.contains(o61Var)) {
                m(bVar.b());
                i.a b2 = i.a.Companion.b(bVar.b());
                if (b2 == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(p61Var, b2);
                l();
            }
        }
    }

    private final boolean j() {
        if (this.c.size() == 0) {
            return true;
        }
        Map.Entry d = this.c.d();
        v11.b(d);
        i.b b2 = ((b) d.getValue()).b();
        Map.Entry i = this.c.i();
        v11.b(i);
        i.b b3 = ((b) i.getValue()).b();
        return b2 == b3 && this.d == b3;
    }

    private final void k(i.b bVar) {
        if (this.d == bVar) {
            return;
        }
        o.a((p61) this.e.get(), this.d, bVar);
        this.d = bVar;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        o();
        this.g = false;
        if (this.d == i.b.m) {
            this.c = new sl0();
        }
    }

    private final void l() {
        this.i.remove(r0.size() - 1);
    }

    private final void m(i.b bVar) {
        this.i.add(bVar);
    }

    private final void o() {
        p61 p61Var = (p61) this.e.get();
        if (p61Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.h = false;
            i.b bVar = this.d;
            Map.Entry d = this.c.d();
            v11.b(d);
            if (bVar.compareTo(((b) d.getValue()).b()) < 0) {
                e(p61Var);
            }
            Map.Entry i = this.c.i();
            if (!this.h && i != null && this.d.compareTo(((b) i.getValue()).b()) > 0) {
                h(p61Var);
            }
        }
        this.h = false;
        this.j.setValue(b());
    }

    @Override // androidx.lifecycle.i
    public void a(o61 o61Var) {
        p61 p61Var;
        v11.e(o61Var, "observer");
        g("addObserver");
        i.b bVar = this.d;
        i.b bVar2 = i.b.m;
        if (bVar != bVar2) {
            bVar2 = i.b.n;
        }
        b bVar3 = new b(o61Var, bVar2);
        if (((b) this.c.l(o61Var, bVar3)) == null && (p61Var = (p61) this.e.get()) != null) {
            boolean z = this.f != 0 || this.g;
            i.b f = f(o61Var);
            this.f++;
            while (bVar3.b().compareTo(f) < 0 && this.c.contains(o61Var)) {
                m(bVar3.b());
                i.a b2 = i.a.Companion.b(bVar3.b());
                if (b2 == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(p61Var, b2);
                l();
                f = f(o61Var);
            }
            if (!z) {
                o();
            }
            this.f--;
        }
    }

    @Override // androidx.lifecycle.i
    public i.b b() {
        return this.d;
    }

    @Override // androidx.lifecycle.i
    public void d(o61 o61Var) {
        v11.e(o61Var, "observer");
        g("removeObserver");
        this.c.m(o61Var);
    }

    public void i(i.a aVar) {
        v11.e(aVar, "event");
        g("handleLifecycleEvent");
        k(aVar.b());
    }

    public void n(i.b bVar) {
        v11.e(bVar, "state");
        g("setCurrentState");
        k(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(p61 p61Var) {
        this(p61Var, true);
        v11.e(p61Var, "provider");
    }
}
