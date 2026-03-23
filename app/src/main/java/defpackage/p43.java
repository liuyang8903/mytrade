package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class p43 {
    private static final c c(Context context, String str, WorkerParameters workerParameters) {
        String str2;
        try {
            Object newInstance = d(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            v11.d(newInstance, "{\n                val co…Parameters)\n            }");
            return (c) newInstance;
        } catch (Throwable th) {
            e91 e = e91.e();
            str2 = q43.a;
            e.d(str2, "Could not instantiate " + str, th);
            throw th;
        }
    }

    private static final Class d(String str) {
        String str2;
        try {
            Class<? extends U> asSubclass = Class.forName(str).asSubclass(c.class);
            v11.d(asSubclass, "{\n                Class.…class.java)\n            }");
            return asSubclass;
        } catch (Throwable th) {
            e91 e = e91.e();
            str2 = q43.a;
            e.d(str2, "Invalid class: " + str, th);
            throw th;
        }
    }

    public abstract c a(Context context, String str, WorkerParameters workerParameters);

    public final c b(Context context, String str, WorkerParameters workerParameters) {
        v11.e(context, "appContext");
        v11.e(str, "workerClassName");
        v11.e(workerParameters, "workerParameters");
        c a = a(context, str, workerParameters);
        if (a == null) {
            a = c(context, str, workerParameters);
        }
        if (!a.j()) {
            return a;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
