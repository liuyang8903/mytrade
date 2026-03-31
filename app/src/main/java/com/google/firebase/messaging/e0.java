package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class e0 {
    private static WeakReference d;
    private final SharedPreferences a;
    private a0 b;
    private final Executor c;

    private e0(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }

    public static synchronized e0 a(Context context, Executor executor) {
        e0 e0Var;
        synchronized (e0.class) {
            try {
                WeakReference weakReference = d;
                e0Var = weakReference != null ? (e0) weakReference.get() : null;
                if (e0Var == null) {
                    e0Var = new e0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                    e0Var.c();
                    d = new WeakReference(e0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e0Var;
    }

    private synchronized void c() {
        this.b = a0.c(this.a, "topic_operation_queue", ",", this.c);
    }

    synchronized d0 b() {
        return d0.a(this.b.e());
    }

    synchronized boolean d(d0 d0Var) {
        return this.b.f(d0Var.e());
    }
}
