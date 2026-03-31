package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.y;
import defpackage.ab3;
import defpackage.b83;
import defpackage.j20;
import defpackage.k61;
import defpackage.qc0;
import defpackage.sj;
import defpackage.ta2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class y {
    public static final a f = new a(null);
    private final ViewGroup a;
    private final List b;
    private final List c;
    private boolean d;
    private boolean e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final y a(ViewGroup viewGroup, FragmentManager fragmentManager) {
            k61.e(viewGroup, "container");
            k61.e(fragmentManager, "fragmentManager");
            z B0 = fragmentManager.B0();
            k61.d(B0, "fragmentManager.specialEffectsControllerFactory");
            return b(viewGroup, B0);
        }

        public final y b(ViewGroup viewGroup, z zVar) {
            k61.e(viewGroup, "container");
            k61.e(zVar, "factory");
            int i = ta2.b;
            Object tag = viewGroup.getTag(i);
            if (tag instanceof y) {
                return (y) tag;
            }
            y a = zVar.a(viewGroup);
            k61.d(a, "factory.createController(container)");
            viewGroup.setTag(i, a);
            return a;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends c {
        private final o h;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public b(androidx.fragment.app.y.c.b r3, androidx.fragment.app.y.c.a r4, androidx.fragment.app.o r5, defpackage.sj r6) {
            /*
                r2 = this;
                java.lang.String r0 = "finalState"
                defpackage.k61.e(r3, r0)
                java.lang.String r0 = "lifecycleImpact"
                defpackage.k61.e(r4, r0)
                java.lang.String r0 = "fragmentStateManager"
                defpackage.k61.e(r5, r0)
                java.lang.String r0 = "cancellationSignal"
                defpackage.k61.e(r6, r0)
                androidx.fragment.app.Fragment r0 = r5.k()
                java.lang.String r1 = "fragmentStateManager.fragment"
                defpackage.k61.d(r0, r1)
                r2.<init>(r3, r4, r0, r6)
                r2.h = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.y.b.<init>(androidx.fragment.app.y$c$b, androidx.fragment.app.y$c$a, androidx.fragment.app.o, sj):void");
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
                    k61.d(k, "fragmentStateManager.fragment");
                    View S1 = k.S1();
                    k61.d(S1, "fragment.requireView()");
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + S1.findFocus() + " on view " + S1 + " for Fragment " + k);
                    }
                    S1.clearFocus();
                    return;
                }
                return;
            }
            Fragment k2 = this.h.k();
            k61.d(k2, "fragmentStateManager.fragment");
            View findFocus = k2.U.findFocus();
            if (findFocus != null) {
                k2.Y1(findFocus);
                if (FragmentManager.J0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k2);
                }
            }
            View S12 = h().S1();
            k61.d(S12, "this.fragment.requireView()");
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c {
        private b a;
        private a b;
        private final Fragment c;
        private final List d;
        private final Set e;
        private boolean f;
        private boolean g;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            public static final a m = new a(null);

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            public static final class a {
                public /* synthetic */ a(qc0 qc0Var) {
                    this();
                }

                public final b a(View view) {
                    k61.e(view, "<this>");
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

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: androidx.fragment.app.y$c$b$b, reason: collision with other inner class name */
            public /* synthetic */ class C0020b {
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

            public static final b f(int i) {
                return m.b(i);
            }

            public final void e(View view) {
                k61.e(view, "view");
                int i = C0020b.a[ordinal()];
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

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: androidx.fragment.app.y$c$c, reason: collision with other inner class name */
        public /* synthetic */ class C0021c {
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

        public c(b bVar, a aVar, Fragment fragment, sj sjVar) {
            k61.e(bVar, "finalState");
            k61.e(aVar, "lifecycleImpact");
            k61.e(fragment, "fragment");
            k61.e(sjVar, "cancellationSignal");
            this.a = bVar;
            this.b = aVar;
            this.c = fragment;
            this.d = new ArrayList();
            this.e = new LinkedHashSet();
            sjVar.b(new sj.a() { // from class: fs2
                @Override // sj.a
                public final void onCancel() {
                    y.c.b(y.c.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(c cVar) {
            k61.e(cVar, "this$0");
            cVar.d();
        }

        public final void c(Runnable runnable) {
            k61.e(runnable, "listener");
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
            Iterator it = j20.z0(this.e).iterator();
            while (it.hasNext()) {
                ((sj) it.next()).a();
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

        public final void f(sj sjVar) {
            k61.e(sjVar, "signal");
            if (this.e.remove(sjVar) && this.e.isEmpty()) {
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

        public final void l(sj sjVar) {
            k61.e(sjVar, "signal");
            n();
            this.e.add(sjVar);
        }

        public final void m(b bVar, a aVar) {
            k61.e(bVar, "finalState");
            k61.e(aVar, "lifecycleImpact");
            int i = C0021c.a[aVar.ordinal()];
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        k61.e(viewGroup, "container");
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    private final void c(c.b bVar, c.a aVar, o oVar) {
        synchronized (this.b) {
            sj sjVar = new sj();
            Fragment k = oVar.k();
            k61.d(k, "fragmentStateManager.fragment");
            c l = l(k);
            if (l != null) {
                l.m(bVar, aVar);
                return;
            }
            final b bVar2 = new b(bVar, aVar, oVar, sjVar);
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
            b83 b83Var = b83.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(y yVar, b bVar) {
        k61.e(yVar, "this$0");
        k61.e(bVar, "$operation");
        if (yVar.b.contains(bVar)) {
            c.b g = bVar.g();
            View view = bVar.h().U;
            k61.d(view, "operation.fragment.mView");
            g.e(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(y yVar, b bVar) {
        k61.e(yVar, "this$0");
        k61.e(bVar, "$operation");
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
            if (k61.a(cVar.h(), fragment) && !cVar.j()) {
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
            if (k61.a(cVar.h(), fragment) && !cVar.j()) {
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
                k61.d(S1, "fragment.requireView()");
                cVar.m(c.b.m.b(S1.getVisibility()), c.a.NONE);
            }
        }
    }

    public final void f(c.b bVar, o oVar) {
        k61.e(bVar, "finalState");
        k61.e(oVar, "fragmentStateManager");
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + oVar.k());
        }
        c(bVar, c.a.ADDING, oVar);
    }

    public final void g(o oVar) {
        k61.e(oVar, "fragmentStateManager");
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + oVar.k());
        }
        c(c.b.GONE, c.a.NONE, oVar);
    }

    public final void h(o oVar) {
        k61.e(oVar, "fragmentStateManager");
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + oVar.k());
        }
        c(c.b.REMOVED, c.a.REMOVING, oVar);
    }

    public final void i(o oVar) {
        k61.e(oVar, "fragmentStateManager");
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
        if (!ab3.O(this.a)) {
            n();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    List<c> y0 = j20.y0(this.c);
                    this.c.clear();
                    for (c cVar : y0) {
                        if (FragmentManager.J0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + cVar);
                        }
                        cVar.d();
                        if (!cVar.k()) {
                            this.c.add(cVar);
                        }
                    }
                    u();
                    List y02 = j20.y0(this.b);
                    this.b.clear();
                    this.c.addAll(y02);
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = y02.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).n();
                    }
                    j(y02, this.d);
                    this.d = false;
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean O = ab3.O(this.a);
        synchronized (this.b) {
            try {
                u();
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).n();
                }
                for (c cVar : j20.y0(this.c)) {
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (O ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling running operation " + cVar);
                    }
                    cVar.d();
                }
                for (c cVar2 : j20.y0(this.b)) {
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (O ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling pending operation " + cVar2);
                    }
                    cVar2.d();
                }
                b83 b83Var = b83.a;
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
        k61.e(oVar, "fragmentStateManager");
        Fragment k = oVar.k();
        k61.d(k, "fragmentStateManager.fragment");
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
                    k61.d(view, "operation.fragment.mView");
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
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(boolean z) {
        this.d = z;
    }
}
