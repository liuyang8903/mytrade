package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.a;
import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class th3 implements ft0 {
    private static final String d = ge1.i("WMFgUpdater");
    private final kz2 a;
    final et0 b;
    final bj3 c;

    public th3(WorkDatabase workDatabase, et0 et0Var, kz2 kz2Var) {
        this.b = et0Var;
        this.a = kz2Var;
        this.c = workDatabase.W();
    }

    public static /* synthetic */ Void b(th3 th3Var, UUID uuid, dt0 dt0Var, Context context) {
        th3Var.getClass();
        String uuid2 = uuid.toString();
        aj3 r = th3Var.c.r(uuid2);
        if (r == null || r.b.e()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        th3Var.b.a(uuid2, dt0Var);
        context.startService(a.e(context, hk3.a(r), dt0Var));
        return null;
    }

    @Override // defpackage.ft0
    public mc1 a(final Context context, final UUID uuid, final dt0 dt0Var) {
        return tc1.f(this.a.c(), "setForegroundAsync", new lv0() { // from class: sh3
            @Override // defpackage.lv0
            public final Object invoke() {
                return th3.b(th3.this, uuid, dt0Var, context);
            }
        });
    }
}
