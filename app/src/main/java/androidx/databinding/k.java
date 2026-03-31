package androidx.databinding;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.c;
import androidx.databinding.e;
import androidx.databinding.g;
import androidx.databinding.h;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.i;
import androidx.lifecycle.q;
import androidx.lifecycle.s;
import defpackage.he3;
import defpackage.nb1;
import defpackage.ob1;
import defpackage.ra2;
import defpackage.uy1;
import defpackage.zx1;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class k extends androidx.databinding.a {
    private static final int E = 8;
    private C0015k A;
    private boolean B;
    protected boolean C;
    private final Runnable n;
    private boolean o;
    private boolean p;
    private androidx.databinding.l[] q;
    private final View r;
    private androidx.databinding.c s;
    private boolean t;
    private Choreographer u;
    private final Choreographer.FrameCallback v;
    private Handler w;
    protected final DataBindingComponent x;
    private k y;
    private ob1 z;
    static int D = Build.VERSION.SDK_INT;
    private static final boolean F = true;
    private static final androidx.databinding.d G = new a();
    private static final androidx.databinding.d H = new b();
    private static final androidx.databinding.d I = new c();
    private static final androidx.databinding.d J = new d();
    private static final c.a K = new e();
    private static final ReferenceQueue L = new ReferenceQueue();
    private static final View.OnAttachStateChangeListener M = new f();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements androidx.databinding.d {
        a() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.l a(k kVar, int i, ReferenceQueue referenceQueue) {
            return new n(kVar, i, referenceQueue).f();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements androidx.databinding.d {
        b() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.l a(k kVar, int i, ReferenceQueue referenceQueue) {
            return new l(kVar, i, referenceQueue).e();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements androidx.databinding.d {
        c() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.l a(k kVar, int i, ReferenceQueue referenceQueue) {
            return new m(kVar, i, referenceQueue).e();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements androidx.databinding.d {
        d() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.l a(k kVar, int i, ReferenceQueue referenceQueue) {
            return new j(kVar, i, referenceQueue).g();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class e extends c.a {
        e() {
        }

        @Override // androidx.databinding.c.a
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2, int i, Object obj3) {
            he3.a(obj);
            b(null, (k) obj2, i, (Void) obj3);
        }

        public void b(uy1 uy1Var, k kVar, int i, Void r4) {
            if (i == 1) {
                throw null;
            }
            if (i == 2) {
                throw null;
            }
            if (i == 3) {
                throw null;
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                k.this.o = false;
            }
            k.A();
            if (k.this.r.isAttachedToWindow()) {
                k.this.n();
            } else {
                k.this.r.removeOnAttachStateChangeListener(k.M);
                k.this.r.addOnAttachStateChangeListener(k.M);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class h implements Choreographer.FrameCallback {
        h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            k.this.n.run();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    protected static class i {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class j implements zx1, androidx.databinding.i {
        final androidx.databinding.l m;
        WeakReference n = null;

        public j(k kVar, int i, ReferenceQueue referenceQueue) {
            this.m = new androidx.databinding.l(kVar, i, this, referenceQueue);
        }

        private ob1 f() {
            WeakReference weakReference = this.n;
            if (weakReference == null) {
                return null;
            }
            return (ob1) weakReference.get();
        }

        @Override // androidx.databinding.i
        public void a(ob1 ob1Var) {
            ob1 f = f();
            q qVar = (q) this.m.b();
            if (qVar != null) {
                if (f != null) {
                    qVar.o(this);
                }
                if (ob1Var != null) {
                    qVar.j(ob1Var, this);
                }
            }
            if (ob1Var != null) {
                this.n = new WeakReference(ob1Var);
            }
        }

        @Override // defpackage.zx1
        public void d(Object obj) {
            k a = this.m.a();
            if (a != null) {
                androidx.databinding.l lVar = this.m;
                a.q(lVar.b, lVar.b(), 0);
            }
        }

        @Override // androidx.databinding.i
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(q qVar) {
            ob1 f = f();
            if (f != null) {
                qVar.j(f, this);
            }
        }

        public androidx.databinding.l g() {
            return this.m;
        }

        @Override // androidx.databinding.i
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(q qVar) {
            qVar.o(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.databinding.k$k, reason: collision with other inner class name */
    static class C0015k implements nb1 {
        final WeakReference m;

        /* synthetic */ C0015k(k kVar, a aVar) {
            this(kVar);
        }

        @s(i.a.ON_START)
        public void onStart() {
            k kVar = (k) this.m.get();
            if (kVar != null) {
                kVar.n();
            }
        }

        private C0015k(k kVar) {
            this.m = new WeakReference(kVar);
        }
    }

    protected k(DataBindingComponent dataBindingComponent, View view, int i2) {
        this.n = new g();
        this.o = false;
        this.p = false;
        this.x = dataBindingComponent;
        this.q = new androidx.databinding.l[i2];
        this.r = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (F) {
            this.u = Choreographer.getInstance();
            this.v = new h();
        } else {
            this.v = null;
            this.w = new Handler(Looper.myLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void A() {
        while (true) {
            Reference poll = L.poll();
            if (poll == null) {
                return;
            }
            if (poll instanceof androidx.databinding.l) {
                ((androidx.databinding.l) poll).e();
            }
        }
    }

    protected static boolean D(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private static DataBindingComponent k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof DataBindingComponent) {
            return (DataBindingComponent) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    private void m() {
        if (this.t) {
            C();
            return;
        }
        if (r()) {
            this.t = true;
            this.p = false;
            androidx.databinding.c cVar = this.s;
            if (cVar != null) {
                cVar.g(this, 1, null);
                if (this.p) {
                    this.s.g(this, 2, null);
                }
            }
            if (!this.p) {
                l();
                androidx.databinding.c cVar2 = this.s;
                if (cVar2 != null) {
                    cVar2.g(this, 3, null);
                }
            }
            this.t = false;
        }
    }

    static k o(View view) {
        if (view != null) {
            return (k) view.getTag(ra2.a);
        }
        return null;
    }

    private static boolean s(String str, int i2) {
        int length = str.length();
        if (length == i2) {
            return false;
        }
        while (i2 < length) {
            if (!Character.isDigit(str.charAt(i2))) {
                return false;
            }
            i2++;
        }
        return true;
    }

    private static void u(DataBindingComponent dataBindingComponent, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z) {
        int id;
        int i2;
        if (o(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        boolean z2 = true;
        if (z && str != null && str.startsWith("layout")) {
            int lastIndexOf = str.lastIndexOf(95);
            if (lastIndexOf > 0) {
                int i3 = lastIndexOf + 1;
                if (s(str, i3)) {
                    int z3 = z(str, i3);
                    if (objArr[z3] == null) {
                        objArr[z3] = view;
                    }
                }
            }
            z2 = false;
        } else {
            if (str != null && str.startsWith("binding_")) {
                int z4 = z(str, E);
                if (objArr[z4] == null) {
                    objArr[z4] = view;
                }
            }
            z2 = false;
        }
        if (!z2 && (id = view.getId()) > 0 && sparseIntArray != null && (i2 = sparseIntArray.get(id, -1)) >= 0 && objArr[i2] == null) {
            objArr[i2] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                u(dataBindingComponent, viewGroup.getChildAt(i4), objArr, iVar, sparseIntArray, false);
            }
        }
    }

    protected static Object[] v(DataBindingComponent dataBindingComponent, View view, int i2, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        u(dataBindingComponent, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    private static int z(String str, int i2) {
        int i3 = 0;
        while (i2 < str.length()) {
            i3 = (i3 * 10) + (str.charAt(i2) - '0');
            i2++;
        }
        return i3;
    }

    protected void B(int i2, Object obj, androidx.databinding.d dVar) {
        if (obj == null) {
            return;
        }
        androidx.databinding.l lVar = this.q[i2];
        if (lVar == null) {
            lVar = dVar.a(this, i2, L);
            this.q[i2] = lVar;
            ob1 ob1Var = this.z;
            if (ob1Var != null) {
                lVar.c(ob1Var);
            }
        }
        lVar.d(obj);
    }

    protected void C() {
        k kVar = this.y;
        if (kVar != null) {
            kVar.C();
            return;
        }
        ob1 ob1Var = this.z;
        if (ob1Var == null || ob1Var.G().b().e(i.b.p)) {
            synchronized (this) {
                try {
                    if (this.o) {
                        return;
                    }
                    this.o = true;
                    if (F) {
                        this.u.postFrameCallback(this.v);
                    } else {
                        this.w.post(this.n);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void E(ob1 ob1Var) {
        if (ob1Var instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        ob1 ob1Var2 = this.z;
        if (ob1Var2 == ob1Var) {
            return;
        }
        if (ob1Var2 != null) {
            ob1Var2.G().d(this.A);
        }
        this.z = ob1Var;
        if (ob1Var != null) {
            if (this.A == null) {
                this.A = new C0015k(this, null);
            }
            ob1Var.G().a(this.A);
        }
        for (androidx.databinding.l lVar : this.q) {
            if (lVar != null) {
                lVar.c(ob1Var);
            }
        }
    }

    protected void F(View view) {
        view.setTag(ra2.a, this);
    }

    public abstract boolean G(int i2, Object obj);

    protected boolean H(int i2) {
        androidx.databinding.l lVar = this.q[i2];
        if (lVar != null) {
            return lVar.e();
        }
        return false;
    }

    protected boolean I(int i2, q qVar) {
        this.B = true;
        try {
            return J(i2, qVar, J);
        } finally {
            this.B = false;
        }
    }

    protected boolean J(int i2, Object obj, androidx.databinding.d dVar) {
        if (obj == null) {
            return H(i2);
        }
        androidx.databinding.l lVar = this.q[i2];
        if (lVar == null) {
            B(i2, obj, dVar);
            return true;
        }
        if (lVar.b() == obj) {
            return false;
        }
        H(i2);
        B(i2, obj, dVar);
        return true;
    }

    protected abstract void l();

    public void n() {
        k kVar = this.y;
        if (kVar == null) {
            m();
        } else {
            kVar.n();
        }
    }

    public View p() {
        return this.r;
    }

    protected void q(int i2, Object obj, int i3) {
        if (this.B || this.C || !y(i2, obj, i3)) {
            return;
        }
        C();
    }

    public abstract boolean r();

    protected abstract boolean y(int i2, Object obj, int i3);

    protected k(Object obj, View view, int i2) {
        this(k(obj), view, i2);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            k.o(view).n.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class l extends g.a implements androidx.databinding.i {
        final androidx.databinding.l m;

        public l(k kVar, int i, ReferenceQueue referenceQueue) {
            this.m = new androidx.databinding.l(kVar, i, this, referenceQueue);
        }

        @Override // androidx.databinding.i
        public /* bridge */ /* synthetic */ void b(Object obj) {
            he3.a(obj);
            f(null);
        }

        @Override // androidx.databinding.i
        public /* bridge */ /* synthetic */ void c(Object obj) {
            he3.a(obj);
            d(null);
        }

        public void d(androidx.databinding.g gVar) {
            gVar.Y(this);
        }

        public androidx.databinding.l e() {
            return this.m;
        }

        public void f(androidx.databinding.g gVar) {
            gVar.q(this);
        }

        @Override // androidx.databinding.i
        public void a(ob1 ob1Var) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class m extends h.a implements androidx.databinding.i {
        final androidx.databinding.l m;

        public m(k kVar, int i, ReferenceQueue referenceQueue) {
            this.m = new androidx.databinding.l(kVar, i, this, referenceQueue);
        }

        @Override // androidx.databinding.i
        public /* bridge */ /* synthetic */ void b(Object obj) {
            he3.a(obj);
            f(null);
        }

        @Override // androidx.databinding.i
        public /* bridge */ /* synthetic */ void c(Object obj) {
            he3.a(obj);
            d(null);
        }

        public void d(androidx.databinding.h hVar) {
            hVar.a(this);
        }

        public androidx.databinding.l e() {
            return this.m;
        }

        public void f(androidx.databinding.h hVar) {
            hVar.f(this);
        }

        @Override // androidx.databinding.i
        public void a(ob1 ob1Var) {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class n extends e.a implements androidx.databinding.i {
        final androidx.databinding.l m;

        public n(k kVar, int i, ReferenceQueue referenceQueue) {
            this.m = new androidx.databinding.l(kVar, i, this, referenceQueue);
        }

        @Override // androidx.databinding.e.a
        public void d(androidx.databinding.e eVar, int i) {
            k a = this.m.a();
            if (a != null && ((androidx.databinding.e) this.m.b()) == eVar) {
                a.q(this.m.b, eVar, i);
            }
        }

        @Override // androidx.databinding.i
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(androidx.databinding.e eVar) {
            eVar.a(this);
        }

        public androidx.databinding.l f() {
            return this.m;
        }

        @Override // androidx.databinding.i
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(androidx.databinding.e eVar) {
            eVar.d(this);
        }

        @Override // androidx.databinding.i
        public void a(ob1 ob1Var) {
        }
    }
}
