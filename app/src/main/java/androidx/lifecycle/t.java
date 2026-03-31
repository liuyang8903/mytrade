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
import defpackage.ek0;
import defpackage.k61;
import defpackage.ob1;
import defpackage.qc0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class t implements ob1 {
    public static final b u = new b(null);
    private static final t v = new t();
    private int m;
    private int n;
    private Handler q;
    private boolean o = true;
    private boolean p = true;
    private final n r = new n(this);
    private final Runnable s = new Runnable() { // from class: h62
        @Override // java.lang.Runnable
        public final void run() {
            t.j(t.this);
        }
    };
    private final w.a t = new d();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public static final a a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            k61.e(activity, "activity");
            k61.e(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        public final ob1 a() {
            return t.v;
        }

        public final void b(Context context) {
            k61.e(context, "context");
            t.v.i(context);
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends ek0 {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a extends ek0 {
            final /* synthetic */ t this$0;

            a(t tVar) {
                this.this$0 = tVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                k61.e(activity, "activity");
                this.this$0.f();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                k61.e(activity, "activity");
                this.this$0.g();
            }
        }

        c() {
        }

        @Override // defpackage.ek0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            k61.e(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                w.n.b(activity).f(t.this.t);
            }
        }

        @Override // defpackage.ek0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            k61.e(activity, "activity");
            t.this.e();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            k61.e(activity, "activity");
            a.a(activity, new a(t.this));
        }

        @Override // defpackage.ek0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            k61.e(activity, "activity");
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

    @Override // defpackage.ob1
    public i G() {
        return this.r;
    }

    public final void e() {
        int i = this.n - 1;
        this.n = i;
        if (i == 0) {
            Handler handler = this.q;
            k61.b(handler);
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
                k61.b(handler);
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
        k61.e(context, "context");
        this.q = new Handler();
        this.r.i(i.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        k61.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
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

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
