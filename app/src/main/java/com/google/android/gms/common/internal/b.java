package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import defpackage.gx0;
import defpackage.kw1;
import defpackage.uu3;
import defpackage.y52;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class b {
    private boolean A;
    private volatile zzk B;
    protected AtomicInteger C;
    private int a;
    private long b;
    private long c;
    private int d;
    private long e;
    private volatile String f;
    b0 g;
    private final Context h;
    private final Looper i;
    private final com.google.android.gms.common.internal.d j;
    private final com.google.android.gms.common.b k;
    final Handler l;
    private final Object m;
    private final Object n;
    private gx0 o;
    protected c p;
    private IInterface q;
    private final ArrayList r;
    private s s;
    private int t;
    private final a u;
    private final InterfaceC0070b v;
    private final int w;
    private final String x;
    private volatile String y;
    private ConnectionResult z;
    private static final Feature[] E = new Feature[0];
    public static final String[] D = {"service_esmobile", "service_googleme"};

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void e(int i);

        void h(Bundle bundle);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: com.google.android.gms.common.internal.b$b, reason: collision with other inner class name */
    public interface InterfaceC0070b {
        void g(ConnectionResult connectionResult);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {
        void a(ConnectionResult connectionResult);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    protected class d implements c {
        public d() {
        }

        @Override // com.google.android.gms.common.internal.b.c
        public final void a(ConnectionResult connectionResult) {
            if (connectionResult.i0()) {
                b bVar = b.this;
                bVar.b(null, bVar.B());
            } else if (b.this.v != null) {
                b.this.v.g(connectionResult);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected b(android.content.Context r10, android.os.Looper r11, int r12, com.google.android.gms.common.internal.b.a r13, com.google.android.gms.common.internal.b.InterfaceC0070b r14, java.lang.String r15) {
        /*
            r9 = this;
            com.google.android.gms.common.internal.d r3 = com.google.android.gms.common.internal.d.a(r10)
            com.google.android.gms.common.b r4 = com.google.android.gms.common.b.f()
            defpackage.kw1.l(r13)
            defpackage.kw1.l(r14)
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.b.<init>(android.content.Context, android.os.Looper, int, com.google.android.gms.common.internal.b$a, com.google.android.gms.common.internal.b$b, java.lang.String):void");
    }

    static /* bridge */ /* synthetic */ void b0(b bVar, zzk zzkVar) {
        bVar.B = zzkVar;
        if (bVar.R()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar.p;
            y52.b().c(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.j0());
        }
    }

    static /* bridge */ /* synthetic */ void c0(b bVar, int i) {
        int i2;
        int i3;
        synchronized (bVar.m) {
            i2 = bVar.t;
        }
        if (i2 == 3) {
            bVar.A = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = bVar.l;
        handler.sendMessage(handler.obtainMessage(i3, bVar.C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean f0(b bVar, int i, int i2, IInterface iInterface) {
        synchronized (bVar.m) {
            try {
                if (bVar.t != i) {
                    return false;
                }
                bVar.h0(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean g0(b bVar) {
        if (bVar.A || TextUtils.isEmpty(bVar.D()) || TextUtils.isEmpty(bVar.A())) {
            return false;
        }
        try {
            Class.forName(bVar.D());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0(int i, IInterface iInterface) {
        b0 b0Var;
        kw1.a((i == 4) == (iInterface != null));
        synchronized (this.m) {
            try {
                this.t = i;
                this.q = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    s sVar = this.s;
                    if (sVar != null) {
                        com.google.android.gms.common.internal.d dVar = this.j;
                        String b = this.g.b();
                        kw1.l(b);
                        dVar.e(b, this.g.a(), 4225, sVar, W(), this.g.c());
                        this.s = null;
                    }
                } else if (i == 2 || i == 3) {
                    s sVar2 = this.s;
                    if (sVar2 != null && (b0Var = this.g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + b0Var.b() + " on " + b0Var.a());
                        com.google.android.gms.common.internal.d dVar2 = this.j;
                        String b2 = this.g.b();
                        kw1.l(b2);
                        dVar2.e(b2, this.g.a(), 4225, sVar2, W(), this.g.c());
                        this.C.incrementAndGet();
                    }
                    s sVar3 = new s(this, this.C.get());
                    this.s = sVar3;
                    b0 b0Var2 = (this.t != 3 || A() == null) ? new b0(F(), E(), false, 4225, H()) : new b0(x().getPackageName(), A(), true, 4225, false);
                    this.g = b0Var2;
                    if (b0Var2.c() && k() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.g.b())));
                    }
                    com.google.android.gms.common.internal.d dVar3 = this.j;
                    String b3 = this.g.b();
                    kw1.l(b3);
                    ConnectionResult c2 = dVar3.c(new uu3(b3, this.g.a(), 4225, this.g.c()), sVar3, W(), v());
                    if (!c2.i0()) {
                        Log.w("GmsClient", "unable to connect to service: " + this.g.b() + " on " + this.g.a());
                        int c0 = c2.c0() == -1 ? 16 : c2.c0();
                        if (c2.g0() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c2.g0());
                        }
                        d0(c0, bundle, this.C.get());
                    }
                } else if (i == 4) {
                    kw1.l(iInterface);
                    J(iInterface);
                }
            } finally {
            }
        }
    }

    protected String A() {
        return null;
    }

    protected Set B() {
        return Collections.EMPTY_SET;
    }

    public final IInterface C() {
        IInterface iInterface;
        synchronized (this.m) {
            try {
                if (this.t == 5) {
                    throw new DeadObjectException();
                }
                q();
                iInterface = this.q;
                kw1.m(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected abstract String D();

    protected abstract String E();

    protected String F() {
        return "com.google.android.gms";
    }

    public ConnectionTelemetryConfiguration G() {
        zzk zzkVar = this.B;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.p;
    }

    protected boolean H() {
        return k() >= 211700000;
    }

    public boolean I() {
        return this.B != null;
    }

    protected void J(IInterface iInterface) {
        this.c = System.currentTimeMillis();
    }

    protected void K(ConnectionResult connectionResult) {
        this.d = connectionResult.c0();
        this.e = System.currentTimeMillis();
    }

    protected void L(int i) {
        this.a = i;
        this.b = System.currentTimeMillis();
    }

    protected void M(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.l.sendMessage(this.l.obtainMessage(1, i2, -1, new t(this, i, iBinder, bundle)));
    }

    public boolean N() {
        return false;
    }

    public void O(String str) {
        this.y = str;
    }

    public void P(int i) {
        this.l.sendMessage(this.l.obtainMessage(6, this.C.get(), i));
    }

    protected void Q(c cVar, int i, PendingIntent pendingIntent) {
        kw1.m(cVar, "Connection progress callbacks cannot be null.");
        this.p = cVar;
        this.l.sendMessage(this.l.obtainMessage(3, this.C.get(), i, pendingIntent));
    }

    public boolean R() {
        return false;
    }

    protected final String W() {
        String str = this.x;
        return str == null ? this.h.getClass().getName() : str;
    }

    public void b(com.google.android.gms.common.internal.e eVar, Set set) {
        Bundle z = z();
        String str = Build.VERSION.SDK_INT < 31 ? this.y : this.y;
        int i = this.w;
        int i2 = com.google.android.gms.common.b.a;
        Scope[] scopeArr = GetServiceRequest.A;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.B;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i, i2, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.p = this.h.getPackageName();
        getServiceRequest.s = z;
        if (set != null) {
            getServiceRequest.r = (Scope[]) set.toArray(new Scope[0]);
        }
        if (n()) {
            Account t = t();
            if (t == null) {
                t = new Account("<<default account>>", "com.google");
            }
            getServiceRequest.t = t;
            if (eVar != null) {
                getServiceRequest.q = eVar.asBinder();
            }
        } else if (N()) {
            getServiceRequest.t = t();
        }
        getServiceRequest.u = E;
        getServiceRequest.v = u();
        if (R()) {
            getServiceRequest.y = true;
        }
        try {
            synchronized (this.n) {
                try {
                    gx0 gx0Var = this.o;
                    if (gx0Var != null) {
                        gx0Var.C(new r(this, this.C.get()), getServiceRequest);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            P(3);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            M(8, null, null, this.C.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            M(8, null, null, this.C.get());
        }
    }

    public void d(String str) {
        this.f = str;
        disconnect();
    }

    protected final void d0(int i, Bundle bundle, int i2) {
        this.l.sendMessage(this.l.obtainMessage(7, i2, -1, new u(this, i, bundle)));
    }

    public void disconnect() {
        this.C.incrementAndGet();
        synchronized (this.r) {
            try {
                int size = this.r.size();
                for (int i = 0; i < size; i++) {
                    ((q) this.r.get(i)).d();
                }
                this.r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.n) {
            this.o = null;
        }
        h0(1, null);
    }

    public boolean e() {
        boolean z;
        synchronized (this.m) {
            int i = this.t;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public String f() {
        b0 b0Var;
        if (!i() || (b0Var = this.g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return b0Var.a();
    }

    public void g(c cVar) {
        kw1.m(cVar, "Connection progress callbacks cannot be null.");
        this.p = cVar;
        h0(2, null);
    }

    public void h(e eVar) {
        eVar.a();
    }

    public boolean i() {
        boolean z;
        synchronized (this.m) {
            z = this.t == 4;
        }
        return z;
    }

    public boolean j() {
        return true;
    }

    public abstract int k();

    public final Feature[] l() {
        zzk zzkVar = this.B;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.n;
    }

    public String m() {
        return this.f;
    }

    public boolean n() {
        return false;
    }

    public void p() {
        int h = this.k.h(this.h, k());
        if (h == 0) {
            g(new d());
        } else {
            h0(1, null);
            Q(new d(), h, null);
        }
    }

    protected final void q() {
        if (!i()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract IInterface r(IBinder iBinder);

    protected boolean s() {
        return false;
    }

    public Account t() {
        return null;
    }

    public Feature[] u() {
        return E;
    }

    protected Executor v() {
        return null;
    }

    public Bundle w() {
        return null;
    }

    public final Context x() {
        return this.h;
    }

    public int y() {
        return this.w;
    }

    protected Bundle z() {
        return new Bundle();
    }

    protected b(Context context, Looper looper, com.google.android.gms.common.internal.d dVar, com.google.android.gms.common.b bVar, int i, a aVar, InterfaceC0070b interfaceC0070b, String str) {
        this.f = null;
        this.m = new Object();
        this.n = new Object();
        this.r = new ArrayList();
        this.t = 1;
        this.z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        kw1.m(context, "Context must not be null");
        this.h = context;
        kw1.m(looper, "Looper must not be null");
        this.i = looper;
        kw1.m(dVar, "Supervisor must not be null");
        this.j = dVar;
        kw1.m(bVar, "API availability must not be null");
        this.k = bVar;
        this.l = new p(this, looper);
        this.w = i;
        this.u = aVar;
        this.v = interfaceC0070b;
        this.x = str;
    }
}
