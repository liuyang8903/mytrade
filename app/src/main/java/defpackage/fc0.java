package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fc0 implements View.OnLayoutChangeListener {
    private final long a = 200;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final Runnable c = new Runnable() { // from class: ec0
        @Override // java.lang.Runnable
        public final void run() {
            fc0.b(fc0.this);
        }
    };
    private dx0 d;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(fc0 fc0Var) {
        dx0 dx0Var = fc0Var.d;
        if (dx0Var != null) {
            dx0Var.a();
        }
    }

    public final void c(dx0 dx0Var) {
        this.d = dx0Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i5 == i && i7 == i3) {
            return;
        }
        this.b.removeCallbacks(this.c);
        this.b.postDelayed(this.c, this.a);
    }
}
