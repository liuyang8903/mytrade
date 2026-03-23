package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.i;
import androidx.lifecycle.t;
import androidx.lifecycle.w;
import defpackage.p61;
import defpackage.rh0;
import defpackage.sa0;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t implements p61 {
    public static final b u = new b(null);
    private static final t v = new t();
    private int m;
    private int n;
    private Handler q;
    private boolean o = true;
    private boolean p = true;
    private final n r = new n(this);
    private final Runnable s = new Runnable() { // from class: dx1
        @Override // java.lang.Runnable
        public final void run() {
            t.j(t.this);
        }
    };
    private final w.a t = new d();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public static final a a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            v11.e(activity, "activity");
            v11.e(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        public final p61 a() {
            return t.v;
        }

        public final void b(Context context) {
            v11.e(context, "context");
            t.v.i(context);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c extends rh0 {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a extends rh0 {
            final /* synthetic */ t this$0;

            a(t tVar) {
                this.this$0 = tVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                v11.e(activity, "activity");
                this.this$0.f();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                v11.e(activity, "activity");
                this.this$0.g();
            }
        }

        c() {
        }

        @Override // defpackage.rh0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            v11.e(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                w.n.b(activity).f(t.this.t);
            }
        }

        @Override // defpackage.rh0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            v11.e(activity, "activity");
            t.this.e();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            v11.e(activity, "activity");
            a.a(activity, new a(t.this));
        }

        @Override // defpackage.rh0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            v11.e(activity, "activity");
            t.this.h();
        }
    }

    private t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(t tVar) {
        tVar.k();
        tVar.l();
    }

    @Override // defpackage.p61
    public i E() {
        return this.r;
    }

    public final void e() {
        int i = this.n - 1;
        this.n = i;
        if (i == 0) {
            Handler handler = this.q;
            v11.b(handler);
            handler.postDelayed(this.s, 700L);
        }
    }

    public final void f() {
        int i = this.n + 1;
        this.n = i;
        if (i == 1) {
            if (this.o) {
                this.r.i(i.a.ON_RESUME);
                this.o = false;
            } else {
                Handler handler = this.q;
                v11.b(handler);
                handler.removeCallbacks(this.s);
            }
        }
    }

    public final void g() {
        int i = this.m + 1;
        this.m = i;
        if (i == 1 && this.p) {
            this.r.i(i.a.ON_START);
            this.p = false;
        }
    }

    public final void h() {
        this.m--;
        l();
    }

    public final void i(Context context) {
        v11.e(context, "context");
        this.q = new Handler();
        this.r.i(i.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        v11.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void k() {
        if (this.n == 0) {
            this.o = true;
            this.r.i(i.a.ON_PAUSE);
        }
    }

    public final void l() {
        if (this.m == 0 && this.o) {
            this.r.i(i.a.ON_STOP);
            this.p = true;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d implements w.a {
        d() {
        }

        @Override // androidx.lifecycle.w.a
        public void a() {
            t.this.f();
        }

        @Override // androidx.lifecycle.w.a
        public void c() {
            t.this.g();
        }

        @Override // androidx.lifecycle.w.a
        public void b() {
        }
    }
}
