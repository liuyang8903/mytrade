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
import defpackage.as2;
import defpackage.bn2;
import defpackage.fj0;
import defpackage.jj0;
import defpackage.km0;
import defpackage.kw1;
import defpackage.mn2;
import defpackage.oi1;
import defpackage.oy1;
import defpackage.rj2;
import defpackage.s4;
import defpackage.tj2;
import defpackage.xm0;
import defpackage.xq1;
import defpackage.y90;
import defpackage.zm0;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    private static b0 m;
    static ScheduledExecutorService o;
    private final km0 a;
    private final Context b;
    private final m c;
    private final w d;
    private final a e;
    private final Executor f;
    private final Executor g;
    private final bn2 h;
    private final o i;
    private boolean j;
    private final Application.ActivityLifecycleCallbacks k;
    private static final long l = TimeUnit.HOURS.toSeconds(8);
    static oy1 n = new oy1() { // from class: an0
        @Override // defpackage.oy1
        public final Object get() {
            return FirebaseMessaging.c();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a {
        private final rj2 a;
        private boolean b;
        private jj0 c;
        private Boolean d;

        a(rj2 rj2Var) {
            this.a = rj2Var;
        }

        public static /* synthetic */ void a(a aVar, fj0 fj0Var) {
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
                    jj0 jj0Var = new jj0() { // from class: com.google.firebase.messaging.k
                        @Override // defpackage.jj0
                        public final void a(fj0 fj0Var) {
                            FirebaseMessaging.a.a(FirebaseMessaging.a.this, fj0Var);
                        }
                    };
                    this.c = jj0Var;
                    this.a.b(y90.class, jj0Var);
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

    FirebaseMessaging(km0 km0Var, zm0 zm0Var, oy1 oy1Var, oy1 oy1Var2, xm0 xm0Var, oy1 oy1Var3, rj2 rj2Var) {
        this(km0Var, zm0Var, oy1Var, oy1Var2, xm0Var, oy1Var3, rj2Var, new o(km0Var.j()));
    }

    public static /* synthetic */ bn2 a(FirebaseMessaging firebaseMessaging, String str, b0.a aVar, String str2) {
        m(firebaseMessaging.b).f(firebaseMessaging.n(), str, str2, firebaseMessaging.i.a());
        if (aVar == null || !str2.equals(aVar.a)) {
            firebaseMessaging.s(str2);
        }
        return mn2.e(str2);
    }

    public static /* synthetic */ void b(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.t()) {
            firebaseMessaging.y();
        }
    }

    public static /* synthetic */ as2 c() {
        return null;
    }

    public static /* synthetic */ void e(FirebaseMessaging firebaseMessaging, CloudMessage cloudMessage) {
        firebaseMessaging.getClass();
        if (cloudMessage != null) {
            n.y(cloudMessage.c0());
            firebaseMessaging.q();
        }
    }

    public static /* synthetic */ void g(FirebaseMessaging firebaseMessaging, g0 g0Var) {
        if (firebaseMessaging.t()) {
            g0Var.n();
        }
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(km0 km0Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) km0Var.i(FirebaseMessaging.class);
            kw1.m(firebaseMessaging, "Firebase Messaging component is not present");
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

    public static as2 p() {
        return (as2) n.get();
    }

    private void q() {
        this.c.e().e(this.f, new xq1() { // from class: en0
            @Override // defpackage.xq1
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
        if (this.a.i(s4.class) != null) {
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
            return (String) mn2.a(this.d.b(c, new w.a() { // from class: com.google.firebase.messaging.i
                @Override // com.google.firebase.messaging.w.a
                public final bn2 start() {
                    bn2 n2;
                    n2 = r0.c.f().n(r0.g, new tj2() { // from class: com.google.firebase.messaging.j
                        @Override // defpackage.tj2
                        public final bn2 a(Object obj) {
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
                    o = new ScheduledThreadPoolExecutor(1, new oi1("TAG"));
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

    FirebaseMessaging(km0 km0Var, zm0 zm0Var, oy1 oy1Var, oy1 oy1Var2, xm0 xm0Var, oy1 oy1Var3, rj2 rj2Var, o oVar) {
        this(km0Var, zm0Var, oy1Var3, rj2Var, oVar, new m(km0Var, oVar, oy1Var, oy1Var2, xm0Var), e.f(), e.c(), e.b());
    }

    FirebaseMessaging(km0 km0Var, zm0 zm0Var, oy1 oy1Var, rj2 rj2Var, o oVar, m mVar, Executor executor, Executor executor2, Executor executor3) {
        this.j = false;
        n = oy1Var;
        this.a = km0Var;
        this.e = new a(rj2Var);
        Context j = km0Var.j();
        this.b = j;
        g gVar = new g();
        this.k = gVar;
        this.i = oVar;
        this.c = mVar;
        this.d = new w(executor);
        this.f = executor2;
        this.g = executor3;
        Context j2 = km0Var.j();
        if (j2 instanceof Application) {
            ((Application) j2).registerActivityLifecycleCallbacks(gVar);
        } else {
            Log.w("FirebaseMessaging", "Context " + j2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (zm0Var != null) {
            zm0Var.a(new zm0.a() { // from class: bn0
            });
        }
        executor2.execute(new Runnable() { // from class: cn0
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.b(FirebaseMessaging.this);
            }
        });
        bn2 e = g0.e(this, oVar, mVar, j, e.g());
        this.h = e;
        e.e(executor2, new xq1() { // from class: com.google.firebase.messaging.h
            @Override // defpackage.xq1
            public final void a(Object obj) {
                FirebaseMessaging.g(FirebaseMessaging.this, (g0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: dn0
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.r();
            }
        });
    }
}
