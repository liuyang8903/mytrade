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
import defpackage.j40;
import defpackage.mb;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class km0 {
    private static final Object k = new Object();
    static final Map l = new c8();
    private final Context a;
    private final String b;
    private final gn0 c;
    private final j40 d;
    private final u51 g;
    private final oy1 h;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean();
    private final List i = new CopyOnWriteArrayList();
    private final List j = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void a(boolean z);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class b implements mb.a {
        private static AtomicReference a = new AtomicReference();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (lu1.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (a.get() == null) {
                    b bVar = new b();
                    if (b9.a(a, null, bVar)) {
                        mb.e(application);
                        mb.d().c(bVar);
                    }
                }
            }
        }

        @Override // mb.a
        public void a(boolean z) {
            synchronized (km0.k) {
                try {
                    ArrayList arrayList = new ArrayList(km0.l.values());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        km0 km0Var = (km0) obj;
                        if (km0Var.e.get()) {
                            km0Var.v(z);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
                if (b9.a(b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (km0.k) {
                try {
                    Iterator it = km0.l.values().iterator();
                    while (it.hasNext()) {
                        ((km0) it.next()).o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected km0(final Context context, String str, gn0 gn0Var) {
        this.a = (Context) kw1.l(context);
        this.b = kw1.f(str);
        this.c = (gn0) kw1.l(gn0Var);
        nh2 b2 = FirebaseInitProvider.b();
        in0.b("Firebase");
        in0.b("ComponentDiscovery");
        List b3 = y30.c(context, ComponentDiscoveryService.class).b();
        in0.a();
        in0.b("Runtime");
        j40.b f = j40.k(zt2.INSTANCE).d(b3).c(new FirebaseCommonRegistrar()).c(new ExecutorsRegistrar()).b(n30.q(context, Context.class, new Class[0])).b(n30.q(this, km0.class, new Class[0])).b(n30.q(gn0Var, gn0.class, new Class[0])).f(new c40());
        if (ew2.a(context) && FirebaseInitProvider.c()) {
            f.b(n30.q(b2, nh2.class, new Class[0]));
        }
        j40 e = f.e();
        this.d = e;
        in0.a();
        this.g = new u51(new oy1() { // from class: im0
            @Override // defpackage.oy1
            public final Object get() {
                return km0.b(km0.this, context);
            }
        });
        this.h = e.c(za0.class);
        g(new a() { // from class: jm0
            @Override // km0.a
            public final void a(boolean z) {
                km0.a(km0.this, z);
            }
        });
        in0.a();
    }

    public static /* synthetic */ void a(km0 km0Var, boolean z) {
        if (z) {
            km0Var.getClass();
        } else {
            ((za0) km0Var.h.get()).h();
        }
    }

    public static /* synthetic */ x90 b(km0 km0Var, Context context) {
        return new x90(context, km0Var.n(), (vy1) km0Var.d.a(vy1.class));
    }

    private void h() {
        kw1.q(!this.f.get(), "FirebaseApp was deleted");
    }

    public static km0 k() {
        km0 km0Var;
        synchronized (k) {
            try {
                km0Var = (km0) l.get("[DEFAULT]");
                if (km0Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + hx1.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((za0) km0Var.h.get()).h();
            } catch (Throwable th) {
                throw th;
            }
        }
        return km0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!ew2.a(this.a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            c.b(this.a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.d.n(t());
        ((za0) this.h.get()).h();
    }

    public static km0 p(Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return k();
                }
                gn0 a2 = gn0.a(context);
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

    public static km0 q(Context context, gn0 gn0Var) {
        return r(context, gn0Var, "[DEFAULT]");
    }

    public static km0 r(Context context, gn0 gn0Var, String str) {
        km0 km0Var;
        b.c(context);
        String u = u(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            Map map = l;
            kw1.q(!map.containsKey(u), "FirebaseApp name " + u + " already exists!");
            kw1.m(context, "Application context cannot be null.");
            km0Var = new km0(context, u, gn0Var);
            map.put(u, km0Var);
        }
        km0Var.o();
        return km0Var;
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
        if (obj instanceof km0) {
            return this.b.equals(((km0) obj).l());
        }
        return false;
    }

    public void g(a aVar) {
        h();
        if (this.e.get() && mb.d().f()) {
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

    public gn0 m() {
        h();
        return this.c;
    }

    public String n() {
        return vb.c(l().getBytes(Charset.defaultCharset())) + "+" + vb.c(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        h();
        return ((x90) this.g.get()).b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        return sp1.c(this).a("name", this.b).a("options", this.c).toString();
    }
}
