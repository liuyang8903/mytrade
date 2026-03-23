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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class vt0 implements Handler.Callback {
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status q = new Status(4, "The user must be signed in to make this API call.");
    private static final Object r = new Object();
    private static vt0 s;
    private TelemetryData c;
    private pn2 d;
    private final Context e;
    private final a f;
    private final e83 g;
    private final Handler n;
    private volatile boolean o;
    private long a = 10000;
    private boolean b = false;
    private final AtomicInteger h = new AtomicInteger(1);
    private final AtomicInteger i = new AtomicInteger(0);
    private final Map j = new ConcurrentHashMap(5, 0.75f, 1);
    private b63 k = null;
    private final Set l = new e8();
    private final Set m = new e8();

    private vt0(Context context, Looper looper, a aVar) {
        this.o = true;
        this.e = context;
        x83 x83Var = new x83(looper, this);
        this.n = x83Var;
        this.f = aVar;
        this.g = new e83(aVar);
        if (ad0.a(context)) {
            this.o = false;
        }
        x83Var.sendMessage(x83Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (r) {
            try {
                vt0 vt0Var = s;
                if (vt0Var != null) {
                    vt0Var.i.incrementAndGet();
                    Handler handler = vt0Var.n;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status g(c6 c6Var, ConnectionResult connectionResult) {
        return new Status(connectionResult, "API: " + c6Var.b() + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult));
    }

    private final n63 h(ot0 ot0Var) {
        Map map = this.j;
        c6 g = ot0Var.g();
        n63 n63Var = (n63) map.get(g);
        if (n63Var == null) {
            n63Var = new n63(this, ot0Var);
            this.j.put(g, n63Var);
        }
        if (n63Var.a()) {
            this.m.add(g);
        }
        n63Var.E();
        return n63Var;
    }

    private final pn2 i() {
        if (this.d == null) {
            this.d = on2.a(this.e);
        }
        return this.d;
    }

    private final void j() {
        TelemetryData telemetryData = this.c;
        if (telemetryData != null) {
            if (telemetryData.c0() > 0 || e()) {
                i().a(telemetryData);
            }
            this.c = null;
        }
    }

    private final void k(dn2 dn2Var, int i, ot0 ot0Var) {
        a73 b;
        if (i == 0 || (b = a73.b(this, i, ot0Var.g())) == null) {
            return;
        }
        bn2 a = dn2Var.a();
        final Handler handler = this.n;
        handler.getClass();
        a.c(new Executor() { // from class: h63
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, b);
    }

    public static vt0 u(Context context) {
        vt0 vt0Var;
        synchronized (r) {
            try {
                if (s == null) {
                    s = new vt0(context.getApplicationContext(), d.b().getLooper(), a.m());
                }
                vt0Var = s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vt0Var;
    }

    public final void A(ot0 ot0Var, int i, com.google.android.gms.common.api.internal.a aVar) {
        this.n.sendMessage(this.n.obtainMessage(4, new c73(new p73(i, aVar), this.i.get(), ot0Var)));
    }

    public final void B(ot0 ot0Var, int i, cn2 cn2Var, dn2 dn2Var, fi2 fi2Var) {
        k(dn2Var, cn2Var.d(), ot0Var);
        this.n.sendMessage(this.n.obtainMessage(4, new c73(new x73(i, cn2Var, dn2Var, fi2Var), this.i.get(), ot0Var)));
    }

    final void C(MethodInvocation methodInvocation, int i, long j, int i2) {
        this.n.sendMessage(this.n.obtainMessage(18, new b73(methodInvocation, i, j, i2)));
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

    public final void F(ot0 ot0Var) {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(7, ot0Var));
    }

    public final void b(b63 b63Var) {
        synchronized (r) {
            try {
                if (this.k != b63Var) {
                    this.k = b63Var;
                    this.l.clear();
                }
                this.l.addAll(b63Var.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void c(b63 b63Var) {
        synchronized (r) {
            try {
                if (this.k == b63Var) {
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
        RootTelemetryConfiguration a = y52.b().a();
        if (a != null && !a.g0()) {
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
        c6 c6Var;
        c6 c6Var2;
        c6 c6Var3;
        c6 c6Var4;
        c6 c6Var5;
        int i = message.what;
        n63 n63Var = null;
        switch (i) {
            case 1:
                this.a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.n.removeMessages(12);
                for (c6 c6Var6 : this.j.keySet()) {
                    Handler handler = this.n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c6Var6), this.a);
                }
                return true;
            case 2:
                g03.a(message.obj);
                throw null;
            case 3:
                for (n63 n63Var2 : this.j.values()) {
                    n63Var2.D();
                    n63Var2.E();
                }
                return true;
            case 4:
            case 8:
            case 13:
                c73 c73Var = (c73) message.obj;
                n63 n63Var3 = (n63) this.j.get(c73Var.c.g());
                if (n63Var3 == null) {
                    n63Var3 = h(c73Var.c);
                }
                if (!n63Var3.a() || this.i.get() == c73Var.b) {
                    n63Var3.F(c73Var.a);
                } else {
                    c73Var.a.a(p);
                    n63Var3.K();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                Iterator it = this.j.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        n63 n63Var4 = (n63) it.next();
                        if (n63Var4.s() == i2) {
                            n63Var = n63Var4;
                        }
                    }
                }
                if (n63Var == null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                } else if (connectionResult.c0() == 13) {
                    n63Var.f(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f.e(connectionResult.c0()) + ": " + connectionResult.d0()));
                } else {
                    c6Var = n63Var.g;
                    n63Var.f(g(c6Var, connectionResult));
                }
                return true;
            case 6:
                if (this.e.getApplicationContext() instanceof Application) {
                    mb.e((Application) this.e.getApplicationContext());
                    mb.d().c(new i63(this));
                    if (!mb.d().g(true)) {
                        this.a = 300000L;
                    }
                }
                return true;
            case 7:
                h((ot0) message.obj);
                return true;
            case 9:
                if (this.j.containsKey(message.obj)) {
                    ((n63) this.j.get(message.obj)).J();
                }
                return true;
            case 10:
                Iterator it2 = this.m.iterator();
                while (it2.hasNext()) {
                    n63 n63Var5 = (n63) this.j.remove((c6) it2.next());
                    if (n63Var5 != null) {
                        n63Var5.K();
                    }
                }
                this.m.clear();
                return true;
            case 11:
                if (this.j.containsKey(message.obj)) {
                    ((n63) this.j.get(message.obj)).L();
                }
                return true;
            case 12:
                if (this.j.containsKey(message.obj)) {
                    ((n63) this.j.get(message.obj)).b();
                }
                return true;
            case 14:
                g03.a(message.obj);
                throw null;
            case 15:
                p63 p63Var = (p63) message.obj;
                Map map = this.j;
                c6Var2 = p63Var.a;
                if (map.containsKey(c6Var2)) {
                    Map map2 = this.j;
                    c6Var3 = p63Var.a;
                    n63.B((n63) map2.get(c6Var3), p63Var);
                }
                return true;
            case 16:
                p63 p63Var2 = (p63) message.obj;
                Map map3 = this.j;
                c6Var4 = p63Var2.a;
                if (map3.containsKey(c6Var4)) {
                    Map map4 = this.j;
                    c6Var5 = p63Var2.a;
                    n63.C((n63) map4.get(c6Var5), p63Var2);
                }
                return true;
            case 17:
                j();
                return true;
            case 18:
                b73 b73Var = (b73) message.obj;
                if (b73Var.c == 0) {
                    i().a(new TelemetryData(b73Var.b, Arrays.asList(b73Var.a)));
                } else {
                    TelemetryData telemetryData = this.c;
                    if (telemetryData != null) {
                        List d0 = telemetryData.d0();
                        if (telemetryData.c0() != b73Var.b || (d0 != null && d0.size() >= b73Var.d)) {
                            this.n.removeMessages(17);
                            j();
                        } else {
                            this.c.g0(b73Var.a);
                        }
                    }
                    if (this.c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(b73Var.a);
                        this.c = new TelemetryData(b73Var.b, arrayList);
                        Handler handler2 = this.n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), b73Var.c);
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

    final n63 t(c6 c6Var) {
        return (n63) this.j.get(c6Var);
    }
}
