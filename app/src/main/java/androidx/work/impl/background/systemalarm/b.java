package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.e;
import defpackage.a43;
import defpackage.ck0;
import defpackage.e91;
import defpackage.gh2;
import defpackage.ih2;
import defpackage.s00;
import defpackage.x23;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class b implements ck0 {
    private static final String r = e91.i("CommandHandler");
    private final Context m;
    private final Map n = new HashMap();
    private final Object o = new Object();
    private final s00 p;
    private final ih2 q;

    b(Context context, s00 s00Var, ih2 ih2Var) {
        this.m = context;
        this.p = s00Var;
        this.q = ih2Var;
    }

    static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent c(Context context, x23 x23Var) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return s(intent, x23Var);
    }

    static Intent d(Context context, x23 x23Var, boolean z) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        return s(intent, x23Var);
    }

    static Intent e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_RESCHEDULE");
        return intent;
    }

    static Intent f(Context context, x23 x23Var) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return s(intent, x23Var);
    }

    static Intent g(Context context, x23 x23Var) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return s(intent, x23Var);
    }

    static Intent h(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    private void i(Intent intent, int i, e eVar) {
        e91.e().a(r, "Handling constraints changed " + intent);
        new c(this.m, this.p, i, eVar).a();
    }

    private void j(Intent intent, int i, e eVar) {
        synchronized (this.o) {
            try {
                x23 r2 = r(intent);
                e91 e = e91.e();
                String str = r;
                e.a(str, "Handing delay met for " + r2);
                if (this.n.containsKey(r2)) {
                    e91.e().a(str, "WorkSpec " + r2 + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    d dVar = new d(this.m, i, eVar, this.q.b(r2));
                    this.n.put(r2, dVar);
                    dVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k(Intent intent, int i) {
        x23 r2 = r(intent);
        boolean z = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        e91.e().a(r, "Handling onExecutionCompleted " + intent + ", " + i);
        b(r2, z);
    }

    private void l(Intent intent, int i, e eVar) {
        e91.e().a(r, "Handling reschedule " + intent + ", " + i);
        eVar.g().u();
    }

    private void m(Intent intent, int i, e eVar) {
        x23 r2 = r(intent);
        e91 e = e91.e();
        String str = r;
        e.a(str, "Handling schedule work for " + r2);
        WorkDatabase r3 = eVar.g().r();
        r3.e();
        try {
            a43 r4 = r3.K().r(r2.b());
            if (r4 == null) {
                e91.e().k(str, "Skipping scheduling " + r2 + " because it's no longer in the DB");
                return;
            }
            if (r4.b.b()) {
                e91.e().k(str, "Skipping scheduling " + r2 + "because it is finished.");
                return;
            }
            long c = r4.c();
            if (r4.l()) {
                e91.e().a(str, "Opportunistically setting an alarm for " + r2 + "at " + c);
                a.c(this.m, r3, r2, c);
                eVar.f().b().execute(new e.b(eVar, a(this.m), i));
            } else {
                e91.e().a(str, "Setting up Alarms for " + r2 + "at " + c);
                a.c(this.m, r3, r2, c);
            }
            r3.D();
        } finally {
            r3.i();
        }
    }

    private void n(Intent intent, e eVar) {
        List<gh2> remove;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i = extras.getInt("KEY_WORKSPEC_GENERATION");
            remove = new ArrayList(1);
            gh2 c = this.q.c(new x23(string, i));
            if (c != null) {
                remove.add(c);
            }
        } else {
            remove = this.q.remove(string);
        }
        for (gh2 gh2Var : remove) {
            e91.e().a(r, "Handing stopWork work for " + string);
            eVar.i().b(gh2Var);
            a.a(this.m, eVar.g().r(), gh2Var.a());
            eVar.b(gh2Var.a(), false);
        }
    }

    private static boolean o(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    static x23 r(Intent intent) {
        return new x23(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    private static Intent s(Intent intent, x23 x23Var) {
        intent.putExtra("KEY_WORKSPEC_ID", x23Var.b());
        intent.putExtra("KEY_WORKSPEC_GENERATION", x23Var.a());
        return intent;
    }

    @Override // defpackage.ck0
    public void b(x23 x23Var, boolean z) {
        synchronized (this.o) {
            try {
                d dVar = (d) this.n.remove(x23Var);
                this.q.c(x23Var);
                if (dVar != null) {
                    dVar.g(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        boolean z;
        synchronized (this.o) {
            z = !this.n.isEmpty();
        }
        return z;
    }

    void q(Intent intent, int i, e eVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            i(intent, i, eVar);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            l(intent, i, eVar);
            return;
        }
        if (!o(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            e91.e().c(r, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m(intent, i, eVar);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            j(intent, i, eVar);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            n(intent, eVar);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            k(intent, i);
            return;
        }
        e91.e().k(r, "Ignoring intent " + intent);
    }
}
