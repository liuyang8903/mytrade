package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class hy2 implements iy2 {
    private final ViewOverlay a;

    hy2(View view) {
        this.a = view.getOverlay();
    }

    @Override // defpackage.iy2
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.iy2
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }
}
