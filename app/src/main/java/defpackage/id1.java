package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class id1 {
    public static Rect a(Context context, int i, int i2) {
        TypedArray i3 = xo2.i(context, null, j22.v4, i, i2, new int[0]);
        int dimensionPixelSize = i3.getDimensionPixelSize(j22.y4, context.getResources().getDimensionPixelSize(o02.i0));
        int dimensionPixelSize2 = i3.getDimensionPixelSize(j22.z4, context.getResources().getDimensionPixelSize(o02.j0));
        int dimensionPixelSize3 = i3.getDimensionPixelSize(j22.x4, context.getResources().getDimensionPixelSize(o02.h0));
        int dimensionPixelSize4 = i3.getDimensionPixelSize(j22.w4, context.getResources().getDimensionPixelSize(o02.g0));
        i3.recycle();
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
    }

    public static InsetDrawable b(Drawable drawable, Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
