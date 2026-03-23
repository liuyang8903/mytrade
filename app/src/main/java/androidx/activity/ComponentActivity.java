package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import androidx.lifecycle.w;
import defpackage.a70;
import defpackage.ce1;
import defpackage.ci1;
import defpackage.cu1;
import defpackage.dq1;
import defpackage.f3;
import defpackage.fi1;
import defpackage.fq1;
import defpackage.fy2;
import defpackage.gy2;
import defpackage.h3;
import defpackage.hr0;
import defpackage.i3;
import defpackage.ir0;
import defpackage.j3;
import defpackage.jq1;
import defpackage.jr0;
import defpackage.mq1;
import defpackage.p61;
import defpackage.p82;
import defpackage.qu2;
import defpackage.r82;
import defpackage.rq1;
import defpackage.s2;
import defpackage.sq1;
import defpackage.sy2;
import defpackage.t3;
import defpackage.t50;
import defpackage.ty2;
import defpackage.u3;
import defpackage.u82;
import defpackage.uq2;
import defpackage.uy2;
import defpackage.v3;
import defpackage.vy2;
import defpackage.wd1;
import defpackage.wy2;
import defpackage.xd1;
import defpackage.yq1;
import defpackage.z80;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements p61, gy2, androidx.lifecycle.g, u82, fq1, v3, i3, jq1, yq1, rq1, sq1, wd1, ir0 {
    private final CopyOnWriteArrayList A;
    private final CopyOnWriteArrayList B;
    private final CopyOnWriteArrayList C;
    private final CopyOnWriteArrayList D;
    private final CopyOnWriteArrayList E;
    private boolean F;
    private boolean G;
    final a70 o = new a70();
    private final xd1 p = new xd1(new Runnable() { // from class: o30
        @Override // java.lang.Runnable
        public final void run() {
            ComponentActivity.this.R();
        }
    });
    private final n q = new n(this);
    final r82 r;
    private fy2 s;
    private f0.c t;
    private dq1 u;
    final j v;
    final hr0 w;
    private int x;
    private final AtomicInteger y;
    private final u3 z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends u3 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: androidx.activity.ComponentActivity$a$a, reason: collision with other inner class name */
        class RunnableC0005a implements Runnable {
            final /* synthetic */ int m;
            final /* synthetic */ j3.a n;

            RunnableC0005a(int i, j3.a aVar) {
                this.m = i;
                this.n = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c(this.m, this.n.a());
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class b implements Runnable {
            final /* synthetic */ int m;
            final /* synthetic */ IntentSender.SendIntentException n;

            b(int i, IntentSender.SendIntentException sendIntentException) {
                this.m = i;
                this.n = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b(this.m, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.n));
            }
        }

        a() {
        }

        @Override // defpackage.u3
        public void f(int i, j3 j3Var, Object obj, f3 f3Var) {
            Bundle bundle;
            int i2;
            ComponentActivity componentActivity = ComponentActivity.this;
            j3.a b2 = j3Var.b(componentActivity, obj);
            if (b2 != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0005a(i, b2));
                return;
            }
            Intent a = j3Var.a(componentActivity, obj);
            if (a.getExtras() != null && a.getExtras().getClassLoader() == null) {
                a.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundle = a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundle = null;
            }
            Bundle bundle2 = bundle;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(a.getAction())) {
                String[] stringArrayExtra = a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                s2.s(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a.getAction())) {
                s2.u(componentActivity, a, i, bundle2);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i2 = i;
                try {
                    s2.v(componentActivity, intentSenderRequest.e(), i2, intentSenderRequest.a(), intentSenderRequest.b(), intentSenderRequest.c(), 0, bundle2);
                } catch (IntentSender.SendIntentException e) {
                    e = e;
                    new Handler(Looper.getMainLooper()).post(new b(i2, e));
                }
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                i2 = i;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements l {
        b() {
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            if (aVar == i.a.ON_STOP) {
                Window window = ComponentActivity.this.getWindow();
                View peekDecorView = window != null ? window.peekDecorView() : null;
                if (peekDecorView != null) {
                    g.a(peekDecorView);
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements l {
        c() {
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            if (aVar == i.a.ON_DESTROY) {
                ComponentActivity.this.o.b();
                if (!ComponentActivity.this.isChangingConfigurations()) {
                    ComponentActivity.this.r().a();
                }
                ComponentActivity.this.v.d();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements l {
        d() {
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            ComponentActivity.this.P();
            ComponentActivity.this.E().d(this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            } catch (NullPointerException e2) {
                if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f implements l {
        f() {
        }

        @Override // androidx.lifecycle.l
        public void b(p61 p61Var, i.a aVar) {
            if (aVar != i.a.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                return;
            }
            ComponentActivity.this.u.n(h.a((ComponentActivity) p61Var));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class g {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class h {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class i {
        Object a;
        fy2 b;

        i() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private interface j extends Executor {
        void L(View view);

        void d();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class k implements j, ViewTreeObserver.OnDrawListener, Runnable {
        Runnable n;
        final long m = SystemClock.uptimeMillis() + 10000;
        boolean o = false;

        k() {
        }

        public static /* synthetic */ void a(k kVar) {
            Runnable runnable = kVar.n;
            if (runnable != null) {
                runnable.run();
                kVar.n = null;
            }
        }

        @Override // androidx.activity.ComponentActivity.j
        public void L(View view) {
            if (this.o) {
                return;
            }
            this.o = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // androidx.activity.ComponentActivity.j
        public void d() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.n = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.o) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.k.a(ComponentActivity.k.this);
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.n;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.m) {
                    this.o = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.n = null;
            if (ComponentActivity.this.w.c()) {
                this.o = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        r82 a2 = r82.a(this);
        this.r = a2;
        this.u = null;
        j O = O();
        this.v = O;
        this.w = new hr0(O, new jr0() { // from class: p30
            @Override // defpackage.jr0
            public final Object b() {
                return ComponentActivity.J(ComponentActivity.this);
            }
        });
        this.y = new AtomicInteger();
        this.z = new a();
        this.A = new CopyOnWriteArrayList();
        this.B = new CopyOnWriteArrayList();
        this.C = new CopyOnWriteArrayList();
        this.D = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = false;
        this.G = false;
        if (E() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i2 = Build.VERSION.SDK_INT;
        E().a(new b());
        E().a(new c());
        E().a(new d());
        a2.c();
        a0.c(this);
        if (i2 <= 23) {
            E().a(new androidx.activity.b(this));
        }
        u().c("android:support:activity-result", new p82.b() { // from class: q30
            @Override // p82.b
            public final Bundle a() {
                return ComponentActivity.I(ComponentActivity.this);
            }
        });
        M(new mq1() { // from class: r30
            @Override // defpackage.mq1
            public final void a(Context context) {
                ComponentActivity.H(ComponentActivity.this, context);
            }
        });
    }

    public static /* synthetic */ void H(ComponentActivity componentActivity, Context context) {
        Bundle a2 = componentActivity.u().a("android:support:activity-result");
        if (a2 != null) {
            componentActivity.z.g(a2);
        }
    }

    public static /* synthetic */ Bundle I(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        componentActivity.z.h(bundle);
        return bundle;
    }

    public static /* synthetic */ qu2 J(ComponentActivity componentActivity) {
        componentActivity.reportFullyDrawn();
        return null;
    }

    private j O() {
        return new k();
    }

    @Override // defpackage.sq1
    public final void B(t50 t50Var) {
        this.E.remove(t50Var);
    }

    @Override // defpackage.rq1
    public final void C(t50 t50Var) {
        this.D.remove(t50Var);
    }

    @Override // defpackage.i3
    public final t3 D(j3 j3Var, h3 h3Var) {
        return T(j3Var, this.z, h3Var);
    }

    @Override // androidx.core.app.ComponentActivity, defpackage.p61
    public androidx.lifecycle.i E() {
        return this.q;
    }

    public final void M(mq1 mq1Var) {
        this.o.a(mq1Var);
    }

    public final void N(t50 t50Var) {
        this.C.add(t50Var);
    }

    void P() {
        if (this.s == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this.s = iVar.b;
            }
            if (this.s == null) {
                this.s = new fy2();
            }
        }
    }

    public void Q() {
        ty2.b(getWindow().getDecorView(), this);
        wy2.a(getWindow().getDecorView(), this);
        vy2.a(getWindow().getDecorView(), this);
        uy2.a(getWindow().getDecorView(), this);
        sy2.a(getWindow().getDecorView(), this);
    }

    public void R() {
        invalidateOptionsMenu();
    }

    public Object S() {
        return null;
    }

    public final t3 T(j3 j3Var, u3 u3Var, h3 h3Var) {
        return u3Var.j("activity_rq#" + this.y.getAndIncrement(), this, j3Var, h3Var);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Q();
        this.v.L(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.fq1
    public final dq1 b() {
        if (this.u == null) {
            this.u = new dq1(new e());
            E().a(new f());
        }
        return this.u;
    }

    @Override // defpackage.wd1
    public void f(ce1 ce1Var) {
        this.p.a(ce1Var);
    }

    @Override // androidx.lifecycle.g
    public f0.c i() {
        if (this.t == null) {
            this.t = new b0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.t;
    }

    @Override // androidx.lifecycle.g
    public z80 j() {
        fi1 fi1Var = new fi1();
        if (getApplication() != null) {
            fi1Var.c(f0.a.g, getApplication());
        }
        fi1Var.c(a0.a, this);
        fi1Var.c(a0.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            fi1Var.c(a0.c, getIntent().getExtras());
        }
        return fi1Var;
    }

    @Override // defpackage.sq1
    public final void k(t50 t50Var) {
        this.E.add(t50Var);
    }

    @Override // defpackage.rq1
    public final void l(t50 t50Var) {
        this.D.add(t50Var);
    }

    @Override // defpackage.yq1
    public final void m(t50 t50Var) {
        this.B.add(t50Var);
    }

    @Override // defpackage.v3
    public final u3 n() {
        return this.z;
    }

    @Override // defpackage.yq1
    public final void o(t50 t50Var) {
        this.B.remove(t50Var);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        if (this.z.b(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        b().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ((t50) it.next()).accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.r.d(bundle);
        this.o.c(this);
        super.onCreate(bundle);
        w.e(this);
        int i2 = this.x;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        this.p.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            return this.p.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        if (this.F) {
            return;
        }
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            ((t50) it.next()).accept(new ci1(z));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            ((t50) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, Menu menu) {
        this.p.c(menu);
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.G) {
            return;
        }
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((t50) it.next()).accept(new cu1(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i2, View view, Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        this.p.e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (this.z.b(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        Object S = S();
        fy2 fy2Var = this.s;
        if (fy2Var == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            fy2Var = iVar.b;
        }
        if (fy2Var == null && S == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.a = S;
        iVar2.b = fy2Var;
        return iVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.i E = E();
        if (E instanceof n) {
            ((n) E).n(i.b.o);
        }
        super.onSaveInstanceState(bundle);
        this.r.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            ((t50) it.next()).accept(Integer.valueOf(i2));
        }
    }

    @Override // defpackage.gy2
    public fy2 r() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        P();
        return this.s;
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (uq2.h()) {
                uq2.c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.w.b();
            uq2.f();
        } catch (Throwable th) {
            uq2.f();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i2) {
        Q();
        this.v.L(getWindow().getDecorView());
        super.setContentView(i2);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2) {
        super.startActivityForResult(intent, i2);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    @Override // defpackage.u82
    public final p82 u() {
        return this.r.b();
    }

    @Override // defpackage.wd1
    public void x(ce1 ce1Var) {
        this.p.f(ce1Var);
    }

    @Override // defpackage.jq1
    public final void y(t50 t50Var) {
        this.A.add(t50Var);
    }

    @Override // defpackage.jq1
    public final void z(t50 t50Var) {
        this.A.remove(t50Var);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        super.startActivityForResult(intent, i2, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.F = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.F = false;
            Iterator it = this.D.iterator();
            while (it.hasNext()) {
                ((t50) it.next()).accept(new ci1(z, configuration));
            }
        } catch (Throwable th) {
            this.F = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.G = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.G = false;
            Iterator it = this.E.iterator();
            while (it.hasNext()) {
                ((t50) it.next()).accept(new cu1(z, configuration));
            }
        } catch (Throwable th) {
            this.G = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        Q();
        this.v.L(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Q();
        this.v.L(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
