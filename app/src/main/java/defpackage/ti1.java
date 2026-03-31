package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ti1 {
    public static Rect a(Context context, int i, int i2) {
        TypedArray i3 = z03.i(context, null, tb2.i4, i, i2, new int[0]);
        int dimensionPixelSize = i3.getDimensionPixelSize(tb2.l4, context.getResources().getDimensionPixelSize(y92.q0));
        int dimensionPixelSize2 = i3.getDimensionPixelSize(tb2.m4, context.getResources().getDimensionPixelSize(y92.r0));
        int dimensionPixelSize3 = i3.getDimensionPixelSize(tb2.k4, context.getResources().getDimensionPixelSize(y92.p0));
        int dimensionPixelSize4 = i3.getDimensionPixelSize(tb2.j4, context.getResources().getDimensionPixelSize(y92.o0));
        i3.recycle();
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int i4 = layoutDirection == 1 ? dimensionPixelSize3 : dimensionPixelSize;
        if (layoutDirection != 1) {
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(i4, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize4);
    }

    public static InsetDrawable b(Drawable drawable, Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
