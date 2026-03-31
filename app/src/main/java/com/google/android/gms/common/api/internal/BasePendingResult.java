package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import defpackage.bp3;
import defpackage.he3;
import defpackage.x12;
import defpackage.x42;
import defpackage.xe2;
import defpackage.yx0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends xe2> extends x12 {
    static final ThreadLocal m = new b();
    protected final a b;
    protected final WeakReference c;
    private xe2 g;
    private Status h;
    private volatile boolean i;
    private boolean j;
    private boolean k;
    private final Object a = new Object();
    private final CountDownLatch d = new CountDownLatch(1);
    private final ArrayList e = new ArrayList();
    private final AtomicReference f = new AtomicReference();
    private boolean l = false;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends bp3 {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                he3.a(pair.first);
                xe2 xe2Var = (xe2) pair.second;
                try {
                    throw null;
                } catch (RuntimeException e) {
                    BasePendingResult.j(xe2Var);
                    throw e;
                }
            }
            if (i == 2) {
                ((BasePendingResult) message.obj).d(Status.u);
                return;
            }
            Log.wtf("BasePendingResult", "Don't know how to handle message: " + i, new Exception());
        }
    }

    protected BasePendingResult(yx0 yx0Var) {
        this.b = new a(yx0Var != null ? yx0Var.c() : Looper.getMainLooper());
        this.c = new WeakReference(yx0Var);
    }

    private final xe2 g() {
        xe2 xe2Var;
        synchronized (this.a) {
            x42.q(!this.i, "Result has already been consumed.");
            x42.q(e(), "Result is not ready.");
            xe2Var = this.g;
            this.g = null;
            this.i = true;
        }
        he3.a(this.f.getAndSet(null));
        return (xe2) x42.l(xe2Var);
    }

    private final void h(xe2 xe2Var) {
        this.g = xe2Var;
        this.h = xe2Var.c0();
        this.d.countDown();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((x12.a) arrayList.get(i)).a(this.h);
        }
        this.e.clear();
    }

    @Override // defpackage.x12
    public final void a(x12.a aVar) {
        x42.b(aVar != null, "Callback cannot be null.");
        synchronized (this.a) {
            try {
                if (e()) {
                    aVar.a(this.h);
                } else {
                    this.e.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.x12
    public final xe2 b(long j, TimeUnit timeUnit) {
        if (j > 0) {
            x42.k("await must not be called on the UI thread when time is greater than zero.");
        }
        x42.q(!this.i, "Result has already been consumed.");
        x42.q(true, "Cannot await if then() has been called.");
        try {
            if (!this.d.await(j, timeUnit)) {
                d(Status.u);
            }
        } catch (InterruptedException unused) {
            d(Status.s);
        }
        x42.q(e(), "Result is not ready.");
        return g();
    }

    protected abstract xe2 c(Status status);

    public final void d(Status status) {
        synchronized (this.a) {
            try {
                if (!e()) {
                    f(c(status));
                    this.k = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        return this.d.getCount() == 0;
    }

    public final void f(xe2 xe2Var) {
        synchronized (this.a) {
            try {
                if (this.k || this.j) {
                    j(xe2Var);
                    return;
                }
                e();
                x42.q(!e(), "Results have already been set");
                x42.q(!this.i, "Result has already been consumed");
                h(xe2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        boolean z = true;
        if (!this.l && !((Boolean) m.get()).booleanValue()) {
            z = false;
        }
        this.l = z;
    }

    public static void j(xe2 xe2Var) {
    }
}
