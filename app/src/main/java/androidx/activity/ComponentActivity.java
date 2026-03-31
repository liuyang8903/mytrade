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
import defpackage.a3;
import defpackage.a70;
import defpackage.ao1;
import defpackage.b3;
import defpackage.b83;
import defpackage.c3;
import defpackage.do1;
import defpackage.ey1;
import defpackage.fj2;
import defpackage.g33;
import defpackage.g80;
import defpackage.gy1;
import defpackage.hj2;
import defpackage.i22;
import defpackage.jv0;
import defpackage.kj2;
import defpackage.kv0;
import defpackage.ky1;
import defpackage.l2;
import defpackage.la0;
import defpackage.lv0;
import defpackage.m3;
import defpackage.mj1;
import defpackage.n3;
import defpackage.nc3;
import defpackage.nj1;
import defpackage.ny1;
import defpackage.o3;
import defpackage.ob1;
import defpackage.oc3;
import defpackage.pc3;
import defpackage.qc3;
import defpackage.rc3;
import defpackage.sj1;
import defpackage.sy1;
import defpackage.ty1;
import defpackage.xb3;
import defpackage.y2;
import defpackage.yb3;
import defpackage.zy1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements ob1, yb3, androidx.lifecycle.g, kj2, gy1, o3, b3, ky1, zy1, sy1, ty1, mj1, kv0 {
    private final CopyOnWriteArrayList A;
    private final CopyOnWriteArrayList B;
    private final CopyOnWriteArrayList C;
    private final CopyOnWriteArrayList D;
    private final CopyOnWriteArrayList E;
    private boolean F;
    private boolean G;
    final g80 o = new g80();
    private final nj1 p = new nj1(new Runnable() { // from class: m40
        @Override // java.lang.Runnable
        public final void run() {
            ComponentActivity.this.T();
        }
    });
    private final n q = new n(this);
    final hj2 r;
    private xb3 s;
    private f0.c t;
    private ey1 u;
    final j v;
    final jv0 w;
    private int x;
    private final AtomicInteger y;
    private final n3 z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends n3 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: androidx.activity.ComponentActivity$a$a, reason: collision with other inner class name */
        class RunnableC0005a implements Runnable {
            final /* synthetic */ int m;
            final /* synthetic */ c3.a n;

            RunnableC0005a(int i, c3.a aVar) {
                this.m = i;
                this.n = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c(this.m, this.n.a());
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

        @Override // defpackage.n3
        public void f(int i, c3 c3Var, Object obj, y2 y2Var) {
            Bundle bundle;
            int i2;
            ComponentActivity componentActivity = ComponentActivity.this;
            c3.a b2 = c3Var.b(componentActivity, obj);
            if (b2 != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0005a(i, b2));
                return;
            }
            Intent a = c3Var.a(componentActivity, obj);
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
                l2.q(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a.getAction())) {
                l2.s(componentActivity, a, i, bundle2);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i2 = i;
                try {
                    l2.t(componentActivity, intentSenderRequest.d(), i2, intentSenderRequest.a(), intentSenderRequest.b(), intentSenderRequest.c(), 0, bundle2);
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements l {
        b() {
        }

        @Override // androidx.lifecycle.l
        public void b(ob1 ob1Var, i.a aVar) {
            if (aVar == i.a.ON_STOP) {
                Window window = ComponentActivity.this.getWindow();
                View peekDecorView = window != null ? window.peekDecorView() : null;
                if (peekDecorView != null) {
                    g.a(peekDecorView);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements l {
        c() {
        }

        @Override // androidx.lifecycle.l
        public void b(ob1 ob1Var, i.a aVar) {
            if (aVar == i.a.ON_DESTROY) {
                ComponentActivity.this.o.b();
                if (!ComponentActivity.this.isChangingConfigurations()) {
                    ComponentActivity.this.r().a();
                }
                ComponentActivity.this.v.g();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements l {
        d() {
        }

        @Override // androidx.lifecycle.l
        public void b(ob1 ob1Var, i.a aVar) {
            ComponentActivity.this.R();
            ComponentActivity.this.G().d(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class f implements l {
        f() {
        }

        @Override // androidx.lifecycle.l
        public void b(ob1 ob1Var, i.a aVar) {
            if (aVar != i.a.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                return;
            }
            ComponentActivity.this.u.n(h.a((ComponentActivity) ob1Var));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class g {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class h {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class i {
        Object a;
        xb3 b;

        i() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private interface j extends Executor {
        void S(View view);

        void g();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        public void S(View view) {
            if (this.o) {
                return;
            }
            this.o = true;
            view.getViewTreeObserver().addOnDrawListener(this);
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

        @Override // androidx.activity.ComponentActivity.j
        public void g() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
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
        hj2 a2 = hj2.a(this);
        this.r = a2;
        this.u = null;
        j Q = Q();
        this.v = Q;
        this.w = new jv0(Q, new lv0() { // from class: n40
            @Override // defpackage.lv0
            public final Object invoke() {
                return ComponentActivity.L(ComponentActivity.this);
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
        if (G() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i2 = Build.VERSION.SDK_INT;
        G().a(new b());
        G().a(new c());
        G().a(new d());
        a2.c();
        a0.c(this);
        if (i2 <= 23) {
            G().a(new androidx.activity.b(this));
        }
        u().c("android:support:activity-result", new fj2.b() { // from class: o40
            @Override // fj2.b
            public final Bundle a() {
                return ComponentActivity.K(ComponentActivity.this);
            }
        });
        O(new ny1() { // from class: p40
            @Override // defpackage.ny1
            public final void a(Context context) {
                ComponentActivity.J(ComponentActivity.this, context);
            }
        });
    }

    public static /* synthetic */ void J(ComponentActivity componentActivity, Context context) {
        Bundle a2 = componentActivity.u().a("android:support:activity-result");
        if (a2 != null) {
            componentActivity.z.g(a2);
        }
    }

    public static /* synthetic */ Bundle K(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        componentActivity.z.h(bundle);
        return bundle;
    }

    public static /* synthetic */ b83 L(ComponentActivity componentActivity) {
        componentActivity.reportFullyDrawn();
        return null;
    }

    private j Q() {
        return new k();
    }

    @Override // defpackage.ky1
    public final void A(a70 a70Var) {
        this.A.remove(a70Var);
    }

    @Override // defpackage.ty1
    public final void D(a70 a70Var) {
        this.E.remove(a70Var);
    }

    @Override // defpackage.sy1
    public final void E(a70 a70Var) {
        this.D.remove(a70Var);
    }

    @Override // defpackage.b3
    public final m3 F(c3 c3Var, a3 a3Var) {
        return V(c3Var, this.z, a3Var);
    }

    @Override // androidx.core.app.ComponentActivity, defpackage.ob1
    public androidx.lifecycle.i G() {
        return this.q;
    }

    public final void O(ny1 ny1Var) {
        this.o.a(ny1Var);
    }

    public final void P(a70 a70Var) {
        this.C.add(a70Var);
    }

    void R() {
        if (this.s == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this.s = iVar.b;
            }
            if (this.s == null) {
                this.s = new xb3();
            }
        }
    }

    public void S() {
        oc3.b(getWindow().getDecorView(), this);
        rc3.a(getWindow().getDecorView(), this);
        qc3.a(getWindow().getDecorView(), this);
        pc3.a(getWindow().getDecorView(), this);
        nc3.a(getWindow().getDecorView(), this);
    }

    public void T() {
        invalidateOptionsMenu();
    }

    public Object U() {
        return null;
    }

    public final m3 V(c3 c3Var, n3 n3Var, a3 a3Var) {
        return n3Var.j("activity_rq#" + this.y.getAndIncrement(), this, c3Var, a3Var);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        S();
        this.v.S(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.gy1
    public final ey1 b() {
        if (this.u == null) {
            this.u = new ey1(new e());
            G().a(new f());
        }
        return this.u;
    }

    @Override // defpackage.mj1
    public void f(sj1 sj1Var) {
        this.p.a(sj1Var);
    }

    @Override // androidx.lifecycle.g
    public f0.c i() {
        if (this.t == null) {
            this.t = new b0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.t;
    }

    @Override // androidx.lifecycle.g
    public la0 j() {
        do1 do1Var = new do1();
        if (getApplication() != null) {
            do1Var.c(f0.a.g, getApplication());
        }
        do1Var.c(a0.a, this);
        do1Var.c(a0.b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            do1Var.c(a0.c, getIntent().getExtras());
        }
        return do1Var;
    }

    @Override // defpackage.ty1
    public final void k(a70 a70Var) {
        this.E.add(a70Var);
    }

    @Override // defpackage.sy1
    public final void l(a70 a70Var) {
        this.D.add(a70Var);
    }

    @Override // defpackage.zy1
    public final void m(a70 a70Var) {
        this.B.add(a70Var);
    }

    @Override // defpackage.o3
    public final n3 n() {
        return this.z;
    }

    @Override // defpackage.zy1
    public final void o(a70 a70Var) {
        this.B.remove(a70Var);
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
            ((a70) it.next()).accept(configuration);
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
            ((a70) it.next()).accept(new ao1(z));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            ((a70) it.next()).accept(intent);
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
            ((a70) it.next()).accept(new i22(z));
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
        if (this.z.b(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        Object U = U();
        xb3 xb3Var = this.s;
        if (xb3Var == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            xb3Var = iVar.b;
        }
        if (xb3Var == null && U == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.a = U;
        iVar2.b = xb3Var;
        return iVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.i G = G();
        if (G instanceof n) {
            ((n) G).n(i.b.o);
        }
        super.onSaveInstanceState(bundle);
        this.r.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            ((a70) it.next()).accept(Integer.valueOf(i2));
        }
    }

    @Override // defpackage.yb3
    public xb3 r() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        R();
        return this.s;
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (g33.h()) {
                g33.c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.w.b();
            g33.f();
        } catch (Throwable th) {
            g33.f();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i2) {
        S();
        this.v.S(getWindow().getDecorView());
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

    @Override // defpackage.kj2
    public final fj2 u() {
        return this.r.b();
    }

    @Override // defpackage.mj1
    public void y(sj1 sj1Var) {
        this.p.f(sj1Var);
    }

    @Override // defpackage.ky1
    public final void z(a70 a70Var) {
        this.A.add(a70Var);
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
                ((a70) it.next()).accept(new ao1(z, configuration));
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
                ((a70) it.next()).accept(new i22(z, configuration));
            }
        } catch (Throwable th) {
            this.G = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        S();
        this.v.S(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        S();
        this.v.S(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
