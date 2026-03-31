package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class tg1 implements ze2 {
    private final ze2 a;
    private final Handler b;

    public tg1(ze2 ze2Var) {
        k61.e(ze2Var, "callback");
        this.a = ze2Var;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(tg1 tg1Var, Exception exc) {
        tg1Var.a.b(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(tg1 tg1Var, Object obj) {
        tg1Var.a.a(obj);
    }

    @Override // defpackage.ze2
    public void a(final Object obj) {
        this.b.post(new Runnable() { // from class: sg1
            @Override // java.lang.Runnable
            public final void run() {
                tg1.f(tg1.this, obj);
            }
        });
    }

    @Override // defpackage.ze2
    public void b(final Exception exc) {
        k61.e(exc, "ex");
        this.b.post(new Runnable() { // from class: rg1
            @Override // java.lang.Runnable
            public final void run() {
                tg1.e(tg1.this, exc);
            }
        });
    }
}
