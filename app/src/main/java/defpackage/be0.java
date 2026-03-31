package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class be0 implements View.OnLayoutChangeListener {
    private final long a = 200;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final Runnable c = new Runnable() { // from class: ae0
        @Override // java.lang.Runnable
        public final void run() {
            be0.b(be0.this);
        }
    };
    private p11 d;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(be0 be0Var) {
        p11 p11Var = be0Var.d;
        if (p11Var != null) {
            p11Var.a();
        }
    }

    public final void c(p11 p11Var) {
        this.d = p11Var;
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
