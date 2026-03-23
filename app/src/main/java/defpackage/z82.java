package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class z82 extends zf0 {
    private final int n;
    private final int o;

    public z82(Drawable drawable, int i, int i2) {
        super(drawable);
        this.n = i;
        this.o = i2;
    }

    @Override // defpackage.zf0, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.o;
    }

    @Override // defpackage.zf0, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.n;
    }
}
