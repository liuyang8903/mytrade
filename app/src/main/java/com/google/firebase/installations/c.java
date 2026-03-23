package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.firebase.installations.c;
import com.google.firebase.installations.d;
import defpackage.bn2;
import defpackage.bq2;
import defpackage.dn2;
import defpackage.g03;
import defpackage.h11;
import defpackage.km0;
import defpackage.kw1;
import defpackage.mn2;
import defpackage.oy1;
import defpackage.sm0;
import defpackage.u51;
import defpackage.xm0;
import defpackage.y22;
import defpackage.yt1;
import defpackage.zt1;
import defpackage.zx0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class c implements xm0 {
    private static final Object m = new Object();
    private static final ThreadFactory n = new a();
    private final km0 a;
    private final sm0 b;
    private final yt1 c;
    private final i d;
    private final u51 e;
    private final y22 f;
    private final Object g;
    private final ExecutorService h;
    private final Executor i;
    private String j;
    private Set k;
    private final List l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.a.getAndIncrement())));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[bq2.b.values().length];
            b = iArr;
            try {
                iArr[bq2.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[bq2.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[bq2.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[h11.b.values().length];
            a = iArr2;
            try {
                iArr2[h11.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[h11.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    c(final km0 km0Var, oy1 oy1Var, ExecutorService executorService, Executor executor) {
        this(executorService, executor, km0Var, new sm0(km0Var.j(), oy1Var), new yt1(km0Var), i.c(), new u51(new oy1() { // from class: tm0
            @Override // defpackage.oy1
            public final Object get() {
                return c.e(km0.this);
            }
        }), new y22());
    }

    private synchronized void A(String str) {
        this.j = str;
    }

    private synchronized void B(zt1 zt1Var, zt1 zt1Var2) {
        if (this.k.size() != 0 && !TextUtils.equals(zt1Var.d(), zt1Var2.d())) {
            Iterator it = this.k.iterator();
            if (it.hasNext()) {
                g03.a(it.next());
                zt1Var2.d();
                throw null;
            }
        }
    }

    public static /* synthetic */ zx0 e(km0 km0Var) {
        return new zx0(km0Var);
    }

    private bn2 f() {
        dn2 dn2Var = new dn2();
        h(new e(this.d, dn2Var));
        return dn2Var.a();
    }

    private bn2 g() {
        dn2 dn2Var = new dn2();
        h(new f(dn2Var));
        return dn2Var.a();
    }

    private void h(h hVar) {
        synchronized (this.g) {
            this.l.add(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(boolean r3) {
        /*
            r2 = this;
            zt1 r0 = r2.r()
            boolean r1 = r0.i()     // Catch: com.google.firebase.installations.d -> L1d
            if (r1 != 0) goto L24
            boolean r1 = r0.l()     // Catch: com.google.firebase.installations.d -> L1d
            if (r1 == 0) goto L11
            goto L24
        L11:
            if (r3 != 0) goto L1f
            com.google.firebase.installations.i r3 = r2.d     // Catch: com.google.firebase.installations.d -> L1d
            boolean r3 = r3.f(r0)     // Catch: com.google.firebase.installations.d -> L1d
            if (r3 == 0) goto L1c
            goto L1f
        L1c:
            return
        L1d:
            r3 = move-exception
            goto L61
        L1f:
            zt1 r3 = r2.k(r0)     // Catch: com.google.firebase.installations.d -> L1d
            goto L28
        L24:
            zt1 r3 = r2.x(r0)     // Catch: com.google.firebase.installations.d -> L1d
        L28:
            r2.u(r3)
            r2.B(r0, r3)
            boolean r0 = r3.k()
            if (r0 == 0) goto L3b
            java.lang.String r0 = r3.d()
            r2.A(r0)
        L3b:
            boolean r0 = r3.i()
            if (r0 == 0) goto L4c
            com.google.firebase.installations.d r3 = new com.google.firebase.installations.d
            com.google.firebase.installations.d$a r0 = com.google.firebase.installations.d.a.BAD_CONFIG
            r3.<init>(r0)
            r2.y(r3)
            return
        L4c:
            boolean r0 = r3.j()
            if (r0 == 0) goto L5d
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r0 = "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."
            r3.<init>(r0)
            r2.y(r3)
            return
        L5d:
            r2.z(r3)
            return
        L61:
            r2.y(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.c.i(boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(final boolean z) {
        zt1 s = s();
        if (z) {
            s = s.p();
        }
        z(s);
        this.i.execute(new Runnable() { // from class: vm0
            @Override // java.lang.Runnable
            public final void run() {
                c.this.i(z);
            }
        });
    }

    private zt1 k(zt1 zt1Var) {
        bq2 e = this.b.e(l(), zt1Var.d(), t(), zt1Var.f());
        int i = b.b[e.b().ordinal()];
        if (i == 1) {
            return zt1Var.o(e.c(), e.d(), this.d.b());
        }
        if (i == 2) {
            return zt1Var.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        A(null);
        return zt1Var.r();
    }

    private synchronized String n() {
        return this.j;
    }

    private zx0 o() {
        return (zx0) this.e.get();
    }

    public static c p() {
        return q(km0.k());
    }

    public static c q(km0 km0Var) {
        kw1.b(km0Var != null, "Null is not a valid value of FirebaseApp.");
        return (c) km0Var.i(xm0.class);
    }

    /* JADX WARN: Finally extract failed */
    private zt1 r() {
        zt1 d;
        synchronized (m) {
            try {
                com.google.firebase.installations.b a2 = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
                try {
                    d = this.c.d();
                    if (a2 != null) {
                        a2.b();
                    }
                } catch (Throwable th) {
                    if (a2 != null) {
                        a2.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return d;
    }

    /* JADX WARN: Finally extract failed */
    private zt1 s() {
        zt1 d;
        synchronized (m) {
            try {
                com.google.firebase.installations.b a2 = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
                try {
                    d = this.c.d();
                    if (d.j()) {
                        d = this.c.b(d.t(w(d)));
                    }
                    if (a2 != null) {
                        a2.b();
                    }
                } catch (Throwable th) {
                    if (a2 != null) {
                        a2.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return d;
    }

    /* JADX WARN: Finally extract failed */
    private void u(zt1 zt1Var) {
        synchronized (m) {
            try {
                com.google.firebase.installations.b a2 = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
                try {
                    this.c.b(zt1Var);
                    if (a2 != null) {
                        a2.b();
                    }
                } catch (Throwable th) {
                    if (a2 != null) {
                        a2.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void v() {
        kw1.g(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        kw1.g(t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        kw1.g(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        kw1.b(i.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        kw1.b(i.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String w(zt1 zt1Var) {
        if ((!this.a.l().equals("CHIME_ANDROID_SDK") && !this.a.t()) || !zt1Var.m()) {
            return this.f.a();
        }
        String f = o().f();
        return TextUtils.isEmpty(f) ? this.f.a() : f;
    }

    private zt1 x(zt1 zt1Var) {
        h11 d = this.b.d(l(), zt1Var.d(), t(), m(), (zt1Var.d() == null || zt1Var.d().length() != 11) ? null : o().i());
        int i = b.a[d.e().ordinal()];
        if (i == 1) {
            return zt1Var.s(d.c(), d.d(), this.d.b(), d.b().c(), d.b().d());
        }
        if (i == 2) {
            return zt1Var.q("BAD CONFIG");
        }
        throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
    }

    private void y(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void z(zt1 zt1Var) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).a(zt1Var)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xm0
    public bn2 a(final boolean z) {
        v();
        bn2 f = f();
        this.h.execute(new Runnable() { // from class: wm0
            @Override // java.lang.Runnable
            public final void run() {
                c.this.j(z);
            }
        });
        return f;
    }

    @Override // defpackage.xm0
    public bn2 getId() {
        v();
        String n2 = n();
        if (n2 != null) {
            return mn2.e(n2);
        }
        bn2 g = g();
        this.h.execute(new Runnable() { // from class: um0
            @Override // java.lang.Runnable
            public final void run() {
                c.this.j(false);
            }
        });
        return g;
    }

    String l() {
        return this.a.m().b();
    }

    String m() {
        return this.a.m().c();
    }

    String t() {
        return this.a.m().e();
    }

    c(ExecutorService executorService, Executor executor, km0 km0Var, sm0 sm0Var, yt1 yt1Var, i iVar, u51 u51Var, y22 y22Var) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = km0Var;
        this.b = sm0Var;
        this.c = yt1Var;
        this.d = iVar;
        this.e = u51Var;
        this.f = y22Var;
        this.h = executorService;
        this.i = executor;
    }
}
