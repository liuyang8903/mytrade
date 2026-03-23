package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import defpackage.dj;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class le2 {
    he2 c;
    boolean a = false;
    boolean b = false;
    RectF d = new RectF();
    final Path e = new Path();

    public static le2 a(View view) {
        int i = Build.VERSION.SDK_INT;
        return i >= 33 ? new oe2(view) : i >= 22 ? new ne2(view) : new me2();
    }

    private boolean d() {
        RectF rectF = this.d;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    private void k() {
        if (!d() || this.c == null) {
            return;
        }
        ie2.k().e(this.c, 1.0f, this.d, this.e);
    }

    abstract void b(View view);

    public boolean c() {
        return this.a;
    }

    public void e(Canvas canvas, dj.a aVar) {
        if (!j() || this.e.isEmpty()) {
            aVar.a(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.e);
        aVar.a(canvas);
        canvas.restore();
    }

    public void f(View view, RectF rectF) {
        this.d = rectF;
        k();
        b(view);
    }

    public void g(View view, he2 he2Var) {
        this.c = he2Var;
        k();
        b(view);
    }

    public void h(View view, boolean z) {
        if (z != this.a) {
            this.a = z;
            b(view);
        }
    }

    public void i(View view, boolean z) {
        this.b = z;
        b(view);
    }

    abstract boolean j();
}
