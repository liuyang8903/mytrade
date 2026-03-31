package defpackage;

import defpackage.dg2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class qp2 {
    public static final dg2 a(dg2.a aVar) {
        k61.e(aVar, "<this>");
        return d(aVar, 0, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public static final dg2 b(dg2.a aVar, int i) {
        k61.e(aVar, "<this>");
        return d(aVar, i, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public static final dg2 c(dg2.a aVar, int i, float f, float f2, float f3) {
        k61.e(aVar, "<this>");
        if (i >= 3) {
            return eg2.d(i, f / ((float) Math.cos(da3.g() / i)), f2, f3, new b90(f, 0.0f, 2, null), null, 32, null);
        }
        throw new IllegalArgumentException("Circle must have at least three vertices");
    }

    public static /* synthetic */ dg2 d(dg2.a aVar, int i, float f, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8;
        }
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        if ((i2 & 4) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f3 = 0.0f;
        }
        return c(aVar, i, f, f2, f3);
    }

    public static final dg2 e(dg2.a aVar, float f, float f2, b90 b90Var, List list, float f3, float f4) {
        k61.e(aVar, "<this>");
        k61.e(b90Var, "rounding");
        float f5 = 2;
        float f6 = f / f5;
        float f7 = f3 - f6;
        float f8 = f2 / f5;
        float f9 = f4 - f8;
        float f10 = f6 + f3;
        float f11 = f8 + f4;
        return eg2.c(new float[]{f10, f11, f7, f11, f7, f9, f10, f9}, b90Var, list, f3, f4);
    }

    public static final dg2 f(dg2.a aVar, int i, float f, float f2, b90 b90Var) {
        k61.e(aVar, "<this>");
        k61.e(b90Var, "rounding");
        return h(aVar, i, f, f2, b90Var, null, null, 0.0f, 0.0f, 240, null);
    }

    public static final dg2 g(dg2.a aVar, int i, float f, float f2, b90 b90Var, b90 b90Var2, List list, float f3, float f4) {
        k61.e(aVar, "<this>");
        k61.e(b90Var, "rounding");
        if (f <= 0.0f || f2 <= 0.0f) {
            throw new IllegalArgumentException("Star radii must both be greater than 0");
        }
        if (f2 >= f) {
            throw new IllegalArgumentException("innerRadius must be less than radius");
        }
        if (list == null && b90Var2 != null) {
            e61 j = jc2.j(0, i);
            ArrayList arrayList = new ArrayList();
            Iterator it = j.iterator();
            while (it.hasNext()) {
                ((z51) it).nextInt();
                j20.w(arrayList, j20.m(b90Var, b90Var2));
            }
            list = arrayList;
        }
        return eg2.c(i(i, f, f2, f3, f4), b90Var, list, f3, f4);
    }

    public static /* synthetic */ dg2 h(dg2.a aVar, int i, float f, float f2, b90 b90Var, b90 b90Var2, List list, float f3, float f4, int i2, Object obj) {
        return g(aVar, i, (i2 & 2) != 0 ? 1.0f : f, (i2 & 4) != 0 ? 0.5f : f2, (i2 & 8) != 0 ? b90.d : b90Var, (i2 & 16) != 0 ? null : b90Var2, (i2 & 32) == 0 ? list : null, (i2 & 64) != 0 ? 0.0f : f3, (i2 & ChatMessage.IS_IMAGE) != 0 ? 0.0f : f4);
    }

    private static final float[] i(int i, float f, float f2, float f3, float f4) {
        float[] fArr = new float[i * 4];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f5 = i;
            long l = da3.l(f, (da3.g() / f5) * 2 * i3, 0L, 4, null);
            fArr[i2] = a32.g(l) + f3;
            fArr[i2 + 1] = a32.h(l) + f4;
            long l2 = da3.l(f2, (da3.g() / f5) * ((i3 * 2) + 1), 0L, 4, null);
            int i4 = i2 + 3;
            fArr[i2 + 2] = a32.g(l2) + f3;
            i2 += 4;
            fArr[i4] = a32.h(l2) + f4;
        }
        return fArr;
    }
}
