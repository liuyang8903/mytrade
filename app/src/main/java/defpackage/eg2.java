package defpackage;

import defpackage.so0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class eg2 {
    public static final dg2 a(int i, float f, float f2, float f3, b90 b90Var) {
        k61.e(b90Var, "rounding");
        return d(i, f, f2, f3, b90Var, null, 32, null);
    }

    public static final dg2 b(int i, float f, float f2, float f3, b90 b90Var, List list) {
        k61.e(b90Var, "rounding");
        return c(f(i, f, f2, f3), b90Var, list, f2, f3);
    }

    public static final dg2 c(float[] fArr, b90 b90Var, List list, float f, float f2) {
        b90 b90Var2;
        Float valueOf = Float.valueOf(1.0f);
        k61.e(fArr, "vertices");
        k61.e(b90Var, "rounding");
        if (fArr.length < 6) {
            throw new IllegalArgumentException("Polygons must have at least 3 vertices");
        }
        int i = 2;
        int i2 = 1;
        if (fArr.length % 2 == 1) {
            throw new IllegalArgumentException("The vertices array should have even size");
        }
        if (list != null && list.size() * 2 != fArr.length) {
            throw new IllegalArgumentException("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
        }
        ArrayList arrayList = new ArrayList();
        int length = fArr.length / 2;
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            b90 b90Var3 = (list == null || (b90Var2 = (b90) list.get(i4)) == null) ? b90Var : b90Var2;
            int i5 = (((i4 + length) - i2) % length) * 2;
            int i6 = i4 + 1;
            int i7 = (i6 % length) * 2;
            int i8 = i4 * 2;
            arrayList2.add(new bg2(br0.b(fArr[i5], fArr[i5 + i2]), br0.b(fArr[i8], fArr[i8 + i2]), br0.b(fArr[i7], fArr[i7 + 1]), b90Var3, null));
            i4 = i6;
            i2 = i2;
        }
        int i9 = i2;
        e61 j = jc2.j(0, length);
        ArrayList arrayList3 = new ArrayList(j20.t(j, 10));
        Iterator it = j.iterator();
        while (it.hasNext()) {
            int nextInt = ((z51) it).nextInt();
            int i10 = (nextInt + 1) % length;
            float f3 = ((bg2) arrayList2.get(nextInt)).f() + ((bg2) arrayList2.get(i10)).f();
            float e = ((bg2) arrayList2.get(nextInt)).e() + ((bg2) arrayList2.get(i10)).e();
            int i11 = nextInt * 2;
            int i12 = i10 * 2;
            float d = da3.d(fArr[i11] - fArr[i12], fArr[i11 + 1] - fArr[i12 + 1]);
            arrayList3.add(f3 > d ? f53.a(Float.valueOf(d / f3), Float.valueOf(0.0f)) : e > d ? f53.a(valueOf, Float.valueOf((d - f3) / (e - f3))) : f53.a(valueOf, valueOf));
        }
        for (int i13 = 0; i13 < length; i13++) {
            fo1 fo1Var = new fo1(2);
            for (int i14 = 0; i14 < 2; i14++) {
                i12 i12Var = (i12) arrayList3.get((((i13 + length) - 1) + i14) % length);
                fo1Var.h((((bg2) arrayList2.get(i13)).f() * ((Number) i12Var.a()).floatValue()) + ((((bg2) arrayList2.get(i13)).e() - ((bg2) arrayList2.get(i13)).f()) * ((Number) i12Var.b()).floatValue()));
            }
            arrayList.add(((bg2) arrayList2.get(i13)).d(fo1Var.b(0), fo1Var.b(i9)));
        }
        ArrayList arrayList4 = new ArrayList();
        while (i3 < length) {
            int i15 = i3 + 1;
            int i16 = i15 % length;
            int i17 = i3 * 2;
            long b = br0.b(fArr[i17], fArr[i17 + i9]);
            int i18 = (((i3 + length) - i9) % length) * i;
            long b2 = br0.b(fArr[i18], fArr[i18 + i9]);
            int i19 = i16 * 2;
            arrayList4.add(new so0.a((List) arrayList.get(i3), b, ((bg2) arrayList2.get(i3)).c(), a32.a(a32.j(b, b2), a32.j(br0.b(fArr[i19], fArr[i19 + i9]), b)), null));
            arrayList4.add(new so0.b(j20.d(na0.b.b(((na0) j20.e0((List) arrayList.get(i3))).d(), ((na0) j20.e0((List) arrayList.get(i3))).e(), ((na0) j20.T((List) arrayList.get(i16))).b(), ((na0) j20.T((List) arrayList.get(i16))).c()))));
            i3 = i15;
            i = 2;
        }
        long e2 = (f == Float.MIN_VALUE || f2 == Float.MIN_VALUE) ? e(fArr) : br0.b(f, f2);
        return new dg2(arrayList4, Float.intBitsToFloat((int) (e2 >> 32)), Float.intBitsToFloat((int) (e2 & 4294967295L)));
    }

    public static /* synthetic */ dg2 d(int i, float f, float f2, float f3, b90 b90Var, List list, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        if ((i2 & 4) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            f3 = 0.0f;
        }
        if ((i2 & 16) != 0) {
            b90Var = b90.d;
        }
        if ((i2 & 32) != 0) {
            list = null;
        }
        List list2 = list;
        return b(i, f, f2, f3, b90Var, list2);
    }

    private static final long e(float[] fArr) {
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        while (i < fArr.length) {
            int i2 = i + 1;
            f += fArr[i];
            i += 2;
            f2 += fArr[i2];
        }
        float f3 = 2;
        return br0.b((f / fArr.length) / f3, (f2 / fArr.length) / f3);
    }

    private static final float[] f(int i, float f, float f2, float f3) {
        float[] fArr = new float[i * 2];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            float f4 = f;
            long k = a32.k(da3.l(f4, (da3.g() / i) * 2 * i2, 0L, 4, null), br0.b(f2, f3));
            int i4 = i3 + 1;
            fArr[i3] = a32.g(k);
            i3 += 2;
            fArr[i4] = a32.h(k);
            i2++;
            f = f4;
        }
        return fArr;
    }
}
