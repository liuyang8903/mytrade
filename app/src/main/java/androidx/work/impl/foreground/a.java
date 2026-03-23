package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import defpackage.a43;
import defpackage.ck0;
import defpackage.e91;
import defpackage.g43;
import defpackage.gp0;
import defpackage.hn2;
import defpackage.l23;
import defpackage.l33;
import defpackage.lq1;
import defpackage.m23;
import defpackage.s50;
import defpackage.t21;
import defpackage.x23;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class a implements lq1, ck0 {
    static final String w = e91.i("SystemFgDispatcher");
    private Context m;
    private l33 n;
    private final hn2 o;
    final Object p = new Object();
    x23 q;
    final Map r;
    final Map s;
    final Map t;
    final l23 u;
    private b v;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    class RunnableC0058a implements Runnable {
        final /* synthetic */ String m;

        RunnableC0058a(String str) {
            this.m = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a43 g = a.this.n.o().g(this.m);
            if (g == null || !g.l()) {
                return;
            }
            synchronized (a.this.p) {
                a.this.s.put(g43.a(g), g);
                a aVar = a.this;
                a.this.t.put(g43.a(g), m23.c(aVar.u, g, aVar.o.a(), a.this));
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface b {
        void c(int i, int i2, Notification notification);

        void d(int i, Notification notification);

        void e(int i);

        void stop();
    }

    a(Context context) {
        this.m = context;
        l33 m = l33.m(context);
        this.n = m;
        this.o = m.s();
        this.q = null;
        this.r = new LinkedHashMap();
        this.t = new HashMap();
        this.s = new HashMap();
        this.u = new l23(this.n.q());
        this.n.o().e(this);
    }

    public static Intent e(Context context, x23 x23Var, gp0 gp0Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", gp0Var.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", gp0Var.a());
        intent.putExtra("KEY_NOTIFICATION", gp0Var.b());
        intent.putExtra("KEY_WORKSPEC_ID", x23Var.b());
        intent.putExtra("KEY_GENERATION", x23Var.a());
        return intent;
    }

    public static Intent f(Context context, x23 x23Var, gp0 gp0Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", x23Var.b());
        intent.putExtra("KEY_GENERATION", x23Var.a());
        intent.putExtra("KEY_NOTIFICATION_ID", gp0Var.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", gp0Var.a());
        intent.putExtra("KEY_NOTIFICATION", gp0Var.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        e91.e().f(w, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.n.i(UUID.fromString(stringExtra));
    }

    private void i(Intent intent) {
        if (this.v == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        x23 x23Var = new x23(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        e91.e().a(w, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        gp0 gp0Var = new gp0(intExtra, notification, intExtra2);
        this.r.put(x23Var, gp0Var);
        gp0 gp0Var2 = (gp0) this.r.get(this.q);
        if (gp0Var2 == null) {
            this.q = x23Var;
        } else {
            this.v.d(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = this.r.entrySet().iterator();
                while (it.hasNext()) {
                    i |= ((gp0) ((Map.Entry) it.next()).getValue()).a();
                }
                gp0Var = new gp0(gp0Var2.c(), gp0Var2.b(), i);
            } else {
                gp0Var = gp0Var2;
            }
        }
        this.v.c(gp0Var.c(), gp0Var.a(), gp0Var.b());
    }

    private void j(Intent intent) {
        e91.e().f(w, "Started foreground service " + intent);
        this.o.d(new RunnableC0058a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // defpackage.lq1
    public void a(a43 a43Var, s50 s50Var) {
        if (s50Var instanceof s50.b) {
            String str = a43Var.a;
            e91.e().a(w, "Constraints unmet for WorkSpec " + str);
            this.n.w(g43.a(a43Var), ((s50.b) s50Var).a());
        }
    }

    @Override // defpackage.ck0
    public void b(x23 x23Var, boolean z) {
        Map.Entry entry;
        synchronized (this.p) {
            try {
                t21 t21Var = ((a43) this.s.remove(x23Var)) != null ? (t21) this.t.remove(x23Var) : null;
                if (t21Var != null) {
                    t21Var.c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        gp0 gp0Var = (gp0) this.r.remove(x23Var);
        if (x23Var.equals(this.q)) {
            if (this.r.size() > 0) {
                Iterator it = this.r.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.q = (x23) entry.getKey();
                if (this.v != null) {
                    gp0 gp0Var2 = (gp0) entry.getValue();
                    this.v.c(gp0Var2.c(), gp0Var2.a(), gp0Var2.b());
                    this.v.e(gp0Var2.c());
                }
            } else {
                this.q = null;
            }
        }
        b bVar = this.v;
        if (gp0Var == null || bVar == null) {
            return;
        }
        e91.e().a(w, "Removing Notification (id: " + gp0Var.c() + ", workSpecId: " + x23Var + ", notificationType: " + gp0Var.a());
        bVar.e(gp0Var.c());
    }

    void k(Intent intent) {
        e91.e().f(w, "Stopping foreground service");
        b bVar = this.v;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void l() {
        this.v = null;
        synchronized (this.p) {
            try {
                Iterator it = this.t.values().iterator();
                while (it.hasNext()) {
                    ((t21) it.next()).c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.n.o().m(this);
    }

    void m(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent);
        }
    }

    void n(int i, int i2) {
        e91.e().f(w, "Foreground service timed out, FGS type: " + i2);
        for (Map.Entry entry : this.r.entrySet()) {
            if (((gp0) entry.getValue()).a() == i2) {
                this.n.w((x23) entry.getKey(), -128);
            }
        }
        b bVar = this.v;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void o(b bVar) {
        if (this.v != null) {
            e91.e().c(w, "A callback already exists.");
        } else {
            this.v = bVar;
        }
    }
}
