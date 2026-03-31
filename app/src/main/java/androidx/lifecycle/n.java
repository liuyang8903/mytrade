package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.k61;
import defpackage.mi2;
import defpackage.mo0;
import defpackage.mo1;
import defpackage.nb1;
import defpackage.nt2;
import defpackage.ob1;
import defpackage.qb1;
import defpackage.qc0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class n extends i {
    public static final a k = new a(null);
    private final boolean b;
    private mo0 c;
    private i.b d;
    private final WeakReference e;
    private int f;
    private boolean g;
    private boolean h;
    private ArrayList i;
    private final mo1 j;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final i.b a(i.b bVar, i.b bVar2) {
            k61.e(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        private i.b a;
        private l b;

        public b(nb1 nb1Var, i.b bVar) {
            k61.e(bVar, "initialState");
            k61.b(nb1Var);
            this.b = p.f(nb1Var);
            this.a = bVar;
        }

        public final void a(ob1 ob1Var, i.a aVar) {
            k61.e(aVar, "event");
            i.b e = aVar.e();
            this.a = n.k.a(this.a, e);
            l lVar = this.b;
            k61.b(ob1Var);
            lVar.b(ob1Var, aVar);
            this.a = e;
        }

        public final i.b b() {
            return this.a;
        }
    }

    private n(ob1 ob1Var, boolean z) {
        this.b = z;
        this.c = new mo0();
        i.b bVar = i.b.n;
        this.d = bVar;
        this.i = new ArrayList();
        this.e = new WeakReference(ob1Var);
        this.j = nt2.a(bVar);
    }

    private final void e(ob1 ob1Var) {
        Iterator descendingIterator = this.c.descendingIterator();
        k61.d(descendingIterator, "descendingIterator(...)");
        while (descendingIterator.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) descendingIterator.next();
            k61.b(entry);
            nb1 nb1Var = (nb1) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) > 0 && !this.h && this.c.contains(nb1Var)) {
                i.a a2 = i.a.Companion.a(bVar.b());
                if (a2 == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                m(a2.e());
                bVar.a(ob1Var, a2);
                l();
            }
        }
    }

    private final i.b f(nb1 nb1Var) {
        b bVar;
        Map.Entry n = this.c.n(nb1Var);
        i.b bVar2 = null;
        i.b b2 = (n == null || (bVar = (b) n.getValue()) == null) ? null : bVar.b();
        if (!this.i.isEmpty()) {
            bVar2 = (i.b) this.i.get(r0.size() - 1);
        }
        a aVar = k;
        return aVar.a(aVar.a(this.d, b2), bVar2);
    }

    private final void g(String str) {
        if (!this.b || qb1.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void h(ob1 ob1Var) {
        mi2.d f = this.c.f();
        k61.d(f, "iteratorWithAdditions(...)");
        while (f.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) f.next();
            nb1 nb1Var = (nb1) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) < 0 && !this.h && this.c.contains(nb1Var)) {
                m(bVar.b());
                i.a b2 = i.a.Companion.b(bVar.b());
                if (b2 == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(ob1Var, b2);
                l();
            }
        }
    }

    private final boolean j() {
        if (this.c.size() == 0) {
            return true;
        }
        Map.Entry a2 = this.c.a();
        k61.b(a2);
        i.b b2 = ((b) a2.getValue()).b();
        Map.Entry h = this.c.h();
        k61.b(h);
        i.b b3 = ((b) h.getValue()).b();
        return b2 == b3 && this.d == b3;
    }

    private final void k(i.b bVar) {
        if (this.d == bVar) {
            return;
        }
        o.a((ob1) this.e.get(), this.d, bVar);
        this.d = bVar;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        o();
        this.g = false;
        if (this.d == i.b.m) {
            this.c = new mo0();
        }
    }

    private final void l() {
        this.i.remove(r0.size() - 1);
    }

    private final void m(i.b bVar) {
        this.i.add(bVar);
    }

    private final void o() {
        ob1 ob1Var = (ob1) this.e.get();
        if (ob1Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.h = false;
            i.b bVar = this.d;
            Map.Entry a2 = this.c.a();
            k61.b(a2);
            if (bVar.compareTo(((b) a2.getValue()).b()) < 0) {
                e(ob1Var);
            }
            Map.Entry h = this.c.h();
            if (!this.h && h != null && this.d.compareTo(((b) h.getValue()).b()) > 0) {
                h(ob1Var);
            }
        }
        this.h = false;
        this.j.setValue(b());
    }

    @Override // androidx.lifecycle.i
    public void a(nb1 nb1Var) {
        ob1 ob1Var;
        k61.e(nb1Var, "observer");
        g("addObserver");
        i.b bVar = this.d;
        i.b bVar2 = i.b.m;
        if (bVar != bVar2) {
            bVar2 = i.b.n;
        }
        b bVar3 = new b(nb1Var, bVar2);
        if (((b) this.c.k(nb1Var, bVar3)) == null && (ob1Var = (ob1) this.e.get()) != null) {
            boolean z = this.f != 0 || this.g;
            i.b f = f(nb1Var);
            this.f++;
            while (bVar3.b().compareTo(f) < 0 && this.c.contains(nb1Var)) {
                m(bVar3.b());
                i.a b2 = i.a.Companion.b(bVar3.b());
                if (b2 == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(ob1Var, b2);
                l();
                f = f(nb1Var);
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
    public void d(nb1 nb1Var) {
        k61.e(nb1Var, "observer");
        g("removeObserver");
        this.c.m(nb1Var);
    }

    public void i(i.a aVar) {
        k61.e(aVar, "event");
        g("handleLifecycleEvent");
        k(aVar.e());
    }

    public void n(i.b bVar) {
        k61.e(bVar, "state");
        g("setCurrentState");
        k(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(ob1 ob1Var) {
        this(ob1Var, true);
        k61.e(ob1Var, "provider");
    }
}
