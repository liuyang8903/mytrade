package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.b0;
import com.google.firebase.messaging.w;
import defpackage.gz2;
import defpackage.iq0;
import defpackage.kq0;
import defpackage.m4;
import defpackage.pb0;
import defpackage.pz2;
import defpackage.q43;
import defpackage.qv2;
import defpackage.sl0;
import defpackage.sv2;
import defpackage.vp0;
import defpackage.wl0;
import defpackage.wo1;
import defpackage.x42;
import defpackage.yy1;
import defpackage.z72;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    private static b0 m;
    static ScheduledExecutorService o;
    private final vp0 a;
    private final Context b;
    private final m c;
    private final w d;
    private final a e;
    private final Executor f;
    private final Executor g;
    private final gz2 h;
    private final o i;
    private boolean j;
    private final Application.ActivityLifecycleCallbacks k;
    private static final long l = TimeUnit.HOURS.toSeconds(8);
    static z72 n = new z72() { // from class: lq0
        @Override // defpackage.z72
        public final Object get() {
            return FirebaseMessaging.c();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a {
        private final qv2 a;
        private boolean b;
        private wl0 c;
        private Boolean d;

        a(qv2 qv2Var) {
            this.a = qv2Var;
        }

        public static /* synthetic */ void a(a aVar, sl0 sl0Var) {
            if (aVar.c()) {
                FirebaseMessaging.this.y();
            }
        }

        private Boolean d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context j = FirebaseMessaging.this.a.j();
            SharedPreferences sharedPreferences = j.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = j.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(j.getPackageName(), ChatMessage.IS_IMAGE)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.b) {
                    return;
                }
                Boolean d = d();
                this.d = d;
                if (d == null) {
                    wl0 wl0Var = new wl0() { // from class: com.google.firebase.messaging.k
                        @Override // defpackage.wl0
                        public final void a(sl0 sl0Var) {
                            FirebaseMessaging.a.a(FirebaseMessaging.a.this, sl0Var);
                        }
                    };
                    this.c = wl0Var;
                    this.a.b(pb0.class, wl0Var);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.a.s();
        }
    }

    FirebaseMessaging(vp0 vp0Var, kq0 kq0Var, z72 z72Var, z72 z72Var2, iq0 iq0Var, z72 z72Var3, qv2 qv2Var) {
        this(vp0Var, kq0Var, z72Var, z72Var2, iq0Var, z72Var3, qv2Var, new o(vp0Var.j()));
    }

    public static /* synthetic */ gz2 a(FirebaseMessaging firebaseMessaging, String str, b0.a aVar, String str2) {
        m(firebaseMessaging.b).f(firebaseMessaging.n(), str, str2, firebaseMessaging.i.a());
        if (aVar == null || !str2.equals(aVar.a)) {
            firebaseMessaging.s(str2);
        }
        return pz2.e(str2);
    }

    public static /* synthetic */ void b(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.t()) {
            firebaseMessaging.y();
        }
    }

    public static /* synthetic */ q43 c() {
        return null;
    }

    public static /* synthetic */ void e(FirebaseMessaging firebaseMessaging, CloudMessage cloudMessage) {
        firebaseMessaging.getClass();
        if (cloudMessage != null) {
            n.y(cloudMessage.m0());
            firebaseMessaging.q();
        }
    }

    public static /* synthetic */ void g(FirebaseMessaging firebaseMessaging, g0 g0Var) {
        if (firebaseMessaging.t()) {
            g0Var.n();
        }
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(vp0 vp0Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) vp0Var.i(FirebaseMessaging.class);
            x42.m(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    private static synchronized b0 m(Context context) {
        b0 b0Var;
        synchronized (FirebaseMessaging.class) {
            try {
                if (m == null) {
                    m = new b0(context);
                }
                b0Var = m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b0Var;
    }

    private String n() {
        return "[DEFAULT]".equals(this.a.l()) ? "" : this.a.n();
    }

    public static q43 p() {
        return (q43) n.get();
    }

    private void q() {
        this.c.e().e(this.f, new yy1() { // from class: pq0
            @Override // defpackage.yy1
            public final void a(Object obj) {
                FirebaseMessaging.e(FirebaseMessaging.this, (CloudMessage) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        r.c(this.b);
        t.f(this.b, this.c, w());
        if (w()) {
            q();
        }
    }

    private void s(String str) {
        if ("[DEFAULT]".equals(this.a.l())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.a.l());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new d(this.b).g(intent);
        }
    }

    private boolean w() {
        r.c(this.b);
        if (!r.d(this.b)) {
            return false;
        }
        if (this.a.i(m4.class) != null) {
            return true;
        }
        return n.a() && n != null;
    }

    private synchronized void x() {
        if (!this.j) {
            z(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (A(o())) {
            x();
        }
    }

    boolean A(b0.a aVar) {
        return aVar == null || aVar.b(this.i.a());
    }

    String j() {
        final b0.a o2 = o();
        if (!A(o2)) {
            return o2.a;
        }
        final String c = o.c(this.a);
        try {
            return (String) pz2.a(this.d.b(c, new w.a() { // from class: com.google.firebase.messaging.i
                @Override // com.google.firebase.messaging.w.a
                public final gz2 start() {
                    gz2 n2;
                    n2 = r0.c.f().n(r0.g, new sv2() { // from class: com.google.firebase.messaging.j
                        @Override // defpackage.sv2
                        public final gz2 a(Object obj) {
                            return FirebaseMessaging.a(FirebaseMessaging.this, r2, r3, (String) obj);
                        }
                    });
                    return n2;
                }
            }));
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException(e);
        }
    }

    void k(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (o == null) {
                    o = new ScheduledThreadPoolExecutor(1, new wo1("TAG"));
                }
                o.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context l() {
        return this.b;
    }

    b0.a o() {
        return m(this.b).d(n(), o.c(this.a));
    }

    public boolean t() {
        return this.e.c();
    }

    boolean u() {
        return this.i.g();
    }

    synchronized void v(boolean z) {
        this.j = z;
    }

    synchronized void z(long j) {
        k(new c0(this, Math.min(Math.max(30L, 2 * j), l)), j);
        this.j = true;
    }

    FirebaseMessaging(vp0 vp0Var, kq0 kq0Var, z72 z72Var, z72 z72Var2, iq0 iq0Var, z72 z72Var3, qv2 qv2Var, o oVar) {
        this(vp0Var, kq0Var, z72Var3, qv2Var, oVar, new m(vp0Var, oVar, z72Var, z72Var2, iq0Var), e.f(), e.c(), e.b());
    }

    FirebaseMessaging(vp0 vp0Var, kq0 kq0Var, z72 z72Var, qv2 qv2Var, o oVar, m mVar, Executor executor, Executor executor2, Executor executor3) {
        this.j = false;
        n = z72Var;
        this.a = vp0Var;
        this.e = new a(qv2Var);
        Context j = vp0Var.j();
        this.b = j;
        g gVar = new g();
        this.k = gVar;
        this.i = oVar;
        this.c = mVar;
        this.d = new w(executor);
        this.f = executor2;
        this.g = executor3;
        Context j2 = vp0Var.j();
        if (j2 instanceof Application) {
            ((Application) j2).registerActivityLifecycleCallbacks(gVar);
        } else {
            Log.w("FirebaseMessaging", "Context " + j2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (kq0Var != null) {
            kq0Var.a(new kq0.a() { // from class: mq0
            });
        }
        executor2.execute(new Runnable() { // from class: nq0
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.b(FirebaseMessaging.this);
            }
        });
        gz2 e = g0.e(this, oVar, mVar, j, e.g());
        this.h = e;
        e.e(executor2, new yy1() { // from class: com.google.firebase.messaging.h
            @Override // defpackage.yy1
            public final void a(Object obj) {
                FirebaseMessaging.g(FirebaseMessaging.this, (g0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: oq0
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.r();
            }
        });
    }
}
