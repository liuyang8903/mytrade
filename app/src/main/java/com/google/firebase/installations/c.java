package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.firebase.installations.c;
import com.google.firebase.installations.d;
import defpackage.dq0;
import defpackage.e22;
import defpackage.f22;
import defpackage.gz2;
import defpackage.he3;
import defpackage.ic2;
import defpackage.iq0;
import defpackage.iz2;
import defpackage.j21;
import defpackage.n23;
import defpackage.pz2;
import defpackage.s51;
import defpackage.sa1;
import defpackage.vp0;
import defpackage.x42;
import defpackage.z72;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c implements iq0 {
    private static final Object m = new Object();
    private static final ThreadFactory n = new a();
    private final vp0 a;
    private final dq0 b;
    private final e22 c;
    private final i d;
    private final sa1 e;
    private final ic2 f;
    private final Object g;
    private final ExecutorService h;
    private final Executor i;
    private String j;
    private Set k;
    private final List l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.a.getAndIncrement())));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[n23.b.values().length];
            b = iArr;
            try {
                iArr[n23.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[n23.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[n23.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[s51.b.values().length];
            a = iArr2;
            try {
                iArr2[s51.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[s51.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    c(final vp0 vp0Var, z72 z72Var, ExecutorService executorService, Executor executor) {
        this(executorService, executor, vp0Var, new dq0(vp0Var.j(), z72Var), new e22(vp0Var), i.c(), new sa1(new z72() { // from class: eq0
            @Override // defpackage.z72
            public final Object get() {
                return c.e(vp0.this);
            }
        }), new ic2());
    }

    private synchronized void A(String str) {
        this.j = str;
    }

    private synchronized void B(f22 f22Var, f22 f22Var2) {
        if (this.k.size() != 0 && !TextUtils.equals(f22Var.d(), f22Var2.d())) {
            Iterator it = this.k.iterator();
            if (it.hasNext()) {
                he3.a(it.next());
                f22Var2.d();
                throw null;
            }
        }
    }

    public static /* synthetic */ j21 e(vp0 vp0Var) {
        return new j21(vp0Var);
    }

    private gz2 f() {
        iz2 iz2Var = new iz2();
        h(new e(this.d, iz2Var));
        return iz2Var.a();
    }

    private gz2 g() {
        iz2 iz2Var = new iz2();
        h(new f(iz2Var));
        return iz2Var.a();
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
            f22 r0 = r2.r()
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
            f22 r3 = r2.k(r0)     // Catch: com.google.firebase.installations.d -> L1d
            goto L28
        L24:
            f22 r3 = r2.x(r0)     // Catch: com.google.firebase.installations.d -> L1d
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
        f22 s = s();
        if (z) {
            s = s.p();
        }
        z(s);
        this.i.execute(new Runnable() { // from class: gq0
            @Override // java.lang.Runnable
            public final void run() {
                c.this.i(z);
            }
        });
    }

    private f22 k(f22 f22Var) {
        n23 e = this.b.e(l(), f22Var.d(), t(), f22Var.f());
        int i = b.b[e.b().ordinal()];
        if (i == 1) {
            return f22Var.o(e.c(), e.d(), this.d.b());
        }
        if (i == 2) {
            return f22Var.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        A(null);
        return f22Var.r();
    }

    private synchronized String n() {
        return this.j;
    }

    private j21 o() {
        return (j21) this.e.get();
    }

    public static c p() {
        return q(vp0.k());
    }

    public static c q(vp0 vp0Var) {
        x42.b(vp0Var != null, "Null is not a valid value of FirebaseApp.");
        return (c) vp0Var.i(iq0.class);
    }

    /* JADX WARN: Finally extract failed */
    private f22 r() {
        f22 d;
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
    private f22 s() {
        f22 d;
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
    private void u(f22 f22Var) {
        synchronized (m) {
            try {
                com.google.firebase.installations.b a2 = com.google.firebase.installations.b.a(this.a.j(), "generatefid.lock");
                try {
                    this.c.b(f22Var);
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
        x42.g(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        x42.g(t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        x42.g(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        x42.b(i.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        x42.b(i.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String w(f22 f22Var) {
        if ((!this.a.l().equals("CHIME_ANDROID_SDK") && !this.a.t()) || !f22Var.m()) {
            return this.f.a();
        }
        String f = o().f();
        return TextUtils.isEmpty(f) ? this.f.a() : f;
    }

    private f22 x(f22 f22Var) {
        s51 d = this.b.d(l(), f22Var.d(), t(), m(), (f22Var.d() == null || f22Var.d().length() != 11) ? null : o().i());
        int i = b.a[d.e().ordinal()];
        if (i == 1) {
            return f22Var.s(d.c(), d.d(), this.d.b(), d.b().c(), d.b().d());
        }
        if (i == 2) {
            return f22Var.q("BAD CONFIG");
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

    private void z(f22 f22Var) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).a(f22Var)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.iq0
    public gz2 a(final boolean z) {
        v();
        gz2 f = f();
        this.h.execute(new Runnable() { // from class: hq0
            @Override // java.lang.Runnable
            public final void run() {
                c.this.j(z);
            }
        });
        return f;
    }

    @Override // defpackage.iq0
    public gz2 getId() {
        v();
        String n2 = n();
        if (n2 != null) {
            return pz2.e(n2);
        }
        gz2 g = g();
        this.h.execute(new Runnable() { // from class: fq0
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

    c(ExecutorService executorService, Executor executor, vp0 vp0Var, dq0 dq0Var, e22 e22Var, i iVar, sa1 sa1Var, ic2 ic2Var) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = vp0Var;
        this.b = dq0Var;
        this.c = e22Var;
        this.d = iVar;
        this.e = sa1Var;
        this.f = ic2Var;
        this.h = executorService;
        this.i = executor;
    }
}
