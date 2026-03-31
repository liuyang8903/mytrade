package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qd4 {
    private static qd4 e;
    private final Context a;
    private final ScheduledExecutorService b;
    private ec4 c = new ec4(this, null);
    private int d = 1;

    qd4(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized qd4 b(Context context) {
        qd4 qd4Var;
        synchronized (qd4.class) {
            try {
                if (e == null) {
                    zy3.a();
                    e = new qd4(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new wo1("MessengerIpcClient"))));
                }
                qd4Var = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qd4Var;
    }

    private final synchronized int f() {
        int i;
        i = this.d;
        this.d = i + 1;
        return i;
    }

    private final synchronized gz2 g(bd4 bd4Var) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(bd4Var.toString()));
            }
            if (!this.c.g(bd4Var)) {
                ec4 ec4Var = new ec4(this, null);
                this.c = ec4Var;
                ec4Var.g(bd4Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return bd4Var.b.a();
    }

    public final gz2 c(int i, Bundle bundle) {
        return g(new zc4(f(), i, bundle));
    }

    public final gz2 d(int i, Bundle bundle) {
        return g(new ld4(f(), i, bundle));
    }
}
