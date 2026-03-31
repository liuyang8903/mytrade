package defpackage;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.ey1;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ey1 {
    private final Runnable a;
    private final a70 b;
    private final v7 c;
    private cy1 d;
    private OnBackInvokedCallback e;
    private OnBackInvokedDispatcher f;
    private boolean g;
    private boolean h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements nv0 {
        a() {
            super(1);
        }

        public final void a(kb kbVar) {
            k61.e(kbVar, "backEvent");
            ey1.this.m(kbVar);
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kb) obj);
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends x91 implements nv0 {
        b() {
            super(1);
        }

        public final void a(kb kbVar) {
            k61.e(kbVar, "backEvent");
            ey1.this.l(kbVar);
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kb) obj);
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class c extends x91 implements lv0 {
        c() {
            super(0);
        }

        public final void a() {
            ey1.this.k();
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends x91 implements lv0 {
        d() {
            super(0);
        }

        public final void a() {
            ey1.this.j();
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class e extends x91 implements lv0 {
        e() {
            super(0);
        }

        public final void a() {
            ey1.this.k();
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f {
        public static final f a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(lv0 lv0Var) {
            k61.e(lv0Var, "$onBackInvoked");
            lv0Var.invoke();
        }

        public final OnBackInvokedCallback b(final lv0 lv0Var) {
            k61.e(lv0Var, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: fy1
                public final void onBackInvoked() {
                    ey1.f.c(lv0.this);
                }
            };
        }

        public final void d(Object obj, int i, Object obj2) {
            k61.e(obj, "dispatcher");
            k61.e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        public final void e(Object obj, Object obj2) {
            k61.e(obj, "dispatcher");
            k61.e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class g {
        public static final g a = new g();

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a implements OnBackAnimationCallback {
            final /* synthetic */ nv0 a;
            final /* synthetic */ nv0 b;
            final /* synthetic */ lv0 c;
            final /* synthetic */ lv0 d;

            a(nv0 nv0Var, nv0 nv0Var2, lv0 lv0Var, lv0 lv0Var2) {
                this.a = nv0Var;
                this.b = nv0Var2;
                this.c = lv0Var;
                this.d = lv0Var2;
            }

            public void onBackCancelled() {
                this.d.invoke();
            }

            public void onBackInvoked() {
                this.c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                k61.e(backEvent, "backEvent");
                this.b.invoke(new kb(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                k61.e(backEvent, "backEvent");
                this.a.invoke(new kb(backEvent));
            }
        }

        private g() {
        }

        public final OnBackInvokedCallback a(nv0 nv0Var, nv0 nv0Var2, lv0 lv0Var, lv0 lv0Var2) {
            k61.e(nv0Var, "onBackStarted");
            k61.e(nv0Var2, "onBackProgressed");
            k61.e(lv0Var, "onBackInvoked");
            k61.e(lv0Var2, "onBackCancelled");
            return new a(nv0Var, nv0Var2, lv0Var, lv0Var2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class h implements l, lj {
        private final androidx.lifecycle.i m;
        private final cy1 n;
        private lj o;
        final /* synthetic */ ey1 p;

        public h(ey1 ey1Var, androidx.lifecycle.i iVar, cy1 cy1Var) {
            k61.e(iVar, "lifecycle");
            k61.e(cy1Var, "onBackPressedCallback");
            this.p = ey1Var;
            this.m = iVar;
            this.n = cy1Var;
            iVar.a(this);
        }

        @Override // androidx.lifecycle.l
        public void b(ob1 ob1Var, i.a aVar) {
            k61.e(ob1Var, "source");
            k61.e(aVar, "event");
            if (aVar == i.a.ON_START) {
                this.o = this.p.i(this.n);
                return;
            }
            if (aVar != i.a.ON_STOP) {
                if (aVar == i.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                lj ljVar = this.o;
                if (ljVar != null) {
                    ljVar.cancel();
                }
            }
        }

        @Override // defpackage.lj
        public void cancel() {
            this.m.d(this);
            this.n.i(this);
            lj ljVar = this.o;
            if (ljVar != null) {
                ljVar.cancel();
            }
            this.o = null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private final class i implements lj {
        private final cy1 m;
        final /* synthetic */ ey1 n;

        public i(ey1 ey1Var, cy1 cy1Var) {
            k61.e(cy1Var, "onBackPressedCallback");
            this.n = ey1Var;
            this.m = cy1Var;
        }

        @Override // defpackage.lj
        public void cancel() {
            this.n.c.remove(this.m);
            if (k61.a(this.n.d, this.m)) {
                this.m.c();
                this.n.d = null;
            }
            this.m.i(this);
            lv0 b = this.m.b();
            if (b != null) {
                b.invoke();
            }
            this.m.k(null);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class j extends ow0 implements lv0 {
        j(Object obj) {
            super(0, obj, ey1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            k();
            return b83.a;
        }

        public final void k() {
            ((ey1) this.n).p();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class k extends ow0 implements lv0 {
        k(Object obj) {
            super(0, obj, ey1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            k();
            return b83.a;
        }

        public final void k() {
            ((ey1) this.n).p();
        }
    }

    public ey1(Runnable runnable, a70 a70Var) {
        this.a = runnable;
        this.b = a70Var;
        this.c = new v7();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.e = i2 >= 34 ? g.a.a(new a(), new b(), new c(), new d()) : f.a.b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Object obj;
        v7 v7Var = this.c;
        ListIterator<E> listIterator = v7Var.listIterator(v7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((cy1) obj).g()) {
                    break;
                }
            }
        }
        cy1 cy1Var = (cy1) obj;
        this.d = null;
        if (cy1Var != null) {
            cy1Var.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(kb kbVar) {
        Object obj;
        v7 v7Var = this.c;
        ListIterator<E> listIterator = v7Var.listIterator(v7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((cy1) obj).g()) {
                    break;
                }
            }
        }
        cy1 cy1Var = (cy1) obj;
        if (cy1Var != null) {
            cy1Var.e(kbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(kb kbVar) {
        Object obj;
        v7 v7Var = this.c;
        ListIterator<E> listIterator = v7Var.listIterator(v7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((cy1) obj).g()) {
                    break;
                }
            }
        }
        cy1 cy1Var = (cy1) obj;
        this.d = cy1Var;
        if (cy1Var != null) {
            cy1Var.f(kbVar);
        }
    }

    private final void o(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f;
        OnBackInvokedCallback onBackInvokedCallback = this.e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z && !this.g) {
            f.a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.g = true;
        } else {
            if (z || !this.g) {
                return;
            }
            f.a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z = this.h;
        v7 v7Var = this.c;
        boolean z2 = false;
        if (!dy1.a(v7Var) || !v7Var.isEmpty()) {
            Iterator<E> it = v7Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((cy1) it.next()).g()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.h = z2;
        if (z2 != z) {
            a70 a70Var = this.b;
            if (a70Var != null) {
                a70Var.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z2);
            }
        }
    }

    public final void h(ob1 ob1Var, cy1 cy1Var) {
        k61.e(ob1Var, "owner");
        k61.e(cy1Var, "onBackPressedCallback");
        androidx.lifecycle.i G = ob1Var.G();
        if (G.b() == i.b.m) {
            return;
        }
        cy1Var.a(new h(this, G, cy1Var));
        p();
        cy1Var.k(new j(this));
    }

    public final lj i(cy1 cy1Var) {
        k61.e(cy1Var, "onBackPressedCallback");
        this.c.add(cy1Var);
        i iVar = new i(this, cy1Var);
        cy1Var.a(iVar);
        p();
        cy1Var.k(new k(this));
        return iVar;
    }

    public final void k() {
        Object obj;
        v7 v7Var = this.c;
        ListIterator<E> listIterator = v7Var.listIterator(v7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((cy1) obj).g()) {
                    break;
                }
            }
        }
        cy1 cy1Var = (cy1) obj;
        this.d = null;
        if (cy1Var != null) {
            cy1Var.d();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        k61.e(onBackInvokedDispatcher, "invoker");
        this.f = onBackInvokedDispatcher;
        o(this.h);
    }

    public ey1(Runnable runnable) {
        this(runnable, null);
    }
}
