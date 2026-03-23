package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class v8 implements Runnable {
    private final Handler m = new Handler(Looper.getMainLooper());
    private final Callable n;
    private final e52 o;

    public v8(Callable callable, e52 e52Var) {
        this.n = callable;
        this.o = e52Var;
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
            this.m.post(new Runnable() { // from class: t8
                @Override // java.lang.Runnable
                public final void run() {
                    v8.this.c(call);
                }
            });
        } catch (Exception e) {
            this.m.post(new Runnable() { // from class: u8
                @Override // java.lang.Runnable
                public final void run() {
                    v8.this.d(e);
                }
            });
        }
    }
}
