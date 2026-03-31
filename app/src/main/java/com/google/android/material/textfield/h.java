package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import defpackage.jp2;
import defpackage.yi1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class h extends yi1 {
    b V;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends h {
        c(b bVar) {
            super(bVar);
        }

        @Override // defpackage.yi1
        protected void w(Canvas canvas) {
            if (this.V.x.isEmpty()) {
                super.w(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.V.x);
            } else {
                canvas.clipRect(this.V.x, Region.Op.DIFFERENCE);
            }
            super.w(canvas);
            canvas.restore();
        }
    }

    static h D0(jp2 jp2Var) {
        if (jp2Var == null) {
            jp2Var = new jp2();
        }
        return E0(new b(jp2Var, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h E0(b bVar) {
        return new c(bVar);
    }

    boolean F0() {
        return !this.V.x.isEmpty();
    }

    void G0() {
        H0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void H0(float f, float f2, float f3, float f4) {
        if (f == this.V.x.left && f2 == this.V.x.top && f3 == this.V.x.right && f4 == this.V.x.bottom) {
            return;
        }
        this.V.x.set(f, f2, f3, f4);
        invalidateSelf();
    }

    void I0(RectF rectF) {
        H0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // defpackage.yi1, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.V = new b(this.V);
        return this;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b extends yi1.c {
        private final RectF x;

        @Override // yi1.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h E0 = h.E0(this);
            E0.invalidateSelf();
            return E0;
        }

        private b(jp2 jp2Var, RectF rectF) {
            super(jp2Var, null);
            this.x = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.x = bVar.x;
        }
    }

    private h(b bVar) {
        super(bVar);
        this.V = bVar;
    }
}
