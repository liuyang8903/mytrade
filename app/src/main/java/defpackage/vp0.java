package defpackage;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import defpackage.h50;
import defpackage.qb;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class vp0 {
    private static final Object k = new Object();
    static final Map l = new z7();
    private final Context a;
    private final String b;
    private final rq0 c;
    private final h50 d;
    private final sa1 g;
    private final z72 h;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean();
    private final List i = new CopyOnWriteArrayList();
    private final List j = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void a(boolean z);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b implements qb.a {
        private static AtomicReference a = new AtomicReference();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (q22.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (a.get() == null) {
                    b bVar = new b();
                    if (y8.a(a, null, bVar)) {
                        qb.e(application);
                        qb.d().c(bVar);
                    }
                }
            }
        }

        @Override // qb.a
        public void a(boolean z) {
            synchronized (vp0.k) {
                try {
                    ArrayList arrayList = new ArrayList(vp0.l.values());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        vp0 vp0Var = (vp0) obj;
                        if (vp0Var.e.get()) {
                            vp0Var.v(z);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends BroadcastReceiver {
        private static AtomicReference b = new AtomicReference();
        private final Context a;

        public c(Context context) {
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (b.get() == null) {
                c cVar = new c(context);
                if (y8.a(b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (vp0.k) {
                try {
                    Iterator it = vp0.l.values().iterator();
                    while (it.hasNext()) {
                        ((vp0) it.next()).o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected vp0(final Context context, String str, rq0 rq0Var) {
        this.a = (Context) x42.l(context);
        this.b = x42.f(str);
        this.c = (rq0) x42.l(rq0Var);
        jt2 b2 = FirebaseInitProvider.b();
        tq0.b("Firebase");
        tq0.b("ComponentDiscovery");
        List b3 = w40.c(context, ComponentDiscoveryService.class).b();
        tq0.a();
        tq0.b("Runtime");
        h50.b f = h50.k(h73.INSTANCE).d(b3).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(l40.q(context, Context.class, new Class[0])).b(l40.q(this, vp0.class, new Class[0])).b(l40.q(rq0Var, rq0.class, new Class[0])).f(new a50());
        if (u93.a(context) && FirebaseInitProvider.c()) {
            f.b(l40.q(b2, jt2.class, new Class[0]));
        }
        h50 e = f.e();
        this.d = e;
        tq0.a();
        this.g = new sa1(new z72() { // from class: tp0
            @Override // defpackage.z72
            public final Object get() {
                return vp0.b(vp0.this, context);
            }
        });
        this.h = e.c(xc0.class);
        g(new a() { // from class: up0
            @Override // vp0.a
            public final void a(boolean z) {
                vp0.a(vp0.this, z);
            }
        });
        tq0.a();
    }

    public static /* synthetic */ void a(vp0 vp0Var, boolean z) {
        if (z) {
            vp0Var.getClass();
        } else {
            ((xc0) vp0Var.h.get()).h();
        }
    }

    public static /* synthetic */ ob0 b(vp0 vp0Var, Context context) {
        return new ob0(context, vp0Var.n(), (g82) vp0Var.d.a(g82.class));
    }

    private void h() {
        x42.q(!this.f.get(), "FirebaseApp was deleted");
    }

    public static vp0 k() {
        vp0 vp0Var;
        synchronized (k) {
            try {
                vp0Var = (vp0) l.get("[DEFAULT]");
                if (vp0Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + l62.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((xc0) vp0Var.h.get()).h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return vp0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!u93.a(this.a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            c.b(this.a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.d.n(t());
        ((xc0) this.h.get()).h();
    }

    public static vp0 p(Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return k();
                }
                rq0 a2 = rq0.a(context);
                if (a2 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return q(context, a2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static vp0 q(Context context, rq0 rq0Var) {
        return r(context, rq0Var, "[DEFAULT]");
    }

    public static vp0 r(Context context, rq0 rq0Var, String str) {
        vp0 vp0Var;
        b.c(context);
        String u = u(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            Map map = l;
            x42.q(!map.containsKey(u), "FirebaseApp name " + u + " already exists!");
            x42.m(context, "Application context cannot be null.");
            vp0Var = new vp0(context, u, rq0Var);
            map.put(u, vp0Var);
        }
        vp0Var.o();
        return vp0Var;
    }

    private static String u(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(z);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof vp0) {
            return this.b.equals(((vp0) obj).l());
        }
        return false;
    }

    public void g(a aVar) {
        h();
        if (this.e.get() && qb.d().f()) {
            aVar.a(true);
        }
        this.i.add(aVar);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public Object i(Class cls) {
        h();
        return this.d.a(cls);
    }

    public Context j() {
        h();
        return this.a;
    }

    public String l() {
        h();
        return this.b;
    }

    public rq0 m() {
        h();
        return this.c;
    }

    public String n() {
        return zb.c(l().getBytes(Charset.defaultCharset())) + "+" + zb.c(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        h();
        return ((ob0) this.g.get()).b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        return rx1.c(this).a("name", this.b).a("options", this.c).toString();
    }
}
