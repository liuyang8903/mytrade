package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rb1 implements e52 {
    private final e52 a;
    private final Handler b;

    public rb1(e52 e52Var) {
        v11.e(e52Var, "callback");
        this.a = e52Var;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(rb1 rb1Var, Exception exc) {
        rb1Var.a.b(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(rb1 rb1Var, Object obj) {
        rb1Var.a.a(obj);
    }

    @Override // defpackage.e52
    public void a(final Object obj) {
        this.b.post(new Runnable() { // from class: qb1
            @Override // java.lang.Runnable
            public final void run() {
                rb1.f(rb1.this, obj);
            }
        });
    }

    @Override // defpackage.e52
    public void b(final Exception exc) {
        v11.e(exc, "ex");
        this.b.post(new Runnable() { // from class: pb1
            @Override // java.lang.Runnable
            public final void run() {
                rb1.e(rb1.this, exc);
            }
        });
    }
}
