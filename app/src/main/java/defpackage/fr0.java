package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class fr0 {
    public static final float a(dr0 dr0Var, dr0 dr0Var2, float f) {
        k61.e(dr0Var, "xValues");
        k61.e(dr0Var2, "yValues");
        if (0.0f > f || f > 1.0f) {
            throw new IllegalArgumentException(("Invalid progress: " + f).toString());
        }
        Iterator it = jc2.j(0, dr0Var.b).iterator();
        while (it.hasNext()) {
            int nextInt = ((z51) it).nextInt();
            int i = nextInt + 1;
            if (b(f, dr0Var.b(nextInt), dr0Var.b(i % dr0Var.c()))) {
                int c = i % dr0Var.c();
                float j = da3.j(dr0Var.b(c) - dr0Var.b(nextInt), 1.0f);
                return da3.j(dr0Var2.b(nextInt) + (da3.j(dr0Var2.b(c) - dr0Var2.b(nextInt), 1.0f) * (j < 0.001f ? 0.5f : da3.j(f - dr0Var.b(nextInt), 1.0f) / j)), 1.0f);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final boolean b(float f, float f2, float f3) {
        return f3 >= f2 ? f2 <= f && f <= f3 : f >= f2 || f <= f3;
    }

    public static final void c(dr0 dr0Var) {
        int i;
        k61.e(dr0Var, "p");
        Boolean bool = Boolean.TRUE;
        float[] fArr = dr0Var.a;
        int i2 = dr0Var.b;
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (i3 >= i2) {
                break;
            }
            float f = fArr[i3];
            if (!bool.booleanValue() || 0.0f > f || f > 1.0f) {
                z = false;
            }
            bool = Boolean.valueOf(z);
            i3++;
        }
        if (!bool.booleanValue()) {
            throw new IllegalArgumentException(("FloatMapping - Progress outside of range: " + dr0.f(dr0Var, null, null, null, 0, null, 31, null)).toString());
        }
        Iterable j = jc2.j(1, dr0Var.c());
        if ((j instanceof Collection) && ((Collection) j).isEmpty()) {
            i = 0;
        } else {
            Iterator it = j.iterator();
            i = 0;
            while (it.hasNext()) {
                int nextInt = ((z51) it).nextInt();
                if (dr0Var.b(nextInt) < dr0Var.b(nextInt - 1) && (i = i + 1) < 0) {
                    j20.r();
                }
            }
        }
        if (i <= 1) {
            return;
        }
        throw new IllegalArgumentException(("FloatMapping - Progress wraps more than once: " + dr0.f(dr0Var, null, null, null, 0, null, 31, null)).toString());
    }
}
