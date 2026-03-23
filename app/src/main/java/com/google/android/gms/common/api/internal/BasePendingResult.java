package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import defpackage.c52;
import defpackage.g03;
import defpackage.kw1;
import defpackage.pt1;
import defpackage.ut0;
import defpackage.x83;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends c52> extends pt1 {
    static final ThreadLocal m = new b();
    protected final a b;
    protected final WeakReference c;
    private c52 g;
    private Status h;
    private volatile boolean i;
    private boolean j;
    private boolean k;
    private final Object a = new Object();
    private final CountDownLatch d = new CountDownLatch(1);
    private final ArrayList e = new ArrayList();
    private final AtomicReference f = new AtomicReference();
    private boolean l = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends x83 {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                g03.a(pair.first);
                c52 c52Var = (c52) pair.second;
                try {
                    throw null;
                } catch (RuntimeException e) {
                    BasePendingResult.j(c52Var);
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

    protected BasePendingResult(ut0 ut0Var) {
        this.b = new a(ut0Var != null ? ut0Var.c() : Looper.getMainLooper());
        this.c = new WeakReference(ut0Var);
    }

    private final c52 g() {
        c52 c52Var;
        synchronized (this.a) {
            kw1.q(!this.i, "Result has already been consumed.");
            kw1.q(e(), "Result is not ready.");
            c52Var = this.g;
            this.g = null;
            this.i = true;
        }
        g03.a(this.f.getAndSet(null));
        return (c52) kw1.l(c52Var);
    }

    private final void h(c52 c52Var) {
        this.g = c52Var;
        this.h = c52Var.W();
        this.d.countDown();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((pt1.a) arrayList.get(i)).a(this.h);
        }
        this.e.clear();
    }

    @Override // defpackage.pt1
    public final void a(pt1.a aVar) {
        kw1.b(aVar != null, "Callback cannot be null.");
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

    @Override // defpackage.pt1
    public final c52 b(long j, TimeUnit timeUnit) {
        if (j > 0) {
            kw1.k("await must not be called on the UI thread when time is greater than zero.");
        }
        kw1.q(!this.i, "Result has already been consumed.");
        kw1.q(true, "Cannot await if then() has been called.");
        try {
            if (!this.d.await(j, timeUnit)) {
                d(Status.u);
            }
        } catch (InterruptedException unused) {
            d(Status.s);
        }
        kw1.q(e(), "Result is not ready.");
        return g();
    }

    protected abstract c52 c(Status status);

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

    public final void f(c52 c52Var) {
        synchronized (this.a) {
            try {
                if (this.k || this.j) {
                    j(c52Var);
                    return;
                }
                e();
                kw1.q(!e(), "Results have already been set");
                kw1.q(!this.i, "Result has already been consumed");
                h(c52Var);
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

    public static void j(c52 c52Var) {
    }
}
