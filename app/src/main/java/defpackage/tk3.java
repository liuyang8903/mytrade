package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.c;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class tk3 {
    private static final c c(Context context, String str, WorkerParameters workerParameters) {
        String str2;
        try {
            Object newInstance = d(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            k61.b(newInstance);
            return (c) newInstance;
        } catch (Throwable th) {
            ge1 e = ge1.e();
            str2 = uk3.a;
            e.d(str2, "Could not instantiate " + str, th);
            throw th;
        }
    }

    private static final Class d(String str) {
        String str2;
        try {
            Class<? extends U> asSubclass = Class.forName(str).asSubclass(c.class);
            k61.b(asSubclass);
            return asSubclass;
        } catch (Throwable th) {
            ge1 e = ge1.e();
            str2 = uk3.a;
            e.d(str2, "Invalid class: " + str, th);
            throw th;
        }
    }

    public abstract c a(Context context, String str, WorkerParameters workerParameters);

    public final c b(Context context, String str, WorkerParameters workerParameters) {
        k61.e(context, "appContext");
        k61.e(str, "workerClassName");
        k61.e(workerParameters, "workerParameters");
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
