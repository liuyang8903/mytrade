package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.transition.Transition;
import androidx.transition.c;
import defpackage.k43;
import defpackage.sj;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c extends androidx.fragment.app.t {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends Transition.f {
        final /* synthetic */ Rect a;

        a(Rect rect) {
            this.a = rect;
        }

        @Override // androidx.transition.Transition.f
        public Rect a(Transition transition) {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.transition.c$c, reason: collision with other inner class name */
    class C0050c extends v {
        final /* synthetic */ Object a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ Object c;
        final /* synthetic */ ArrayList d;
        final /* synthetic */ Object e;
        final /* synthetic */ ArrayList f;

        C0050c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.a = obj;
            this.b = arrayList;
            this.c = obj2;
            this.d = arrayList2;
            this.e = obj3;
            this.f = arrayList3;
        }

        @Override // androidx.transition.v, androidx.transition.Transition.g
        public void a(Transition transition) {
            Object obj = this.a;
            if (obj != null) {
                c.this.x(obj, this.b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                c.this.x(obj2, this.d, null);
            }
            Object obj3 = this.e;
            if (obj3 != null) {
                c.this.x(obj3, this.f, null);
            }
        }

        @Override // androidx.transition.Transition.g
        public void d(Transition transition) {
            transition.f0(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e extends Transition.f {
        final /* synthetic */ Rect a;

        e(Rect rect) {
            this.a = rect;
        }

        @Override // androidx.transition.Transition.f
        public Rect a(Transition transition) {
            Rect rect = this.a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.a;
        }
    }

    public static /* synthetic */ void v(Runnable runnable, Transition transition, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            transition.k();
            runnable2.run();
        }
    }

    private static boolean w(Transition transition) {
        return (androidx.fragment.app.t.i(transition.L()) && androidx.fragment.app.t.i(transition.M()) && androidx.fragment.app.t.i(transition.N())) ? false : true;
    }

    @Override // androidx.fragment.app.t
    public void a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.t
    public void b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int y0 = transitionSet.y0();
            while (i < y0) {
                b(transitionSet.x0(i), arrayList);
                i++;
            }
            return;
        }
        if (w(transition) || !androidx.fragment.app.t.i(transition.O())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transition.d((View) arrayList.get(i));
            i++;
        }
    }

    @Override // androidx.fragment.app.t
    public void c(ViewGroup viewGroup, Object obj) {
        w.a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.t
    public boolean e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.t
    public Object f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.t
    public Object j(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().v0(transition).v0(transition2).D0(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.v0(transition);
        }
        transitionSet.v0(transition3);
        return transitionSet;
    }

    @Override // androidx.fragment.app.t
    public Object k(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.v0((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.v0((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.v0((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.t
    public void m(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.t
    public void n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).a(new C0050c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.t
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).l0(new e(rect));
        }
    }

    @Override // androidx.fragment.app.t
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((Transition) obj).l0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.t
    public void q(Fragment fragment, Object obj, sj sjVar, Runnable runnable) {
        y(fragment, obj, sjVar, null, runnable);
    }

    @Override // androidx.fragment.app.t
    public void s(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List O = transitionSet.O();
        O.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            androidx.fragment.app.t.d(O, (View) arrayList.get(i));
        }
        O.add(view);
        arrayList.add(view);
        b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.t
    public void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.O().clear();
            transitionSet.O().addAll(arrayList2);
            x(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.t
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.v0((Transition) obj);
        return transitionSet;
    }

    public void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int y0 = transitionSet.y0();
            while (i < y0) {
                x(transitionSet.x0(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (w(transition)) {
            return;
        }
        List O = transition.O();
        if (O.size() == arrayList.size() && O.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                transition.d((View) arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.g0((View) arrayList.get(size2));
            }
        }
    }

    public void y(Fragment fragment, Object obj, sj sjVar, final Runnable runnable, final Runnable runnable2) {
        final Transition transition = (Transition) obj;
        sjVar.b(new sj.a() { // from class: tu0
            @Override // sj.a
            public final void onCancel() {
                c.v(runnable, transition, runnable2);
            }
        });
        transition.a(new d(runnable2));
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements Transition.g {
        final /* synthetic */ View a;
        final /* synthetic */ ArrayList b;

        b(View view, ArrayList arrayList) {
            this.a = view;
            this.b = arrayList;
        }

        @Override // androidx.transition.Transition.g
        public void a(Transition transition) {
            transition.f0(this);
            transition.a(this);
        }

        @Override // androidx.transition.Transition.g
        public /* synthetic */ void c(Transition transition, boolean z) {
            k43.a(this, transition, z);
        }

        @Override // androidx.transition.Transition.g
        public void d(Transition transition) {
            transition.f0(this);
            this.a.setVisibility(8);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.b.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.g
        public /* synthetic */ void f(Transition transition, boolean z) {
            k43.b(this, transition, z);
        }

        @Override // androidx.transition.Transition.g
        public void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void e(Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void g(Transition transition) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements Transition.g {
        final /* synthetic */ Runnable a;

        d(Runnable runnable) {
            this.a = runnable;
        }

        @Override // androidx.transition.Transition.g
        public /* synthetic */ void c(Transition transition, boolean z) {
            k43.a(this, transition, z);
        }

        @Override // androidx.transition.Transition.g
        public void d(Transition transition) {
            this.a.run();
        }

        @Override // androidx.transition.Transition.g
        public /* synthetic */ void f(Transition transition, boolean z) {
            k43.b(this, transition, z);
        }

        @Override // androidx.transition.Transition.g
        public void a(Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void e(Transition transition) {
        }

        @Override // androidx.transition.Transition.g
        public void g(Transition transition) {
        }
    }
}
