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
import defpackage.c8;
import defpackage.ix2;
import defpackage.rs2;
import defpackage.ur2;
import defpackage.w91;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class Transition implements Cloneable {
    private static final Animator[] V = new Animator[0];
    private static final int[] W = {2, 1, 3, 4};
    private static final PathMotion X = new a();
    private static ThreadLocal Y = new ThreadLocal();
    private ArrayList F;
    private ArrayList G;
    private f[] H;
    ur2 R;
    private e S;
    private c8 T;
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends AnimatorListenerAdapter {
        final /* synthetic */ c8 a;

        b(c8 c8Var) {
            this.a = c8Var;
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Transition.this.u();
            animator.removeListener(this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class e {
        public abstract Rect a(Transition transition);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface f {
        void a(Transition transition);

        void b(Transition transition);

        void c(Transition transition, boolean z);

        void d(Transition transition);

        void e(Transition transition);

        void f(Transition transition, boolean z);

        void g(Transition transition);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface g {
        public static final g a = new g() { // from class: androidx.transition.p
            @Override // androidx.transition.Transition.g
            public final void a(Transition.f fVar, Transition transition, boolean z) {
                fVar.f(transition, z);
            }
        };
        public static final g b = new g() { // from class: androidx.transition.q
            @Override // androidx.transition.Transition.g
            public final void a(Transition.f fVar, Transition transition, boolean z) {
                fVar.c(transition, z);
            }
        };
        public static final g c = new g() { // from class: androidx.transition.r
            @Override // androidx.transition.Transition.g
            public final void a(Transition.f fVar, Transition transition, boolean z) {
                fVar.e(transition);
            }
        };
        public static final g d = new g() { // from class: androidx.transition.s
            @Override // androidx.transition.Transition.g
            public final void a(Transition.f fVar, Transition transition, boolean z) {
                fVar.b(transition);
            }
        };
        public static final g e = new g() { // from class: androidx.transition.t
            @Override // androidx.transition.Transition.g
            public final void a(Transition.f fVar, Transition transition, boolean z) {
                fVar.g(transition);
            }
        };

        void a(f fVar, Transition transition, boolean z);
    }

    public Transition() {
    }

    private static c8 E() {
        c8 c8Var = (c8) Y.get();
        if (c8Var != null) {
            return c8Var;
        }
        c8 c8Var2 = new c8();
        Y.set(c8Var2);
        return c8Var2;
    }

    private static boolean N(int i) {
        return i >= 1 && i <= 4;
    }

    private static boolean P(y yVar, y yVar2, String str) {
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

    private void Q(c8 c8Var, c8 c8Var2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) sparseArray.valueAt(i);
            if (view2 != null && O(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i))) != null && O(view)) {
                y yVar = (y) c8Var.get(view2);
                y yVar2 = (y) c8Var2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.F.add(yVar);
                    this.G.add(yVar2);
                    c8Var.remove(view2);
                    c8Var2.remove(view);
                }
            }
        }
    }

    private void R(c8 c8Var, c8 c8Var2) {
        y yVar;
        for (int size = c8Var.size() - 1; size >= 0; size--) {
            View view = (View) c8Var.i(size);
            if (view != null && O(view) && (yVar = (y) c8Var2.remove(view)) != null && O(yVar.b)) {
                this.F.add((y) c8Var.k(size));
                this.G.add(yVar);
            }
        }
    }

    private void S(c8 c8Var, c8 c8Var2, w91 w91Var, w91 w91Var2) {
        View view;
        int o = w91Var.o();
        for (int i = 0; i < o; i++) {
            View view2 = (View) w91Var.p(i);
            if (view2 != null && O(view2) && (view = (View) w91Var2.g(w91Var.k(i))) != null && O(view)) {
                y yVar = (y) c8Var.get(view2);
                y yVar2 = (y) c8Var2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.F.add(yVar);
                    this.G.add(yVar2);
                    c8Var.remove(view2);
                    c8Var2.remove(view);
                }
            }
        }
    }

    private void T(c8 c8Var, c8 c8Var2, c8 c8Var3, c8 c8Var4) {
        View view;
        int size = c8Var3.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) c8Var3.m(i);
            if (view2 != null && O(view2) && (view = (View) c8Var4.get(c8Var3.i(i))) != null && O(view)) {
                y yVar = (y) c8Var.get(view2);
                y yVar2 = (y) c8Var2.get(view);
                if (yVar != null && yVar2 != null) {
                    this.F.add(yVar);
                    this.G.add(yVar2);
                    c8Var.remove(view2);
                    c8Var2.remove(view);
                }
            }
        }
    }

    private void U(z zVar, z zVar2) {
        c8 c8Var = new c8(zVar.a);
        c8 c8Var2 = new c8(zVar2.a);
        int i = 0;
        while (true) {
            int[] iArr = this.E;
            if (i >= iArr.length) {
                f(c8Var, c8Var2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                R(c8Var, c8Var2);
            } else if (i2 == 2) {
                T(c8Var, c8Var2, zVar.d, zVar2.d);
            } else if (i2 == 3) {
                Q(c8Var, c8Var2, zVar.b, zVar2.b);
            } else if (i2 == 4) {
                S(c8Var, c8Var2, zVar.c, zVar2.c);
            }
            i++;
        }
    }

    private void V(Transition transition, g gVar, boolean z) {
        Transition transition2 = this.O;
        if (transition2 != null) {
            transition2.V(transition, gVar, z);
        }
        ArrayList arrayList = this.P;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.P.size();
        f[] fVarArr = this.H;
        if (fVarArr == null) {
            fVarArr = new f[size];
        }
        this.H = null;
        f[] fVarArr2 = (f[]) this.P.toArray(fVarArr);
        for (int i = 0; i < size; i++) {
            gVar.a(fVarArr2[i], transition, z);
            fVarArr2[i] = null;
        }
        this.H = fVarArr2;
    }

    private static int[] X(String str) {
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

    private void d0(Animator animator, c8 c8Var) {
        if (animator != null) {
            animator.addListener(new b(c8Var));
            j(animator);
        }
    }

    private void f(c8 c8Var, c8 c8Var2) {
        for (int i = 0; i < c8Var.size(); i++) {
            y yVar = (y) c8Var.m(i);
            if (O(yVar.b)) {
                this.F.add(yVar);
                this.G.add(null);
            }
        }
        for (int i2 = 0; i2 < c8Var2.size(); i2++) {
            y yVar2 = (y) c8Var2.m(i2);
            if (O(yVar2.b)) {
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
        String L = ix2.L(view);
        if (L != null) {
            if (zVar.d.containsKey(L)) {
                zVar.d.put(L, null);
            } else {
                zVar.d.put(L, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (zVar.c.j(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    zVar.c.l(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) zVar.c.g(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    zVar.c.l(itemIdAtPosition, null);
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

    private void m(View view, boolean z) {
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
                        o(yVar);
                    } else {
                        l(yVar);
                    }
                    yVar.c.add(this);
                    n(yVar);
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
                                m(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    public String A() {
        return this.m;
    }

    public PathMotion B() {
        return this.U;
    }

    public ur2 C() {
        return this.R;
    }

    public final Transition D() {
        TransitionSet transitionSet = this.D;
        return transitionSet != null ? transitionSet.D() : this;
    }

    public long F() {
        return this.n;
    }

    public List G() {
        return this.q;
    }

    public List H() {
        return this.s;
    }

    public List I() {
        return this.t;
    }

    public List J() {
        return this.r;
    }

    public String[] K() {
        return null;
    }

    public y L(View view, boolean z) {
        TransitionSet transitionSet = this.D;
        if (transitionSet != null) {
            return transitionSet.L(view, z);
        }
        return (y) (z ? this.B : this.C).a.get(view);
    }

    public boolean M(y yVar, y yVar2) {
        if (yVar != null && yVar2 != null) {
            String[] K = K();
            if (K != null) {
                for (String str : K) {
                    if (P(yVar, yVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = yVar.a.keySet().iterator();
                while (it.hasNext()) {
                    if (P(yVar, yVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean O(View view) {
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
        if (this.x != null && ix2.L(view) != null && this.x.contains(ix2.L(view))) {
            return false;
        }
        if ((this.q.size() == 0 && this.r.size() == 0 && (((arrayList = this.t) == null || arrayList.isEmpty()) && ((arrayList2 = this.s) == null || arrayList2.isEmpty()))) || this.q.contains(Integer.valueOf(id)) || this.r.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.s;
        if (arrayList6 != null && arrayList6.contains(ix2.L(view))) {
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

    void W(g gVar, boolean z) {
        V(this, gVar, z);
    }

    public void Y(View view) {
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
        W(g.d, false);
        this.M = true;
    }

    void Z(ViewGroup viewGroup) {
        d dVar;
        this.F = new ArrayList();
        this.G = new ArrayList();
        U(this.B, this.C);
        c8 E = E();
        int size = E.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = (Animator) E.i(i);
            if (animator != null && (dVar = (d) E.get(animator)) != null && dVar.a != null && windowId.equals(dVar.d)) {
                y yVar = dVar.c;
                View view = dVar.a;
                y L = L(view, true);
                y z = z(view, true);
                if (L == null && z == null) {
                    z = (y) this.C.a.get(view);
                }
                if ((L != null || z != null) && dVar.e.M(yVar, z)) {
                    dVar.e.D().getClass();
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        E.remove(animator);
                    }
                }
            }
        }
        t(viewGroup, this.B, this.C, this.F, this.G);
        e0();
    }

    public Transition a0(f fVar) {
        Transition transition;
        ArrayList arrayList = this.P;
        if (arrayList != null) {
            if (!arrayList.remove(fVar) && (transition = this.O) != null) {
                transition.a0(fVar);
            }
            if (this.P.size() == 0) {
                this.P = null;
            }
        }
        return this;
    }

    public Transition b(f fVar) {
        if (this.P == null) {
            this.P = new ArrayList();
        }
        this.P.add(fVar);
        return this;
    }

    public Transition b0(View view) {
        this.r.remove(view);
        return this;
    }

    public void c0(View view) {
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
                W(g.e, false);
            }
            this.M = false;
        }
    }

    public Transition d(View view) {
        this.r.add(view);
        return this;
    }

    protected void e0() {
        m0();
        c8 E = E();
        ArrayList arrayList = this.Q;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Animator animator = (Animator) obj;
            if (E.containsKey(animator)) {
                m0();
                d0(animator, E);
            }
        }
        this.Q.clear();
        u();
    }

    public Transition f0(long j) {
        this.o = j;
        return this;
    }

    public void g0(e eVar) {
        this.S = eVar;
    }

    public Transition h0(TimeInterpolator timeInterpolator) {
        this.p = timeInterpolator;
        return this;
    }

    public void i0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.E = W;
            return;
        }
        for (int i = 0; i < iArr.length; i++) {
            if (!N(iArr[i])) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            if (h(iArr, i)) {
                throw new IllegalArgumentException("matches contains a duplicate value");
            }
        }
        this.E = (int[]) iArr.clone();
    }

    protected void j(Animator animator) {
        if (animator == null) {
            u();
            return;
        }
        if (v() >= 0) {
            animator.setDuration(v());
        }
        if (F() >= 0) {
            animator.setStartDelay(F() + animator.getStartDelay());
        }
        if (y() != null) {
            animator.setInterpolator(y());
        }
        animator.addListener(new c());
        animator.start();
    }

    public void j0(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.U = X;
        } else {
            this.U = pathMotion;
        }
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
        W(g.c, false);
    }

    public void k0(ur2 ur2Var) {
        this.R = ur2Var;
    }

    public abstract void l(y yVar);

    public Transition l0(long j) {
        this.n = j;
        return this;
    }

    protected void m0() {
        if (this.L == 0) {
            W(g.a, false);
            this.N = false;
        }
        this.L++;
    }

    void n(y yVar) {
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

    String n0(String str) {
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

    public abstract void o(y yVar);

    void p(ViewGroup viewGroup, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        c8 c8Var;
        q(z);
        if ((this.q.size() > 0 || this.r.size() > 0) && (((arrayList = this.s) == null || arrayList.isEmpty()) && ((arrayList2 = this.t) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.q.size(); i++) {
                View findViewById = viewGroup.findViewById(((Integer) this.q.get(i)).intValue());
                if (findViewById != null) {
                    y yVar = new y(findViewById);
                    if (z) {
                        o(yVar);
                    } else {
                        l(yVar);
                    }
                    yVar.c.add(this);
                    n(yVar);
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
                    o(yVar2);
                } else {
                    l(yVar2);
                }
                yVar2.c.add(this);
                n(yVar2);
                if (z) {
                    g(this.B, view, yVar2);
                } else {
                    g(this.C, view, yVar2);
                }
            }
        } else {
            m(viewGroup, z);
        }
        if (z || (c8Var = this.T) == null) {
            return;
        }
        int size = c8Var.size();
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

    void q(boolean z) {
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

    @Override // 
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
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

    public Animator s(ViewGroup viewGroup, y yVar, y yVar2) {
        return null;
    }

    void t(ViewGroup viewGroup, z zVar, z zVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator s;
        int i;
        int i2;
        View view;
        y yVar;
        Animator animator;
        y yVar2;
        int i3;
        c8 E = E();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        D().getClass();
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
            if (!(yVar3 == null && yVar4 == null) && ((yVar3 == null || yVar4 == null || M(yVar3, yVar4)) && (s = s(viewGroup, yVar3, yVar4)) != null)) {
                if (yVar4 != null) {
                    view = yVar4.b;
                    String[] K = K();
                    if (K != null && K.length > 0) {
                        yVar2 = new y(view);
                        i = size;
                        y yVar5 = (y) zVar2.a.get(view);
                        i2 = i4;
                        if (yVar5 != null) {
                            int i5 = 0;
                            while (i5 < K.length) {
                                Map map = yVar2.a;
                                String[] strArr = K;
                                String str = strArr[i5];
                                map.put(str, yVar5.a.get(str));
                                i5++;
                                K = strArr;
                            }
                        }
                        int size2 = E.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                animator = s;
                                break;
                            }
                            d dVar = (d) E.get((Animator) E.i(i6));
                            if (dVar.c != null && dVar.a == view) {
                                i3 = size2;
                                if (dVar.b.equals(A()) && dVar.c.equals(yVar2)) {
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
                        animator = s;
                        yVar2 = null;
                    }
                    s = animator;
                    yVar = yVar2;
                } else {
                    i = size;
                    i2 = i4;
                    view = yVar3.b;
                    yVar = null;
                }
                if (s != null) {
                    ur2 ur2Var = this.R;
                    if (ur2Var != null) {
                        long c2 = ur2Var.c(viewGroup, this, yVar3, yVar4);
                        sparseIntArray.put(this.Q.size(), (int) c2);
                        j = Math.min(c2, j);
                    }
                    E.put(s, new d(view, A(), this, viewGroup.getWindowId(), yVar, s));
                    this.Q.add(s);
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
                d dVar2 = (d) E.get((Animator) this.Q.get(sparseIntArray.keyAt(i7)));
                dVar2.f.setStartDelay((sparseIntArray.valueAt(i7) - j) + dVar2.f.getStartDelay());
            }
        }
    }

    public String toString() {
        return n0("");
    }

    protected void u() {
        int i = this.L - 1;
        this.L = i;
        if (i == 0) {
            W(g.b, false);
            for (int i2 = 0; i2 < this.B.c.o(); i2++) {
                View view = (View) this.B.c.p(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < this.C.c.o(); i3++) {
                View view2 = (View) this.C.c.p(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.N = true;
        }
    }

    public long v() {
        return this.o;
    }

    public Rect w() {
        e eVar = this.S;
        if (eVar == null) {
            return null;
        }
        return eVar.a(this);
    }

    public e x() {
        return this.S;
    }

    public TimeInterpolator y() {
        return this.p;
    }

    y z(View view, boolean z) {
        TransitionSet transitionSet = this.D;
        if (transitionSet != null) {
            return transitionSet.z(view, z);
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

    public Transition(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long g2 = rs2.g(obtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (g2 >= 0) {
            f0(g2);
        }
        long g3 = rs2.g(obtainStyledAttributes, xmlResourceParser, "startDelay", 2, -1);
        if (g3 > 0) {
            l0(g3);
        }
        int h = rs2.h(obtainStyledAttributes, xmlResourceParser, "interpolator", 0, 0);
        if (h > 0) {
            h0(AnimationUtils.loadInterpolator(context, h));
        }
        String i = rs2.i(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (i != null) {
            i0(X(i));
        }
        obtainStyledAttributes.recycle();
    }
}
