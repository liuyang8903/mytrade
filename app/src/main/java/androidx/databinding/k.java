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
import defpackage.g03;
import defpackage.h12;
import defpackage.o61;
import defpackage.p61;
import defpackage.tq1;
import defpackage.yp1;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class k extends androidx.databinding.a {
    private static final int E = 8;
    private C0016k A;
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
    private p61 z;
    static int D = Build.VERSION.SDK_INT;
    private static final boolean F = true;
    private static final androidx.databinding.d G = new a();
    private static final androidx.databinding.d H = new b();
    private static final androidx.databinding.d I = new c();
    private static final androidx.databinding.d J = new d();
    private static final c.a K = new e();
    private static final ReferenceQueue L = new ReferenceQueue();
    private static final View.OnAttachStateChangeListener M = new f();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements androidx.databinding.d {
        a() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.l a(k kVar, int i, ReferenceQueue referenceQueue) {
            return new n(kVar, i, referenceQueue).f();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements androidx.databinding.d {
        b() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.l a(k kVar, int i, ReferenceQueue referenceQueue) {
            return new l(kVar, i, referenceQueue).e();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements androidx.databinding.d {
        c() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.l a(k kVar, int i, ReferenceQueue referenceQueue) {
            return new m(kVar, i, referenceQueue).e();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements androidx.databinding.d {
        d() {
        }

        @Override // androidx.databinding.d
        public androidx.databinding.l a(k kVar, int i, ReferenceQueue referenceQueue) {
            return new j(kVar, i, referenceQueue).g();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e extends c.a {
        e() {
        }

        @Override // androidx.databinding.c.a
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2, int i, Object obj3) {
            g03.a(obj);
            b(null, (k) obj2, i, (Void) obj3);
        }

        public void b(tq1 tq1Var, k kVar, int i, Void r4) {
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
                k.this.o();
            } else {
                k.this.r.removeOnAttachStateChangeListener(k.M);
                k.this.r.addOnAttachStateChangeListener(k.M);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class h implements Choreographer.FrameCallback {
        h() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            k.this.n.run();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    protected static class i {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class j implements yp1, androidx.databinding.i {
        final androidx.databinding.l m;
        WeakReference n = null;

        public j(k kVar, int i, ReferenceQueue referenceQueue) {
            this.m = new androidx.databinding.l(kVar, i, this, referenceQueue);
        }

        private p61 f() {
            WeakReference weakReference = this.n;
            if (weakReference == null) {
                return null;
            }
            return (p61) weakReference.get();
        }

        @Override // androidx.databinding.i
        public void a(p61 p61Var) {
            p61 f = f();
            q qVar = (q) this.m.b();
            if (qVar != null) {
                if (f != null) {
                    qVar.o(this);
                }
                if (p61Var != null) {
                    qVar.j(p61Var, this);
                }
            }
            if (p61Var != null) {
                this.n = new WeakReference(p61Var);
            }
        }

        @Override // defpackage.yp1
        public void d(Object obj) {
            k a = this.m.a();
            if (a != null) {
                androidx.databinding.l lVar = this.m;
                a.t(lVar.b, lVar.b(), 0);
            }
        }

        @Override // androidx.databinding.i
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(q qVar) {
            p61 f = f();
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.databinding.k$k, reason: collision with other inner class name */
    static class C0016k implements o61 {
        final WeakReference m;

        /* synthetic */ C0016k(k kVar, a aVar) {
            this(kVar);
        }

        @s(i.a.ON_START)
        public void onStart() {
            k kVar = (k) this.m.get();
            if (kVar != null) {
                kVar.o();
            }
        }

        private C0016k(k kVar) {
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

    private static DataBindingComponent l(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof DataBindingComponent) {
            return (DataBindingComponent) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    private void n() {
        if (this.t) {
            C();
            return;
        }
        if (u()) {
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
                m();
                androidx.databinding.c cVar2 = this.s;
                if (cVar2 != null) {
                    cVar2.g(this, 3, null);
                }
            }
            this.t = false;
        }
    }

    static k p(View view) {
        if (view != null) {
            return (k) view.getTag(h12.a);
        }
        return null;
    }

    private static boolean v(String str, int i2) {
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

    private static void w(DataBindingComponent dataBindingComponent, View view, Object[] objArr, i iVar, SparseIntArray sparseIntArray, boolean z) {
        int id;
        int i2;
        if (p(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        boolean z2 = true;
        if (z && str != null && str.startsWith("layout")) {
            int lastIndexOf = str.lastIndexOf(95);
            if (lastIndexOf > 0) {
                int i3 = lastIndexOf + 1;
                if (v(str, i3)) {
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
                w(dataBindingComponent, viewGroup.getChildAt(i4), objArr, iVar, sparseIntArray, false);
            }
        }
    }

    protected static Object[] x(DataBindingComponent dataBindingComponent, View view, int i2, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        w(dataBindingComponent, view, objArr, iVar, sparseIntArray, true);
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
            p61 p61Var = this.z;
            if (p61Var != null) {
                lVar.c(p61Var);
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
        p61 p61Var = this.z;
        if (p61Var == null || p61Var.E().b().b(i.b.p)) {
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

    public void E(p61 p61Var) {
        if (p61Var instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        p61 p61Var2 = this.z;
        if (p61Var2 == p61Var) {
            return;
        }
        if (p61Var2 != null) {
            p61Var2.E().d(this.A);
        }
        this.z = p61Var;
        if (p61Var != null) {
            if (this.A == null) {
                this.A = new C0016k(this, null);
            }
            p61Var.E().a(this.A);
        }
        for (androidx.databinding.l lVar : this.q) {
            if (lVar != null) {
                lVar.c(p61Var);
            }
        }
    }

    protected void F(View view) {
        view.setTag(h12.a, this);
    }

    public abstract boolean G(int i2, Object obj);

    protected boolean H(int i2) {
        androidx.databinding.l lVar = this.q[i2];
        if (lVar != null) {
            return lVar.e();
        }
        return false;
    }

    protected boolean J(int i2, q qVar) {
        this.B = true;
        try {
            return K(i2, qVar, J);
        } finally {
            this.B = false;
        }
    }

    protected boolean K(int i2, Object obj, androidx.databinding.d dVar) {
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

    protected abstract void m();

    public void o() {
        k kVar = this.y;
        if (kVar == null) {
            n();
        } else {
            kVar.o();
        }
    }

    public View q() {
        return this.r;
    }

    protected void t(int i2, Object obj, int i3) {
        if (this.B || this.C || !y(i2, obj, i3)) {
            return;
        }
        C();
    }

    public abstract boolean u();

    protected abstract boolean y(int i2, Object obj, int i3);

    protected k(Object obj, View view, int i2) {
        this(l(obj), view, i2);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            k.p(view).n.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class l extends g.a implements androidx.databinding.i {
        final androidx.databinding.l m;

        public l(k kVar, int i, ReferenceQueue referenceQueue) {
            this.m = new androidx.databinding.l(kVar, i, this, referenceQueue);
        }

        @Override // androidx.databinding.i
        public /* bridge */ /* synthetic */ void b(Object obj) {
            g03.a(obj);
            f(null);
        }

        @Override // androidx.databinding.i
        public /* bridge */ /* synthetic */ void c(Object obj) {
            g03.a(obj);
            d(null);
        }

        public void d(androidx.databinding.g gVar) {
            gVar.S(this);
        }

        public androidx.databinding.l e() {
            return this.m;
        }

        public void f(androidx.databinding.g gVar) {
            gVar.n(this);
        }

        @Override // androidx.databinding.i
        public void a(p61 p61Var) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class m extends h.a implements androidx.databinding.i {
        final androidx.databinding.l m;

        public m(k kVar, int i, ReferenceQueue referenceQueue) {
            this.m = new androidx.databinding.l(kVar, i, this, referenceQueue);
        }

        @Override // androidx.databinding.i
        public /* bridge */ /* synthetic */ void b(Object obj) {
            g03.a(obj);
            f(null);
        }

        @Override // androidx.databinding.i
        public /* bridge */ /* synthetic */ void c(Object obj) {
            g03.a(obj);
            d(null);
        }

        public void d(androidx.databinding.h hVar) {
            hVar.b(this);
        }

        public androidx.databinding.l e() {
            return this.m;
        }

        public void f(androidx.databinding.h hVar) {
            hVar.f(this);
        }

        @Override // androidx.databinding.i
        public void a(p61 p61Var) {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class n extends e.a implements androidx.databinding.i {
        final androidx.databinding.l m;

        public n(k kVar, int i, ReferenceQueue referenceQueue) {
            this.m = new androidx.databinding.l(kVar, i, this, referenceQueue);
        }

        @Override // androidx.databinding.e.a
        public void d(androidx.databinding.e eVar, int i) {
            k a = this.m.a();
            if (a != null && ((androidx.databinding.e) this.m.b()) == eVar) {
                a.t(this.m.b, eVar, i);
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
            eVar.e(this);
        }

        @Override // androidx.databinding.i
        public void a(p61 p61Var) {
        }
    }
}
