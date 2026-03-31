package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xq1 {
    private final Context a;
    private final jp1 b;
    private final Activity c;
    private final Intent d;
    private hr1 e;
    private final List f;
    private Bundle g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        private final int a;
        private final Bundle b;

        public a(int i, Bundle bundle) {
            this.a = i;
            this.b = bundle;
        }

        public final Bundle a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    public xq1(Context context) {
        Intent launchIntentForPackage;
        k61.e(context, "context");
        this.a = context;
        this.b = new jp1(context);
        Activity activity = (Activity) xm2.n(xm2.u(xm2.f(context, new nv0() { // from class: vq1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                Context c;
                c = xq1.c((Context) obj);
                return c;
            }
        }), new nv0() { // from class: wq1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                Activity d;
                d = xq1.d((Context) obj);
                return d;
            }
        }));
        this.c = activity;
        if (activity != null) {
            launchIntentForPackage = new Intent(context, activity.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.d = launchIntentForPackage;
        this.f = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context c(Context context) {
        k61.e(context, "it");
        ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
        if (contextWrapper != null) {
            return contextWrapper.getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity d(Context context) {
        k61.e(context, "it");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    private final void g() {
        ArrayList arrayList = new ArrayList();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        ar1 ar1Var = null;
        for (a aVar : this.f) {
            int b = aVar.b();
            Bundle a2 = aVar.a();
            ar1 h = h(b);
            if (h == null) {
                throw new IllegalArgumentException("Navigation destination " + ar1.r.d(this.b, b) + " cannot be found in the navigation graph " + this.e);
            }
            for (int i : h.i(ar1Var)) {
                arrayList.add(Integer.valueOf(i));
                arrayList2.add(a2);
            }
            ar1Var = h;
        }
        this.d.putExtra("android-support-nav:controller:deepLinkIds", j20.u0(arrayList));
        this.d.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
    }

    private final ar1 h(int i) {
        v7 v7Var = new v7();
        hr1 hr1Var = this.e;
        k61.b(hr1Var);
        v7Var.add(hr1Var);
        while (!v7Var.isEmpty()) {
            ar1 ar1Var = (ar1) v7Var.removeFirst();
            if (ar1Var.r() == i) {
                return ar1Var;
            }
            if (ar1Var instanceof hr1) {
                Iterator it = ((hr1) ar1Var).iterator();
                while (it.hasNext()) {
                    v7Var.add((ar1) it.next());
                }
            }
        }
        return null;
    }

    public static /* synthetic */ xq1 k(xq1 xq1Var, int i, Bundle bundle, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        return xq1Var.j(i, bundle);
    }

    private final void l() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            int b = ((a) it.next()).b();
            if (h(b) == null) {
                throw new IllegalArgumentException("Navigation destination " + ar1.r.d(this.b, b) + " cannot be found in the navigation graph " + this.e);
            }
        }
    }

    public final xq1 e(int i, Bundle bundle) {
        this.f.add(new a(i, bundle));
        if (this.e != null) {
            l();
        }
        return this;
    }

    public final oz2 f() {
        if (this.e == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        if (this.f.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        g();
        oz2 d = oz2.i(this.a).d(new Intent(this.d));
        k61.d(d, "addNextIntentWithParentStack(...)");
        int m = d.m();
        for (int i = 0; i < m; i++) {
            Intent k = d.k(i);
            if (k != null) {
                k.putExtra("android-support-nav:controller:deepLinkIntent", this.d);
            }
        }
        return d;
    }

    public final xq1 i(Bundle bundle) {
        this.g = bundle;
        this.d.putExtra("android-support-nav:controller:deepLinkExtras", bundle);
        return this;
    }

    public final xq1 j(int i, Bundle bundle) {
        this.f.clear();
        this.f.add(new a(i, bundle));
        if (this.e != null) {
            l();
        }
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xq1(qp1 qp1Var) {
        this(qp1Var.t());
        k61.e(qp1Var, "navController");
        this.e = qp1Var.x();
    }
}
