package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.y;
import defpackage.bj;
import defpackage.ix2;
import defpackage.j10;
import defpackage.j12;
import defpackage.qu2;
import defpackage.sa0;
import defpackage.v11;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class y {
    public static final a f = new a(null);
    private final ViewGroup a;
    private final List b;
    private final List c;
    private boolean d;
    private boolean e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final y a(ViewGroup viewGroup, FragmentManager fragmentManager) {
            v11.e(viewGroup, "container");
            v11.e(fragmentManager, "fragmentManager");
            z B0 = fragmentManager.B0();
            v11.d(B0, "fragmentManager.specialEffectsControllerFactory");
            return b(viewGroup, B0);
        }

        public final y b(ViewGroup viewGroup, z zVar) {
            v11.e(viewGroup, "container");
            v11.e(zVar, "factory");
            int i = j12.b;
            Object tag = viewGroup.getTag(i);
            if (tag instanceof y) {
                return (y) tag;
            }
            y a = zVar.a(viewGroup);
            v11.d(a, "factory.createController(container)");
            viewGroup.setTag(i, a);
            return a;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends c {
        private final o h;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public b(androidx.fragment.app.y.c.b r3, androidx.fragment.app.y.c.a r4, androidx.fragment.app.o r5, defpackage.bj r6) {
            /*
                r2 = this;
                java.lang.String r0 = "finalState"
                defpackage.v11.e(r3, r0)
                java.lang.String r0 = "lifecycleImpact"
                defpackage.v11.e(r4, r0)
                java.lang.String r0 = "fragmentStateManager"
                defpackage.v11.e(r5, r0)
                java.lang.String r0 = "cancellationSignal"
                defpackage.v11.e(r6, r0)
                androidx.fragment.app.Fragment r0 = r5.k()
                java.lang.String r1 = "fragmentStateManager.fragment"
                defpackage.v11.d(r0, r1)
                r2.<init>(r3, r4, r0, r6)
                r2.h = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.y.b.<init>(androidx.fragment.app.y$c$b, androidx.fragment.app.y$c$a, androidx.fragment.app.o, bj):void");
        }

        @Override // androidx.fragment.app.y.c
        public void e() {
            super.e();
            this.h.m();
        }

        @Override // androidx.fragment.app.y.c
        public void n() {
            if (i() != c.a.ADDING) {
                if (i() == c.a.REMOVING) {
                    Fragment k = this.h.k();
                    v11.d(k, "fragmentStateManager.fragment");
                    View S1 = k.S1();
                    v11.d(S1, "fragment.requireView()");
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + S1.findFocus() + " on view " + S1 + " for Fragment " + k);
                    }
                    S1.clearFocus();
                    return;
                }
                return;
            }
            Fragment k2 = this.h.k();
            v11.d(k2, "fragmentStateManager.fragment");
            View findFocus = k2.U.findFocus();
            if (findFocus != null) {
                k2.Y1(findFocus);
                if (FragmentManager.J0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k2);
                }
            }
            View S12 = h().S1();
            v11.d(S12, "this.fragment.requireView()");
            if (S12.getParent() == null) {
                this.h.b();
                S12.setAlpha(0.0f);
            }
            if (S12.getAlpha() == 0.0f && S12.getVisibility() == 0) {
                S12.setVisibility(4);
            }
            S12.setAlpha(k2.g0());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class c {
        private b a;
        private a b;
        private final Fragment c;
        private final List d;
        private final Set e;
        private boolean f;
        private boolean g;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            public static final a m = new a(null);

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            public static final class a {
                public /* synthetic */ a(sa0 sa0Var) {
                    this();
                }

                public final b a(View view) {
                    v11.e(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : b(view.getVisibility());
                }

                public final b b(int i) {
                    if (i == 0) {
                        return b.VISIBLE;
                    }
                    if (i == 4) {
                        return b.INVISIBLE;
                    }
                    if (i == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i);
                }

                private a() {
                }
            }

            /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
            /* renamed from: androidx.fragment.app.y$c$b$b, reason: collision with other inner class name */
            public /* synthetic */ class C0021b {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    a = iArr;
                }
            }

            public static final b c(int i) {
                return m.b(i);
            }

            public final void b(View view) {
                v11.e(view, "view");
                int i = C0021b.a[ordinal()];
                if (i == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (FragmentManager.J0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i == 3) {
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i != 4) {
                    return;
                }
                if (FragmentManager.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.fragment.app.y$c$c, reason: collision with other inner class name */
        public /* synthetic */ class C0022c {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public c(b bVar, a aVar, Fragment fragment, bj bjVar) {
            v11.e(bVar, "finalState");
            v11.e(aVar, "lifecycleImpact");
            v11.e(fragment, "fragment");
            v11.e(bjVar, "cancellationSignal");
            this.a = bVar;
            this.b = aVar;
            this.c = fragment;
            this.d = new ArrayList();
            this.e = new LinkedHashSet();
            bjVar.b(new bj.a() { // from class: xg2
                @Override // bj.a
                public final void onCancel() {
                    y.c.b(y.c.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(c cVar) {
            v11.e(cVar, "this$0");
            cVar.d();
        }

        public final void c(Runnable runnable) {
            v11.e(runnable, "listener");
            this.d.add(runnable);
        }

        public final void d() {
            if (this.f) {
                return;
            }
            this.f = true;
            if (this.e.isEmpty()) {
                e();
                return;
            }
            Iterator it = j10.s0(this.e).iterator();
            while (it.hasNext()) {
                ((bj) it.next()).a();
            }
        }

        public void e() {
            if (this.g) {
                return;
            }
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void f(bj bjVar) {
            v11.e(bjVar, "signal");
            if (this.e.remove(bjVar) && this.e.isEmpty()) {
                e();
            }
        }

        public final b g() {
            return this.a;
        }

        public final Fragment h() {
            return this.c;
        }

        public final a i() {
            return this.b;
        }

        public final boolean j() {
            return this.f;
        }

        public final boolean k() {
            return this.g;
        }

        public final void l(bj bjVar) {
            v11.e(bjVar, "signal");
            n();
            this.e.add(bjVar);
        }

        public final void m(b bVar, a aVar) {
            v11.e(bVar, "finalState");
            v11.e(aVar, "lifecycleImpact");
            int i = C0022c.a[aVar.ordinal()];
            if (i == 1) {
                if (this.a == b.REMOVED) {
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.b + " to ADDING.");
                    }
                    this.a = b.VISIBLE;
                    this.b = a.ADDING;
                    return;
                }
                return;
            }
            if (i == 2) {
                if (FragmentManager.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = " + this.a + " -> REMOVED. mLifecycleImpact  = " + this.b + " to REMOVING.");
                }
                this.a = b.REMOVED;
                this.b = a.REMOVING;
                return;
            }
            if (i == 3 && this.a != b.REMOVED) {
                if (FragmentManager.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.c + " mFinalState = " + this.a + " -> " + bVar + '.');
                }
                this.a = bVar;
            }
        }

        public abstract void n();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.a + " lifecycleImpact = " + this.b + " fragment = " + this.c + '}';
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.a.values().length];
            try {
                iArr[c.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public y(ViewGroup viewGroup) {
        v11.e(viewGroup, "container");
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    private final void c(c.b bVar, c.a aVar, o oVar) {
        synchronized (this.b) {
            bj bjVar = new bj();
            Fragment k = oVar.k();
            v11.d(k, "fragmentStateManager.fragment");
            c l = l(k);
            if (l != null) {
                l.m(bVar, aVar);
                return;
            }
            final b bVar2 = new b(bVar, aVar, oVar, bjVar);
            this.b.add(bVar2);
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.w
                @Override // java.lang.Runnable
                public final void run() {
                    y.d(y.this, bVar2);
                }
            });
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.x
                @Override // java.lang.Runnable
                public final void run() {
                    y.e(y.this, bVar2);
                }
            });
            qu2 qu2Var = qu2.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(y yVar, b bVar) {
        v11.e(yVar, "this$0");
        v11.e(bVar, "$operation");
        if (yVar.b.contains(bVar)) {
            c.b g = bVar.g();
            View view = bVar.h().U;
            v11.d(view, "operation.fragment.mView");
            g.b(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(y yVar, b bVar) {
        v11.e(yVar, "this$0");
        v11.e(bVar, "$operation");
        yVar.b.remove(bVar);
        yVar.c.remove(bVar);
    }

    private final c l(Fragment fragment) {
        Object obj;
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            c cVar = (c) obj;
            if (v11.a(cVar.h(), fragment) && !cVar.j()) {
                break;
            }
        }
        return (c) obj;
    }

    private final c m(Fragment fragment) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            c cVar = (c) obj;
            if (v11.a(cVar.h(), fragment) && !cVar.j()) {
                break;
            }
        }
        return (c) obj;
    }

    public static final y r(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return f.a(viewGroup, fragmentManager);
    }

    public static final y s(ViewGroup viewGroup, z zVar) {
        return f.b(viewGroup, zVar);
    }

    private final void u() {
        for (c cVar : this.b) {
            if (cVar.i() == c.a.ADDING) {
                View S1 = cVar.h().S1();
                v11.d(S1, "fragment.requireView()");
                cVar.m(c.b.m.b(S1.getVisibility()), c.a.NONE);
            }
        }
    }

    public final void f(c.b bVar, o oVar) {
        v11.e(bVar, "finalState");
        v11.e(oVar, "fragmentStateManager");
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + oVar.k());
        }
        c(bVar, c.a.ADDING, oVar);
    }

    public final void g(o oVar) {
        v11.e(oVar, "fragmentStateManager");
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + oVar.k());
        }
        c(c.b.GONE, c.a.NONE, oVar);
    }

    public final void h(o oVar) {
        v11.e(oVar, "fragmentStateManager");
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + oVar.k());
        }
        c(c.b.REMOVED, c.a.REMOVING, oVar);
    }

    public final void i(o oVar) {
        v11.e(oVar, "fragmentStateManager");
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + oVar.k());
        }
        c(c.b.VISIBLE, c.a.NONE, oVar);
    }

    public abstract void j(List list, boolean z);

    public final void k() {
        if (this.e) {
            return;
        }
        if (!ix2.U(this.a)) {
            n();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    List<c> r0 = j10.r0(this.c);
                    this.c.clear();
                    for (c cVar : r0) {
                        if (FragmentManager.J0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + cVar);
                        }
                        cVar.d();
                        if (!cVar.k()) {
                            this.c.add(cVar);
                        }
                    }
                    u();
                    List r02 = j10.r0(this.b);
                    this.b.clear();
                    this.c.addAll(r02);
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = r02.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).n();
                    }
                    j(r02, this.d);
                    this.d = false;
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean U = ix2.U(this.a);
        synchronized (this.b) {
            try {
                u();
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).n();
                }
                for (c cVar : j10.r0(this.c)) {
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (U ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling running operation " + cVar);
                    }
                    cVar.d();
                }
                for (c cVar2 : j10.r0(this.b)) {
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (U ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling pending operation " + cVar2);
                    }
                    cVar2.d();
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        if (this.e) {
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.e = false;
            k();
        }
    }

    public final c.a p(o oVar) {
        v11.e(oVar, "fragmentStateManager");
        Fragment k = oVar.k();
        v11.d(k, "fragmentStateManager.fragment");
        c l = l(k);
        c.a i = l != null ? l.i() : null;
        c m = m(k);
        c.a i2 = m != null ? m.i() : null;
        int i3 = i == null ? -1 : d.a[i.ordinal()];
        return (i3 == -1 || i3 == 1) ? i2 : i;
    }

    public final ViewGroup q() {
        return this.a;
    }

    public final void t() {
        Object obj;
        synchronized (this.b) {
            try {
                u();
                List list = this.b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    c cVar = (c) obj;
                    c.b.a aVar = c.b.m;
                    View view = cVar.h().U;
                    v11.d(view, "operation.fragment.mView");
                    c.b a2 = aVar.a(view);
                    c.b g = cVar.g();
                    c.b bVar = c.b.VISIBLE;
                    if (g == bVar && a2 != bVar) {
                        break;
                    }
                }
                c cVar2 = (c) obj;
                Fragment h = cVar2 != null ? cVar2.h() : null;
                this.e = h != null ? h.D0() : false;
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(boolean z) {
        this.d = z;
    }
}
