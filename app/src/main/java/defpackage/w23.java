package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.a;
import java.util.UUID;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class w23 implements ip0 {
    private static final String d = e91.i("WMFgUpdater");
    private final hn2 a;
    final hp0 b;
    final b43 c;

    public w23(WorkDatabase workDatabase, hp0 hp0Var, hn2 hn2Var) {
        this.b = hp0Var;
        this.a = hn2Var;
        this.c = workDatabase.K();
    }

    public static /* synthetic */ Void b(w23 w23Var, UUID uuid, gp0 gp0Var, Context context) {
        w23Var.getClass();
        String uuid2 = uuid.toString();
        a43 r = w23Var.c.r(uuid2);
        if (r == null || r.b.b()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        w23Var.b.a(uuid2, gp0Var);
        context.startService(a.e(context, g43.a(r), gp0Var));
        return null;
    }

    @Override // defpackage.ip0
    public j71 a(final Context context, final UUID uuid, final gp0 gp0Var) {
        return q71.f(this.a.c(), "setForegroundAsync", new jr0() { // from class: v23
            @Override // defpackage.jr0
            public final Object b() {
                return w23.b(w23.this, uuid, gp0Var, context);
            }
        });
    }
}
