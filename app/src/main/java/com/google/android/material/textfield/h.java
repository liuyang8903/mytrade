package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import defpackage.he2;
import defpackage.nd1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class h extends nd1 {
    b L;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class c extends h {
        c(b bVar) {
            super(bVar);
        }

        @Override // defpackage.nd1
        protected void r(Canvas canvas) {
            if (this.L.w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.L.w);
            } else {
                canvas.clipRect(this.L.w, Region.Op.DIFFERENCE);
            }
            super.r(canvas);
            canvas.restore();
        }
    }

    static h r0(he2 he2Var) {
        if (he2Var == null) {
            he2Var = new he2();
        }
        return s0(new b(he2Var, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h s0(b bVar) {
        return new c(bVar);
    }

    @Override // defpackage.nd1, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.L = new b(this.L);
        return this;
    }

    boolean t0() {
        return !this.L.w.isEmpty();
    }

    void u0() {
        v0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void v0(float f, float f2, float f3, float f4) {
        if (f == this.L.w.left && f2 == this.L.w.top && f3 == this.L.w.right && f4 == this.L.w.bottom) {
            return;
        }
        this.L.w.set(f, f2, f3, f4);
        invalidateSelf();
    }

    void w0(RectF rectF) {
        v0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b extends nd1.c {
        private final RectF w;

        @Override // nd1.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h s0 = h.s0(this);
            s0.invalidateSelf();
            return s0;
        }

        private b(he2 he2Var, RectF rectF) {
            super(he2Var, null);
            this.w = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.w = bVar.w;
        }
    }

    private h(b bVar) {
        super(bVar);
        this.L = bVar;
    }
}
