package defpackage;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.dq1;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dq1 {
    private final Runnable a;
    private final t50 b;
    private final y7 c;
    private bq1 d;
    private OnBackInvokedCallback e;
    private OnBackInvokedDispatcher f;
    private boolean g;
    private boolean h;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements lr0 {
        a() {
            super(1);
        }

        public final void a(gb gbVar) {
            v11.e(gbVar, "backEvent");
            dq1.this.m(gbVar);
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((gb) obj);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements lr0 {
        b() {
            super(1);
        }

        public final void a(gb gbVar) {
            v11.e(gbVar, "backEvent");
            dq1.this.l(gbVar);
        }

        @Override // defpackage.lr0
        public /* bridge */ /* synthetic */ Object g(Object obj) {
            a((gb) obj);
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends z41 implements jr0 {
        c() {
            super(0);
        }

        public final void a() {
            dq1.this.k();
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class d extends z41 implements jr0 {
        d() {
            super(0);
        }

        public final void a() {
            dq1.this.j();
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class e extends z41 implements jr0 {
        e() {
            super(0);
        }

        public final void a() {
            dq1.this.k();
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class f {
        public static final f a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(jr0 jr0Var) {
            v11.e(jr0Var, "$onBackInvoked");
            jr0Var.b();
        }

        public final OnBackInvokedCallback b(final jr0 jr0Var) {
            v11.e(jr0Var, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: eq1
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    dq1.f.c(jr0.this);
                }
            };
        }

        public final void d(Object obj, int i, Object obj2) {
            v11.e(obj, "dispatcher");
            v11.e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i, (OnBackInvokedCallback) obj2);
        }

        public final void e(Object obj, Object obj2) {
            v11.e(obj, "dispatcher");
            v11.e(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class g {
        public static final g a = new g();

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a implements OnBackAnimationCallback {
            final /* synthetic */ lr0 a;
            final /* synthetic */ lr0 b;
            final /* synthetic */ jr0 c;
            final /* synthetic */ jr0 d;

            a(lr0 lr0Var, lr0 lr0Var2, jr0 jr0Var, jr0 jr0Var2) {
                this.a = lr0Var;
                this.b = lr0Var2;
                this.c = jr0Var;
                this.d = jr0Var2;
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                this.d.b();
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                this.c.b();
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(BackEvent backEvent) {
                v11.e(backEvent, "backEvent");
                this.b.g(new gb(backEvent));
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(BackEvent backEvent) {
                v11.e(backEvent, "backEvent");
                this.a.g(new gb(backEvent));
            }
        }

        private g() {
        }

        public final OnBackInvokedCallback a(lr0 lr0Var, lr0 lr0Var2, jr0 jr0Var, jr0 jr0Var2) {
            v11.e(lr0Var, "onBackStarted");
            v11.e(lr0Var2, "onBackProgressed");
            v11.e(jr0Var, "onBackInvoked");
            v11.e(jr0Var2, "onBackCancelled");
            return new a(lr0Var, lr0Var2, jr0Var, jr0Var2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class h implements l, vi {
        private final androidx.lifecycle.i m;
        private final bq1 n;
        private vi o;
        final /* synthetic */ dq1 p;

        public h(dq1 dq1Var, androidx.lifecycle.i iVar, bq1 bq1Var) {
            v11.e(iVar, "lifecycle");
            v11.e(bq1Var, "onBackPressedCallback");
            this.p = dq1Var;
            this.m = iVar;
            this.n = bq1Var;
            iVar.a(this);
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            v11.e(p61Var, "source");
            v11.e(aVar, "event");
            if (aVar == i.a.ON_START) {
                this.o = this.p.i(this.n);
                return;
            }
            if (aVar != i.a.ON_STOP) {
                if (aVar == i.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                vi viVar = this.o;
                if (viVar != null) {
                    viVar.cancel();
                }
            }
        }

        @Override // defpackage.vi
        public void cancel() {
            this.m.d(this);
            this.n.i(this);
            vi viVar = this.o;
            if (viVar != null) {
                viVar.cancel();
            }
            this.o = null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private final class i implements vi {
        private final bq1 m;
        final /* synthetic */ dq1 n;

        public i(dq1 dq1Var, bq1 bq1Var) {
            v11.e(bq1Var, "onBackPressedCallback");
            this.n = dq1Var;
            this.m = bq1Var;
        }

        @Override // defpackage.vi
        public void cancel() {
            this.n.c.remove(this.m);
            if (v11.a(this.n.d, this.m)) {
                this.m.c();
                this.n.d = null;
            }
            this.m.i(this);
            jr0 b = this.m.b();
            if (b != null) {
                b.b();
            }
            this.m.k(null);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class j extends ms0 implements jr0 {
        j(Object obj) {
            super(0, obj, dq1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            k();
            return qu2.a;
        }

        public final void k() {
            ((dq1) this.n).p();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* synthetic */ class k extends ms0 implements jr0 {
        k(Object obj) {
            super(0, obj, dq1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        @Override // defpackage.jr0
        public /* bridge */ /* synthetic */ Object b() {
            k();
            return qu2.a;
        }

        public final void k() {
            ((dq1) this.n).p();
        }
    }

    public dq1(Runnable runnable, t50 t50Var) {
        this.a = runnable;
        this.b = t50Var;
        this.c = new y7();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.e = i2 >= 34 ? g.a.a(new a(), new b(), new c(), new d()) : f.a.b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Object obj;
        y7 y7Var = this.c;
        ListIterator<E> listIterator = y7Var.listIterator(y7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((bq1) obj).g()) {
                    break;
                }
            }
        }
        bq1 bq1Var = (bq1) obj;
        this.d = null;
        if (bq1Var != null) {
            bq1Var.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(gb gbVar) {
        Object obj;
        y7 y7Var = this.c;
        ListIterator<E> listIterator = y7Var.listIterator(y7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((bq1) obj).g()) {
                    break;
                }
            }
        }
        bq1 bq1Var = (bq1) obj;
        if (bq1Var != null) {
            bq1Var.e(gbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(gb gbVar) {
        Object obj;
        y7 y7Var = this.c;
        ListIterator<E> listIterator = y7Var.listIterator(y7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((bq1) obj).g()) {
                    break;
                }
            }
        }
        bq1 bq1Var = (bq1) obj;
        this.d = bq1Var;
        if (bq1Var != null) {
            bq1Var.f(gbVar);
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
        y7 y7Var = this.c;
        boolean z2 = false;
        if (!cq1.a(y7Var) || !y7Var.isEmpty()) {
            Iterator<E> it = y7Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((bq1) it.next()).g()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.h = z2;
        if (z2 != z) {
            t50 t50Var = this.b;
            if (t50Var != null) {
                t50Var.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z2);
            }
        }
    }

    public final void h(p61 p61Var, bq1 bq1Var) {
        v11.e(p61Var, "owner");
        v11.e(bq1Var, "onBackPressedCallback");
        androidx.lifecycle.i E = p61Var.E();
        if (E.b() == i.b.m) {
            return;
        }
        bq1Var.a(new h(this, E, bq1Var));
        p();
        bq1Var.k(new j(this));
    }

    public final vi i(bq1 bq1Var) {
        v11.e(bq1Var, "onBackPressedCallback");
        this.c.add(bq1Var);
        i iVar = new i(this, bq1Var);
        bq1Var.a(iVar);
        p();
        bq1Var.k(new k(this));
        return iVar;
    }

    public final void k() {
        Object obj;
        y7 y7Var = this.c;
        ListIterator<E> listIterator = y7Var.listIterator(y7Var.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((bq1) obj).g()) {
                    break;
                }
            }
        }
        bq1 bq1Var = (bq1) obj;
        this.d = null;
        if (bq1Var != null) {
            bq1Var.d();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        v11.e(onBackInvokedDispatcher, "invoker");
        this.f = onBackInvokedDispatcher;
        o(this.h);
    }

    public dq1(Runnable runnable) {
        this(runnable, null);
    }
}
