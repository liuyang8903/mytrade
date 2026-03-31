package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zx0 implements Handler.Callback {
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status q = new Status(4, "The user must be signed in to make this API call.");
    private static final Object r = new Object();
    private static zx0 s;
    private TelemetryData c;
    private sz2 d;
    private final Context e;
    private final a f;
    private final io3 g;
    private final Handler n;
    private volatile boolean o;
    private long a = 10000;
    private boolean b = false;
    private final AtomicInteger h = new AtomicInteger(1);
    private final AtomicInteger i = new AtomicInteger(0);
    private final Map j = new ConcurrentHashMap(5, 0.75f, 1);
    private fm3 k = null;
    private final Set l = new b8();
    private final Set m = new b8();

    private zx0(Context context, Looper looper, a aVar) {
        this.o = true;
        this.e = context;
        bp3 bp3Var = new bp3(looper, this);
        this.n = bp3Var;
        this.f = aVar;
        this.g = new io3(aVar);
        if (cf0.a(context)) {
            this.o = false;
        }
        bp3Var.sendMessage(bp3Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (r) {
            try {
                zx0 zx0Var = s;
                if (zx0Var != null) {
                    zx0Var.i.incrementAndGet();
                    Handler handler = zx0Var.n;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status g(d6 d6Var, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + d6Var.b() + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    private final rm3 h(sx0 sx0Var) {
        Map map = this.j;
        d6 g = sx0Var.g();
        rm3 rm3Var = (rm3) map.get(g);
        if (rm3Var == null) {
            rm3Var = new rm3(this, sx0Var);
            this.j.put(g, rm3Var);
        }
        if (rm3Var.a()) {
            this.m.add(g);
        }
        rm3Var.E();
        return rm3Var;
    }

    private final sz2 i() {
        if (this.d == null) {
            this.d = rz2.a(this.e);
        }
        return this.d;
    }

    private final void j() {
        TelemetryData telemetryData = this.c;
        if (telemetryData != null) {
            if (telemetryData.m0() > 0 || e()) {
                i().a(telemetryData);
            }
            this.c = null;
        }
    }

    private final void k(iz2 iz2Var, int i, sx0 sx0Var) {
        en3 b;
        if (i == 0 || (b = en3.b(this, i, sx0Var.g())) == null) {
            return;
        }
        gz2 a = iz2Var.a();
        final Handler handler = this.n;
        handler.getClass();
        a.c(new Executor() { // from class: lm3
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, b);
    }

    public static zx0 u(Context context) {
        zx0 zx0Var;
        synchronized (r) {
            try {
                if (s == null) {
                    s = new zx0(context.getApplicationContext(), d.b().getLooper(), a.m());
                }
                zx0Var = s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zx0Var;
    }

    public final void A(sx0 sx0Var, int i, com.google.android.gms.common.api.internal.a aVar) {
        this.n.sendMessage(this.n.obtainMessage(4, new gn3(new tn3(i, aVar), this.i.get(), sx0Var)));
    }

    public final void B(sx0 sx0Var, int i, hz2 hz2Var, iz2 iz2Var, wt2 wt2Var) {
        k(iz2Var, hz2Var.d(), sx0Var);
        this.n.sendMessage(this.n.obtainMessage(4, new gn3(new bo3(i, hz2Var, iz2Var, wt2Var), this.i.get(), sx0Var)));
    }

    final void C(MethodInvocation methodInvocation, int i, long j, int i2) {
        this.n.sendMessage(this.n.obtainMessage(18, new fn3(methodInvocation, i, j, i2)));
    }

    public final void D(ConnectionResult connectionResult, int i) {
        if (f(connectionResult, i)) {
            return;
        }
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    public final void E() {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void F(sx0 sx0Var) {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(7, sx0Var));
    }

    public final void b(fm3 fm3Var) {
        synchronized (r) {
            try {
                if (this.k != fm3Var) {
                    this.k = fm3Var;
                    this.l.clear();
                }
                this.l.addAll(fm3Var.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void c(fm3 fm3Var) {
        synchronized (r) {
            try {
                if (this.k == fm3Var) {
                    this.k = null;
                    this.l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean e() {
        if (this.b) {
            return false;
        }
        RootTelemetryConfiguration a = zf2.b().a();
        if (a != null && !a.o0()) {
            return false;
        }
        int a2 = this.g.a(this.e, 203400000);
        return a2 == -1 || a2 == 0;
    }

    final boolean f(ConnectionResult connectionResult, int i) {
        return this.f.w(this.e, connectionResult, i);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        d6 d6Var;
        d6 d6Var2;
        d6 d6Var3;
        d6 d6Var4;
        d6 d6Var5;
        int i = message.what;
        rm3 rm3Var = null;
        switch (i) {
            case 1:
                this.a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.n.removeMessages(12);
                for (d6 d6Var6 : this.j.keySet()) {
                    Handler handler = this.n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, d6Var6), this.a);
                }
                return true;
            case 2:
                he3.a(message.obj);
                throw null;
            case 3:
                for (rm3 rm3Var2 : this.j.values()) {
                    rm3Var2.D();
                    rm3Var2.E();
                }
                return true;
            case 4:
            case 8:
            case 13:
                gn3 gn3Var = (gn3) message.obj;
                rm3 rm3Var3 = (rm3) this.j.get(gn3Var.c.g());
                if (rm3Var3 == null) {
                    rm3Var3 = h(gn3Var.c);
                }
                if (!rm3Var3.a() || this.i.get() == gn3Var.b) {
                    rm3Var3.F(gn3Var.a);
                } else {
                    gn3Var.a.a(p);
                    rm3Var3.K();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it = this.j.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        rm3 rm3Var4 = (rm3) it.next();
                        if (rm3Var4.s() == i2) {
                            rm3Var = rm3Var4;
                        }
                    }
                }
                if (rm3Var == null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                } else if (connectionResult.m0() == 13) {
                    rm3Var.f(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f.e(connectionResult.m0()) + ": " + connectionResult.n0()));
                } else {
                    d6Var = rm3Var.g;
                    rm3Var.f(g(d6Var, connectionResult));
                }
                return true;
            case 6:
                if (this.e.getApplicationContext() instanceof Application) {
                    qb.e((Application) this.e.getApplicationContext());
                    qb.d().c(new mm3(this));
                    if (!qb.d().g(true)) {
                        this.a = 300000L;
                    }
                }
                return true;
            case 7:
                h((sx0) message.obj);
                return true;
            case 9:
                if (this.j.containsKey(message.obj)) {
                    ((rm3) this.j.get(message.obj)).J();
                }
                return true;
            case 10:
                Iterator it2 = this.m.iterator();
                while (it2.hasNext()) {
                    rm3 rm3Var5 = (rm3) this.j.remove((d6) it2.next());
                    if (rm3Var5 != null) {
                        rm3Var5.K();
                    }
                }
                this.m.clear();
                return true;
            case 11:
                if (this.j.containsKey(message.obj)) {
                    ((rm3) this.j.get(message.obj)).L();
                }
                return true;
            case 12:
                if (this.j.containsKey(message.obj)) {
                    ((rm3) this.j.get(message.obj)).b();
                }
                return true;
            case 14:
                he3.a(message.obj);
                throw null;
            case 15:
                tm3 tm3Var = (tm3) message.obj;
                Map map = this.j;
                d6Var2 = tm3Var.a;
                if (map.containsKey(d6Var2)) {
                    Map map2 = this.j;
                    d6Var3 = tm3Var.a;
                    rm3.B((rm3) map2.get(d6Var3), tm3Var);
                }
                return true;
            case 16:
                tm3 tm3Var2 = (tm3) message.obj;
                Map map3 = this.j;
                d6Var4 = tm3Var2.a;
                if (map3.containsKey(d6Var4)) {
                    Map map4 = this.j;
                    d6Var5 = tm3Var2.a;
                    rm3.C((rm3) map4.get(d6Var5), tm3Var2);
                }
                return true;
            case 17:
                j();
                return true;
            case 18:
                fn3 fn3Var = (fn3) message.obj;
                if (fn3Var.c == 0) {
                    i().a(new TelemetryData(fn3Var.b, Arrays.asList(fn3Var.a)));
                } else {
                    TelemetryData telemetryData = this.c;
                    if (telemetryData != null) {
                        List n0 = telemetryData.n0();
                        if (telemetryData.m0() != fn3Var.b || (n0 != null && n0.size() >= fn3Var.d)) {
                            this.n.removeMessages(17);
                            j();
                        } else {
                            this.c.o0(fn3Var.a);
                        }
                    }
                    if (this.c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(fn3Var.a);
                        this.c = new TelemetryData(fn3Var.b, arrayList);
                        Handler handler2 = this.n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), fn3Var.c);
                    }
                }
                return true;
            case 19:
                this.b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i);
                return false;
        }
    }

    public final int l() {
        return this.h.getAndIncrement();
    }

    final rm3 t(d6 d6Var) {
        return (rm3) this.j.get(d6Var);
    }
}
