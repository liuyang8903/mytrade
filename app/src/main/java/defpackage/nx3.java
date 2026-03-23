package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class nx3 {
    private static nx3 e;
    private final Context a;
    private final ScheduledExecutorService b;
    private bw3 c = new bw3(this, null);
    private int d = 1;

    nx3(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized nx3 b(Context context) {
        nx3 nx3Var;
        synchronized (nx3.class) {
            try {
                if (e == null) {
                    vi3.a();
                    e = new nx3(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new oi1("MessengerIpcClient"))));
                }
                nx3Var = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nx3Var;
    }

    private final synchronized int f() {
        int i;
        i = this.d;
        this.d = i + 1;
        return i;
    }

    private final synchronized bn2 g(yw3 yw3Var) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(yw3Var.toString()));
            }
            if (!this.c.g(yw3Var)) {
                bw3 bw3Var = new bw3(this, null);
                this.c = bw3Var;
                bw3Var.g(yw3Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return yw3Var.b.a();
    }

    public final bn2 c(int i, Bundle bundle) {
        return g(new ww3(f(), i, bundle));
    }

    public final bn2 d(int i, Bundle bundle) {
        return g(new ix3(f(), i, bundle));
    }
}
