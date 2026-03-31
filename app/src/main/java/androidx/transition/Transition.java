package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.transition.Transition;
import defpackage.ab3;
import defpackage.k53;
import defpackage.l43;
import defpackage.ye1;
import defpackage.z7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    private static final Animator[] V = new Animator[0];
    private static final int[] W = {2, 1, 3, 4};
    private static final PathMotion X = new a();
    private static ThreadLocal Y = new ThreadLocal();
    private ArrayList F;
    private ArrayList G;
    private g[] H;
    l43 R;
    private f S;
    private z7 T;
    private String m = getClass().getName();
    private long n = -1;
    long o = -1;
    private TimeInterpolator p = null;
    ArrayList q = new ArrayList();
    ArrayList r = new ArrayList();
    private ArrayList s = null;
    private ArrayList t = null;
    private ArrayList u = null;
    private ArrayList v = null;
    private ArrayList w = null;
    private ArrayList x = null;
    private ArrayList y = null;
    private ArrayList z = null;
    private ArrayList A = null;
    private z B = new z();
    private z C = new z();
    TransitionSet D = null;
    private int[] E = W;
    boolean I = false;
    ArrayList J = new ArrayList();
    private Animator[] K = V;
    int L = 0;
    private boolean M = false;
    boolean N = false;
    private Transition O = null;
    private ArrayList P = null;
    ArrayList Q = new ArrayList();
    private PathMotion U = X;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends PathMotion {
        a() {
        }

        @Override // androidx.transition.PathMotion
        public Path a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends AnimatorListenerAdapter {
        final /* synthetic */ z7 a;

        b(z7 z7Var) {
            this.a = z7Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.remove(animator);
            Transition.this.J.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Transition.this.J.add(animator);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.v();
            animator.removeListener(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class d {
        View a;
        String b;
        y c;
        WindowId d;
        Transition e;
        Animator f;

        d(View view, String str, Transition transition, WindowId windowId, y yVar, Animator animator) {
            this.a = view;
            this.b = str;
            this.c = yVar;
            this.d = windowId;
            this.e = transition;
            this.f = animator;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class e {
        static ArrayList a(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
            }
            return arrayList;
        }

        static ArrayList b(ArrayList arrayList, Object obj) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(obj);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class f {
        public abstract Rect a(Transition transition);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface g {
        void a(Transition transition);

        void b(Transition transition);

        void c(Transition transition, boolean z);

        void d(Transition transition);

        void e(Transition transition);

        void f(Transition transition, boolean z);

        void g(Transition transition);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface h {
        public static final h a = new h() { // from class: androidx.transition.p
            @Override // androidx.transition.Transition.h
            public final void a(Transition.g gVar, Transition transition, boolean z) {
                gVar.f(transition, z);
            }
        };
        public static final h b = new h() { // from class: androidx.transition.q
            @Override // androidx.transition.Transition.h
            public final void a(Transition.g gVar, Transition transition, boolean z) {
                gVar.c(transition, z);
            }
        };
        public static final h c = new h() { // from class: androidx.transition.r
            @Override // androidx.transition.Transition.h
            public final void a(Transition.g gVar, Transition transition, boolean z) {
                gVar.e(transition);
            }
        };
        public static final h d = new h() { // from class: androidx.transition.s
            @Override // androidx.transition.Transition.h
            public final void a(Transition.g gVar, Transition transition, boolean z) {
                gVar.b(transition);
            }
        };
        public static final h e = new h() { // from class: androidx.transition.t
            @Override // androidx.transition.Transition.h
            public final void a(Transition.g gVar, Transition transition, boolean z) {
                gVar.g(transition);
            }
        };

        void a(g gVar, Transition transition, boolean z);
    }

    public Transition() {
    }

    private static z7 J() {
        z7 z7Var = (z7) Y.get();
        if (z7Var != null) {
            return z7Var;
        }
        z7 z7Var2 = new z7();
        Y.set(z7Var2);
        return z7Var2;
    }

    private static boolean S(int i) {
        return i >= 1 && i <= 4;
    }

    private static boolean U(y yVar, y yVar2, String str) {
        Object obj = yVar.a.get(str);
        Object obj2 = yVar2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void V(z7 z7Var, z7 z7Var2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) sparseArray.valueAt(i);
            if (view2 != null && T(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i))) != null && T(view)) {
                y yVar = (y) z7Var.get(view2);
                y yVar2 = (y) z7Var2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.F.add(yVar);
                    this.G.add(yVar2);
                    z7Var.remove(view2);
                    z7Var2.remove(view);
                }
            }
        }
    }

    private void W(z7 z7Var, z7 z7Var2) {
        y yVar;
        for (int size = z7Var.size() - 1; size >= 0; size--) {
            View view = (View) z7Var.i(size);
            if (view != null && T(view) && (yVar = (y) z7Var2.remove(view)) != null && T(yVar.b)) {
                this.F.add((y) z7Var.k(size));
                this.G.add(yVar);
            }
        }
    }

    private void X(z7 z7Var, z7 z7Var2, ye1 ye1Var, ye1 ye1Var2) {
        View view;
        int p = ye1Var.p();
        for (int i = 0; i < p; i++) {
            View view2 = (View) ye1Var.q(i);
            if (view2 != null && T(view2) && (view = (View) ye1Var2.g(ye1Var.k(i))) != null && T(view)) {
                y yVar = (y) z7Var.get(view2);
                y yVar2 = (y) z7Var2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.F.add(yVar);
                    this.G.add(yVar2);
                    z7Var.remove(view2);
                    z7Var2.remove(view);
                }
            }
        }
    }

    private void Y(z7 z7Var, z7 z7Var2, z7 z7Var3, z7 z7Var4) {
        View view;
        int size = z7Var3.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) z7Var3.m(i);
            if (view2 != null && T(view2) && (view = (View) z7Var4.get(z7Var3.i(i))) != null && T(view)) {
                y yVar = (y) z7Var.get(view2);
                y yVar2 = (y) z7Var2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.F.add(yVar);
                    this.G.add(yVar2);
                    z7Var.remove(view2);
                    z7Var2.remove(view);
                }
            }
        }
    }

    private void Z(z zVar, z zVar2) {
        z7 z7Var = new z7(zVar.a);
        z7 z7Var2 = new z7(zVar2.a);
        int i = 0;
        while (true) {
            int[] iArr = this.E;
            if (i >= iArr.length) {
                f(z7Var, z7Var2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                W(z7Var, z7Var2);
            } else if (i2 == 2) {
                Y(z7Var, z7Var2, zVar.d, zVar2.d);
            } else if (i2 == 3) {
                V(z7Var, z7Var2, zVar.b, zVar2.b);
            } else if (i2 == 4) {
                X(z7Var, z7Var2, zVar.c, zVar2.c);
            }
            i++;
        }
    }

    private void a0(Transition transition, h hVar, boolean z) {
        Transition transition2 = this.O;
        if (transition2 != null) {
            transition2.a0(transition, hVar, z);
        }
        ArrayList arrayList = this.P;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.P.size();
        g[] gVarArr = this.H;
        if (gVarArr == null) {
            gVarArr = new g[size];
        }
        this.H = null;
        g[] gVarArr2 = (g[]) this.P.toArray(gVarArr);
        for (int i = 0; i < size; i++) {
            hVar.a(gVarArr2[i], transition, z);
            gVarArr2[i] = null;
        }
        this.H = gVarArr2;
    }

    private static int[] c0(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if ("id".equalsIgnoreCase(trim)) {
                iArr[i] = 3;
            } else if ("instance".equalsIgnoreCase(trim)) {
                iArr[i] = 1;
            } else if ("name".equalsIgnoreCase(trim)) {
                iArr[i] = 2;
            } else if ("itemId".equalsIgnoreCase(trim)) {
                iArr[i] = 4;
            } else {
                if (!trim.isEmpty()) {
                    throw new InflateException("Unknown match type in matchOrder: '" + trim + "'");
                }
                int[] iArr2 = new int[iArr.length - 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                i--;
                iArr = iArr2;
            }
            i++;
        }
        return iArr;
    }

    private void f(z7 z7Var, z7 z7Var2) {
        for (int i = 0; i < z7Var.size(); i++) {
            y yVar = (y) z7Var.m(i);
            if (T(yVar.b)) {
                this.F.add(yVar);
                this.G.add(null);
            }
        }
        for (int i2 = 0; i2 < z7Var2.size(); i2++) {
            y yVar2 = (y) z7Var2.m(i2);
            if (T(yVar2.b)) {
                this.G.add(yVar2);
                this.F.add(null);
            }
        }
    }

    private static void g(z zVar, View view, y yVar) {
        zVar.a.put(view, yVar);
        int id = view.getId();
        if (id >= 0) {
            if (zVar.b.indexOfKey(id) >= 0) {
                zVar.b.put(id, null);
            } else {
                zVar.b.put(id, view);
            }
        }
        String G = ab3.G(view);
        if (G != null) {
            if (zVar.d.containsKey(G)) {
                zVar.d.put(G, null);
            } else {
                zVar.d.put(G, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (zVar.c.i(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    zVar.c.m(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) zVar.c.g(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    zVar.c.m(itemIdAtPosition, null);
                }
            }
        }
    }

    private static boolean h(int[] iArr, int i) {
        int i2 = iArr[i];
        for (int i3 = 0; i3 < i; i3++) {
            if (iArr[i3] == i2) {
                return true;
            }
        }
        return false;
    }

    private void i0(Animator animator, z7 z7Var) {
        if (animator != null) {
            animator.addListener(new b(z7Var));
            i(animator);
        }
    }

    private void n(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.u;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.v;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.w;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (((Class) this.w.get(i)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    y yVar = new y(view);
                    if (z) {
                        p(yVar);
                    } else {
                        m(yVar);
                    }
                    yVar.c.add(this);
                    o(yVar);
                    if (z) {
                        g(this.B, view, yVar);
                    } else {
                        g(this.C, view, yVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.y;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.z;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.A;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (((Class) this.A.get(i2)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                n(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    private ArrayList y(ArrayList arrayList, Class cls, boolean z) {
        return cls != null ? z ? e.a(arrayList, cls) : e.b(arrayList, cls) : arrayList;
    }

    private ArrayList z(ArrayList arrayList, View view, boolean z) {
        return view != null ? z ? e.a(arrayList, view) : e.b(arrayList, view) : arrayList;
    }

    public long A() {
        return this.o;
    }

    public Rect B() {
        f fVar = this.S;
        if (fVar == null) {
            return null;
        }
        return fVar.a(this);
    }

    public f C() {
        return this.S;
    }

    public TimeInterpolator D() {
        return this.p;
    }

    y E(View view, boolean z) {
        TransitionSet transitionSet = this.D;
        if (transitionSet != null) {
            return transitionSet.E(view, z);
        }
        ArrayList arrayList = z ? this.F : this.G;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            y yVar = (y) arrayList.get(i);
            if (yVar == null) {
                return null;
            }
            if (yVar.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (y) (z ? this.G : this.F).get(i);
        }
        return null;
    }

    public String F() {
        return this.m;
    }

    public PathMotion G() {
        return this.U;
    }

    public l43 H() {
        return this.R;
    }

    public final Transition I() {
        TransitionSet transitionSet = this.D;
        return transitionSet != null ? transitionSet.I() : this;
    }

    public long K() {
        return this.n;
    }

    public List L() {
        return this.q;
    }

    public List M() {
        return this.s;
    }

    public List N() {
        return this.t;
    }

    public List O() {
        return this.r;
    }

    public String[] P() {
        return null;
    }

    public y Q(View view, boolean z) {
        TransitionSet transitionSet = this.D;
        if (transitionSet != null) {
            return transitionSet.Q(view, z);
        }
        return (y) (z ? this.B : this.C).a.get(view);
    }

    public boolean R(y yVar, y yVar2) {
        if (yVar != null && yVar2 != null) {
            String[] P = P();
            if (P != null) {
                for (String str : P) {
                    if (U(yVar, yVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = yVar.a.keySet().iterator();
                while (it.hasNext()) {
                    if (U(yVar, yVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean T(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.u;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.v;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.w;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.w.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.x != null && ab3.G(view) != null && this.x.contains(ab3.G(view))) {
            return false;
        }
        if ((this.q.size() == 0 && this.r.size() == 0 && (((arrayList = this.t) == null || arrayList.isEmpty()) && ((arrayList2 = this.s) == null || arrayList2.isEmpty()))) || this.q.contains(Integer.valueOf(id)) || this.r.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.s;
        if (arrayList6 != null && arrayList6.contains(ab3.G(view))) {
            return true;
        }
        if (this.t != null) {
            for (int i2 = 0; i2 < this.t.size(); i2++) {
                if (((Class) this.t.get(i2)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Transition a(g gVar) {
        if (this.P == null) {
            this.P = new ArrayList();
        }
        this.P.add(gVar);
        return this;
    }

    void b0(h hVar, boolean z) {
        a0(this, hVar, z);
    }

    public Transition d(View view) {
        this.r.add(view);
        return this;
    }

    public void d0(View view) {
        if (this.N) {
            return;
        }
        int size = this.J.size();
        Animator[] animatorArr = (Animator[]) this.J.toArray(this.K);
        this.K = V;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.K = animatorArr;
        b0(h.d, false);
        this.M = true;
    }

    void e0(ViewGroup viewGroup) {
        d dVar;
        this.F = new ArrayList();
        this.G = new ArrayList();
        Z(this.B, this.C);
        z7 J = J();
        int size = J.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = (Animator) J.i(i);
            if (animator != null && (dVar = (d) J.get(animator)) != null && dVar.a != null && windowId.equals(dVar.d)) {
                y yVar = dVar.c;
                View view = dVar.a;
                y Q = Q(view, true);
                y E = E(view, true);
                if (Q == null && E == null) {
                    E = (y) this.C.a.get(view);
                }
                if ((Q != null || E != null) && dVar.e.R(yVar, E)) {
                    dVar.e.I().getClass();
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        J.remove(animator);
                    }
                }
            }
        }
        u(viewGroup, this.B, this.C, this.F, this.G);
        j0();
    }

    public Transition f0(g gVar) {
        Transition transition;
        ArrayList arrayList = this.P;
        if (arrayList != null) {
            if (!arrayList.remove(gVar) && (transition = this.O) != null) {
                transition.f0(gVar);
            }
            if (this.P.size() == 0) {
                this.P = null;
            }
        }
        return this;
    }

    public Transition g0(View view) {
        this.r.remove(view);
        return this;
    }

    public void h0(View view) {
        if (this.M) {
            if (!this.N) {
                int size = this.J.size();
                Animator[] animatorArr = (Animator[]) this.J.toArray(this.K);
                this.K = V;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.K = animatorArr;
                b0(h.e, false);
            }
            this.M = false;
        }
    }

    protected void i(Animator animator) {
        if (animator == null) {
            v();
            return;
        }
        if (A() >= 0) {
            animator.setDuration(A());
        }
        if (K() >= 0) {
            animator.setStartDelay(K() + animator.getStartDelay());
        }
        if (D() != null) {
            animator.setInterpolator(D());
        }
        animator.addListener(new c());
        animator.start();
    }

    protected void j0() {
        r0();
        z7 J = J();
        ArrayList arrayList = this.Q;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (J.containsKey(animator)) {
                r0();
                i0(animator, J);
            }
        }
        this.Q.clear();
        v();
    }

    protected void k() {
        int size = this.J.size();
        Animator[] animatorArr = (Animator[]) this.J.toArray(this.K);
        this.K = V;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.K = animatorArr;
        b0(h.c, false);
    }

    public Transition k0(long j) {
        this.o = j;
        return this;
    }

    public void l0(f fVar) {
        this.S = fVar;
    }

    public abstract void m(y yVar);

    public Transition m0(TimeInterpolator timeInterpolator) {
        this.p = timeInterpolator;
        return this;
    }

    public void n0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.E = W;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!S(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (h(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.E = (int[]) iArr.clone();
    }

    void o(y yVar) {
        String[] b2;
        if (this.R == null || yVar.a.isEmpty() || (b2 = this.R.b()) == null) {
            return;
        }
        for (String str : b2) {
            if (!yVar.a.containsKey(str)) {
                this.R.a(yVar);
                return;
            }
        }
    }

    public void o0(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.U = X;
        } else {
            this.U = pathMotion;
        }
    }

    public abstract void p(y yVar);

    public void p0(l43 l43Var) {
        this.R = l43Var;
    }

    void q(ViewGroup viewGroup, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        z7 z7Var;
        r(z);
        if ((this.q.size() > 0 || this.r.size() > 0) && (((arrayList = this.s) == null || arrayList.isEmpty()) && ((arrayList2 = this.t) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.q.size(); i++) {
                View findViewById = viewGroup.findViewById(((Integer) this.q.get(i)).intValue());
                if (findViewById != null) {
                    y yVar = new y(findViewById);
                    if (z) {
                        p(yVar);
                    } else {
                        m(yVar);
                    }
                    yVar.c.add(this);
                    o(yVar);
                    if (z) {
                        g(this.B, findViewById, yVar);
                    } else {
                        g(this.C, findViewById, yVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.r.size(); i2++) {
                View view = (View) this.r.get(i2);
                y yVar2 = new y(view);
                if (z) {
                    p(yVar2);
                } else {
                    m(yVar2);
                }
                yVar2.c.add(this);
                o(yVar2);
                if (z) {
                    g(this.B, view, yVar2);
                } else {
                    g(this.C, view, yVar2);
                }
            }
        } else {
            n(viewGroup, z);
        }
        if (z || (z7Var = this.T) == null) {
            return;
        }
        int size = z7Var.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add((View) this.B.d.remove((String) this.T.i(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.B.d.put((String) this.T.m(i4), view2);
            }
        }
    }

    public Transition q0(long j) {
        this.n = j;
        return this;
    }

    void r(boolean z) {
        if (z) {
            this.B.a.clear();
            this.B.b.clear();
            this.B.c.d();
        } else {
            this.C.a.clear();
            this.C.b.clear();
            this.C.c.d();
        }
    }

    protected void r0() {
        if (this.L == 0) {
            b0(h.a, false);
            this.N = false;
        }
        this.L++;
    }

    @Override // 
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.Q = new ArrayList();
            transition.B = new z();
            transition.C = new z();
            transition.F = null;
            transition.G = null;
            transition.O = this;
            transition.P = null;
            return transition;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    String s0(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.o != -1) {
            sb.append("dur(");
            sb.append(this.o);
            sb.append(") ");
        }
        if (this.n != -1) {
            sb.append("dly(");
            sb.append(this.n);
            sb.append(") ");
        }
        if (this.p != null) {
            sb.append("interp(");
            sb.append(this.p);
            sb.append(") ");
        }
        if (this.q.size() > 0 || this.r.size() > 0) {
            sb.append("tgts(");
            if (this.q.size() > 0) {
                for (int i = 0; i < this.q.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.q.get(i));
                }
            }
            if (this.r.size() > 0) {
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.r.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public Animator t(ViewGroup viewGroup, y yVar, y yVar2) {
        return null;
    }

    public String toString() {
        return s0("");
    }

    void u(ViewGroup viewGroup, z zVar, z zVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator t;
        int i;
        int i2;
        View view;
        y yVar;
        Animator animator;
        y yVar2;
        int i3;
        z7 J = J();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        I().getClass();
        long j = Long.MAX_VALUE;
        int i4 = 0;
        while (i4 < size) {
            y yVar3 = (y) arrayList.get(i4);
            y yVar4 = (y) arrayList2.get(i4);
            if (yVar3 != null && !yVar3.c.contains(this)) {
                yVar3 = null;
            }
            if (yVar4 != null && !yVar4.c.contains(this)) {
                yVar4 = null;
            }
            if (!(yVar3 == null && yVar4 == null) && ((yVar3 == null || yVar4 == null || R(yVar3, yVar4)) && (t = t(viewGroup, yVar3, yVar4)) != null)) {
                if (yVar4 != null) {
                    view = yVar4.b;
                    String[] P = P();
                    if (P != null && P.length > 0) {
                        yVar2 = new y(view);
                        i = size;
                        y yVar5 = (y) zVar2.a.get(view);
                        i2 = i4;
                        if (yVar5 != null) {
                            int i5 = 0;
                            while (i5 < P.length) {
                                Map map = yVar2.a;
                                String[] strArr = P;
                                String str = strArr[i5];
                                map.put(str, yVar5.a.get(str));
                                i5++;
                                P = strArr;
                            }
                        }
                        int size2 = J.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                animator = t;
                                break;
                            }
                            d dVar = (d) J.get((Animator) J.i(i6));
                            if (dVar.c != null && dVar.a == view) {
                                i3 = size2;
                                if (dVar.b.equals(F()) && dVar.c.equals(yVar2)) {
                                    animator = null;
                                    break;
                                }
                            } else {
                                i3 = size2;
                            }
                            i6++;
                            size2 = i3;
                        }
                    } else {
                        i = size;
                        i2 = i4;
                        animator = t;
                        yVar2 = null;
                    }
                    t = animator;
                    yVar = yVar2;
                } else {
                    i = size;
                    i2 = i4;
                    view = yVar3.b;
                    yVar = null;
                }
                if (t != null) {
                    l43 l43Var = this.R;
                    if (l43Var != null) {
                        long c2 = l43Var.c(viewGroup, this, yVar3, yVar4);
                        sparseIntArray.put(this.Q.size(), (int) c2);
                        j = Math.min(c2, j);
                    }
                    J.put(t, new d(view, F(), this, viewGroup.getWindowId(), yVar, t));
                    this.Q.add(t);
                    j = j;
                }
            } else {
                i = size;
                i2 = i4;
            }
            i4 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                d dVar2 = (d) J.get((Animator) this.Q.get(sparseIntArray.keyAt(i7)));
                dVar2.f.setStartDelay((sparseIntArray.valueAt(i7) - j) + dVar2.f.getStartDelay());
            }
        }
    }

    protected void v() {
        int i = this.L - 1;
        this.L = i;
        if (i == 0) {
            b0(h.b, false);
            for (int i2 = 0; i2 < this.B.c.p(); i2++) {
                View view = (View) this.B.c.q(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < this.C.c.p(); i3++) {
                View view2 = (View) this.C.c.q(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.N = true;
        }
    }

    public Transition w(View view, boolean z) {
        this.v = z(this.v, view, z);
        return this;
    }

    public Transition x(Class cls, boolean z) {
        this.w = y(this.w, cls, z);
        return this;
    }

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long g2 = k53.g(obtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (g2 >= 0) {
            k0(g2);
        }
        long g3 = k53.g(obtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (g3 > 0) {
            q0(g3);
        }
        int h2 = k53.h(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (h2 > 0) {
            m0(AnimationUtils.loadInterpolator(context, h2));
        }
        String i = k53.i(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (i != null) {
            n0(c0(i));
        }
        obtainStyledAttributes.recycle();
    }
}
