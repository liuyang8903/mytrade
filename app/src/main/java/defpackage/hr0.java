package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class hr0 {
    private final Executor a;
    private final jr0 b;
    private final Object c;
    private int d;
    private boolean e;
    private boolean f;
    private final List g;
    private final Runnable h;

    public hr0(Executor executor, jr0 jr0Var) {
        v11.e(executor, "executor");
        v11.e(jr0Var, "reportFullyDrawn");
        this.a = executor;
        this.b = jr0Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new Runnable() { // from class: gr0
            @Override // java.lang.Runnable
            public final void run() {
                hr0.d(hr0.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(hr0 hr0Var) {
        v11.e(hr0Var, "this$0");
        synchronized (hr0Var.c) {
            try {
                hr0Var.e = false;
                if (hr0Var.d == 0 && !hr0Var.f) {
                    hr0Var.b.b();
                    hr0Var.b();
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            try {
                this.f = true;
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    ((jr0) it.next()).b();
                }
                this.g.clear();
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.c) {
            z = this.f;
        }
        return z;
    }
}
