package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class s8 implements Runnable {
    private final Handler m = new Handler(Looper.getMainLooper());
    private final Callable n;
    private final ze2 o;

    public s8(Callable callable, ze2 ze2Var) {
        this.n = callable;
        this.o = ze2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Object obj) {
        this.o.a(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Exception exc) {
        this.o.b(exc);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            final Object call = this.n.call();
            this.m.post(new Runnable() { // from class: q8
                @Override // java.lang.Runnable
                public final void run() {
                    s8.this.c(call);
                }
            });
        } catch (Exception e) {
            this.m.post(new Runnable() { // from class: r8
                @Override // java.lang.Runnable
                public final void run() {
                    s8.this.d(e);
                }
            });
        }
    }
}
