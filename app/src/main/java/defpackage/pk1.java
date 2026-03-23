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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pk1 {
    private final Context a;
    private final bj1 b;
    private final Activity c;
    private final Intent d;
    private zk1 e;
    private final List f;
    private Bundle g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public pk1(Context context) {
        Intent launchIntentForPackage;
        v11.e(context, "context");
        this.a = context;
        this.b = new bj1(context);
        Activity activity = (Activity) wb2.l(wb2.p(wb2.d(context, new lr0() { // from class: nk1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                Context c;
                c = pk1.c((Context) obj);
                return c;
            }
        }), new lr0() { // from class: ok1
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                Activity d;
                d = pk1.d((Context) obj);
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
        v11.e(context, "it");
        ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
        if (contextWrapper != null) {
            return contextWrapper.getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity d(Context context) {
        v11.e(context, "it");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    private final void g() {
        ArrayList arrayList = new ArrayList();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        sk1 sk1Var = null;
        for (a aVar : this.f) {
            int b = aVar.b();
            Bundle a2 = aVar.a();
            sk1 h = h(b);
            if (h == null) {
                throw new IllegalArgumentException("Navigation destination " + sk1.r.d(this.b, b) + " cannot be found in the navigation graph " + this.e);
            }
            for (int i : h.k(sk1Var)) {
                arrayList.add(Integer.valueOf(i));
                arrayList2.add(a2);
            }
            sk1Var = h;
        }
        this.d.putExtra("android-support-nav:controller:deepLinkIds", j10.n0(arrayList));
        this.d.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList2);
    }

    private final sk1 h(int i) {
        y7 y7Var = new y7();
        zk1 zk1Var = this.e;
        v11.b(zk1Var);
        y7Var.add(zk1Var);
        while (!y7Var.isEmpty()) {
            sk1 sk1Var = (sk1) y7Var.removeFirst();
            if (sk1Var.s() == i) {
                return sk1Var;
            }
            if (sk1Var instanceof zk1) {
                Iterator it = ((zk1) sk1Var).iterator();
                while (it.hasNext()) {
                    y7Var.add((sk1) it.next());
                }
            }
        }
        return null;
    }

    public static /* synthetic */ pk1 k(pk1 pk1Var, int i, Bundle bundle, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        return pk1Var.j(i, bundle);
    }

    private final void l() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            int b = ((a) it.next()).b();
            if (h(b) == null) {
                throw new IllegalArgumentException("Navigation destination " + sk1.r.d(this.b, b) + " cannot be found in the navigation graph " + this.e);
            }
        }
    }

    public final pk1 e(int i, Bundle bundle) {
        this.f.add(new a(i, bundle));
        if (this.e != null) {
            l();
        }
        return this;
    }

    public final ln2 f() {
        if (this.e == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        if (this.f.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        g();
        ln2 f = ln2.k(this.a).f(new Intent(this.d));
        v11.d(f, "addNextIntentWithParentStack(...)");
        int m = f.m();
        for (int i = 0; i < m; i++) {
            Intent l = f.l(i);
            if (l != null) {
                l.putExtra("android-support-nav:controller:deepLinkIntent", this.d);
            }
        }
        return f;
    }

    public final pk1 i(Bundle bundle) {
        this.g = bundle;
        this.d.putExtra("android-support-nav:controller:deepLinkExtras", bundle);
        return this;
    }

    public final pk1 j(int i, Bundle bundle) {
        this.f.clear();
        this.f.add(new a(i, bundle));
        if (this.e != null) {
            l();
        }
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pk1(ij1 ij1Var) {
        this(ij1Var.t());
        v11.e(ij1Var, "navController");
        this.e = ij1Var.x();
    }
}
