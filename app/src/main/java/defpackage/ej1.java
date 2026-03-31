package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ej1 {
    private static final int[] a = {R.attr.theme, n92.N};
    private static final int[] b = {m92.T};

    private static int a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    private static int[] b(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        int[] iArr2 = new int[iArr.length];
        if (iArr.length > 0) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr2[i3] = obtainStyledAttributes.getResourceId(i3, 0);
            }
            obtainStyledAttributes.recycle();
        }
        return iArr2;
    }

    private static int c(Context context, AttributeSet attributeSet, int i, int i2) {
        return b(context, attributeSet, b, i, i2)[0];
    }

    public static Context d(Context context, AttributeSet attributeSet, int i, int i2) {
        return e(context, attributeSet, i, i2, new int[0]);
    }

    public static Context e(Context context, AttributeSet attributeSet, int i, int i2, int[] iArr) {
        int c = c(context, attributeSet, i, i2);
        boolean z = (context instanceof p80) && ((p80) context).c() == c;
        if (c == 0 || z) {
            return context;
        }
        p80 p80Var = new p80(context, c);
        for (int i3 : b(context, attributeSet, iArr, i, i2)) {
            if (i3 != 0) {
                p80Var.getTheme().applyStyle(i3, true);
            }
        }
        int a2 = a(context, attributeSet);
        if (a2 != 0) {
            p80Var.getTheme().applyStyle(a2, true);
        }
        return p80Var;
    }
}
