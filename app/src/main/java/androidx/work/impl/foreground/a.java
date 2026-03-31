package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import defpackage.aj3;
import defpackage.dt0;
import defpackage.ge1;
import defpackage.hi3;
import defpackage.hk3;
import defpackage.kz2;
import defpackage.my1;
import defpackage.p71;
import defpackage.qm0;
import defpackage.rg3;
import defpackage.sg3;
import defpackage.uh3;
import defpackage.z60;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a implements my1, qm0 {
    static final String w = ge1.i("SystemFgDispatcher");
    private Context m;
    private hi3 n;
    private final kz2 o;
    final Object p = new Object();
    uh3 q;
    final Map r;
    final Map s;
    final Map t;
    final rg3 u;
    private b v;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    class RunnableC0057a implements Runnable {
        final /* synthetic */ String m;

        RunnableC0057a(String str) {
            this.m = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            aj3 g = a.this.n.o().g(this.m);
            if (g == null || !g.m()) {
                return;
            }
            synchronized (a.this.p) {
                a.this.s.put(hk3.a(g), g);
                a aVar = a.this;
                a.this.t.put(hk3.a(g), sg3.c(aVar.u, g, aVar.o.a(), a.this));
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    interface b {
        void a(int i);

        void c(int i, int i2, Notification notification);

        void d(int i, Notification notification);

        void e(int i);
    }

    a(Context context) {
        this.m = context;
        hi3 m = hi3.m(context);
        this.n = m;
        this.o = m.s();
        this.q = null;
        this.r = new LinkedHashMap();
        this.t = new HashMap();
        this.s = new HashMap();
        this.u = new rg3(this.n.q());
        this.n.o().e(this);
    }

    public static Intent e(Context context, uh3 uh3Var, dt0 dt0Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", dt0Var.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", dt0Var.a());
        intent.putExtra("KEY_NOTIFICATION", dt0Var.b());
        intent.putExtra("KEY_WORKSPEC_ID", uh3Var.b());
        intent.putExtra("KEY_GENERATION", uh3Var.a());
        return intent;
    }

    public static Intent f(Context context, uh3 uh3Var, dt0 dt0Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", uh3Var.b());
        intent.putExtra("KEY_GENERATION", uh3Var.a());
        intent.putExtra("KEY_NOTIFICATION_ID", dt0Var.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", dt0Var.a());
        intent.putExtra("KEY_NOTIFICATION", dt0Var.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        ge1.e().f(w, "Stopping foreground work for " + intent);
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
        uh3 uh3Var = new uh3(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        ge1.e().a(w, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        dt0 dt0Var = new dt0(intExtra, notification, intExtra2);
        this.r.put(uh3Var, dt0Var);
        dt0 dt0Var2 = (dt0) this.r.get(this.q);
        if (dt0Var2 == null) {
            this.q = uh3Var;
        } else {
            this.v.d(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = this.r.entrySet().iterator();
                while (it.hasNext()) {
                    i |= ((dt0) ((Map.Entry) it.next()).getValue()).a();
                }
                dt0Var = new dt0(dt0Var2.c(), dt0Var2.b(), i);
            } else {
                dt0Var = dt0Var2;
            }
        }
        this.v.c(dt0Var.c(), dt0Var.a(), dt0Var.b());
    }

    private void j(Intent intent) {
        ge1.e().f(w, "Started foreground service " + intent);
        this.o.d(new RunnableC0057a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // defpackage.my1
    public void a(aj3 aj3Var, z60 z60Var) {
        if (z60Var instanceof z60.b) {
            String str = aj3Var.a;
            ge1.e().a(w, "Constraints unmet for WorkSpec " + str);
            this.n.w(hk3.a(aj3Var), ((z60.b) z60Var).a());
        }
    }

    @Override // defpackage.qm0
    public void b(uh3 uh3Var, boolean z) {
        Map.Entry entry;
        synchronized (this.p) {
            try {
                p71 p71Var = ((aj3) this.s.remove(uh3Var)) != null ? (p71) this.t.remove(uh3Var) : null;
                if (p71Var != null) {
                    p71Var.e(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        dt0 dt0Var = (dt0) this.r.remove(uh3Var);
        if (uh3Var.equals(this.q)) {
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
                this.q = (uh3) entry.getKey();
                if (this.v != null) {
                    dt0 dt0Var2 = (dt0) entry.getValue();
                    this.v.c(dt0Var2.c(), dt0Var2.a(), dt0Var2.b());
                    this.v.e(dt0Var2.c());
                }
            } else {
                this.q = null;
            }
        }
        b bVar = this.v;
        if (dt0Var == null || bVar == null) {
            return;
        }
        ge1.e().a(w, "Removing Notification (id: " + dt0Var.c() + ", workSpecId: " + uh3Var + ", notificationType: " + dt0Var.a());
        bVar.e(dt0Var.c());
    }

    void k(Intent intent, int i) {
        ge1.e().f(w, "Stopping foreground service");
        b bVar = this.v;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    void l() {
        this.v = null;
        synchronized (this.p) {
            try {
                Iterator it = this.t.values().iterator();
                while (it.hasNext()) {
                    ((p71) it.next()).e(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.n.o().m(this);
    }

    void m(Intent intent, int i) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent, i);
        }
    }

    void n(int i, int i2) {
        ge1.e().f(w, "Foreground service timed out, FGS type: " + i2);
        for (Map.Entry entry : this.r.entrySet()) {
            if (((dt0) entry.getValue()).a() == i2) {
                this.n.w((uh3) entry.getKey(), -128);
            }
        }
        b bVar = this.v;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    void o(b bVar) {
        if (this.v != null) {
            ge1.e().c(w, "A callback already exists.");
        } else {
            this.v = bVar;
        }
    }
}
