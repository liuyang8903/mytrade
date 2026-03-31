package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jv0 {
    private final Executor a;
    private final lv0 b;
    private final Object c;
    private int d;
    private boolean e;
    private boolean f;
    private final List g;
    private final Runnable h;

    public jv0(Executor executor, lv0 lv0Var) {
        k61.e(executor, "executor");
        k61.e(lv0Var, "reportFullyDrawn");
        this.a = executor;
        this.b = lv0Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new Runnable() { // from class: iv0
            @Override // java.lang.Runnable
            public final void run() {
                jv0.d(jv0.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(jv0 jv0Var) {
        k61.e(jv0Var, "this$0");
        synchronized (jv0Var.c) {
            try {
                jv0Var.e = false;
                if (jv0Var.d == 0 && !jv0Var.f) {
                    jv0Var.b.invoke();
                    jv0Var.b();
                }
                b83 b83Var = b83.a;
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
                    ((lv0) it.next()).invoke();
                }
                this.g.clear();
                b83 b83Var = b83.a;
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
