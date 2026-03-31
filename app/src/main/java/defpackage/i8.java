package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class i8 extends h8 {
    public static boolean[] A(boolean[] zArr, boolean[] zArr2) {
        k61.e(zArr, "<this>");
        k61.e(zArr2, "elements");
        int length = zArr.length;
        int length2 = zArr2.length;
        boolean[] copyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(zArr2, 0, copyOf, length, length2);
        k61.b(copyOf);
        return copyOf;
    }

    public static final void B(Object[] objArr) {
        k61.e(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    public static final void C(Object[] objArr, Comparator comparator) {
        k61.e(objArr, "<this>");
        k61.e(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static Boolean[] D(boolean[] zArr) {
        k61.e(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    public static Float[] E(float[] fArr) {
        k61.e(fArr, "<this>");
        Float[] fArr2 = new Float[fArr.length];
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    public static Integer[] F(int[] iArr) {
        k61.e(iArr, "<this>");
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    public static Long[] G(long[] jArr) {
        k61.e(jArr, "<this>");
        Long[] lArr = new Long[jArr.length];
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }

    public static List e(Object[] objArr) {
        k61.e(objArr, "<this>");
        List a = l8.a(objArr);
        k61.d(a, "asList(...)");
        return a;
    }

    public static byte[] f(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        k61.e(bArr, "<this>");
        k61.e(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    public static final float[] g(float[] fArr, float[] fArr2, int i, int i2, int i3) {
        k61.e(fArr, "<this>");
        k61.e(fArr2, "destination");
        System.arraycopy(fArr, i2, fArr2, i, i3 - i2);
        return fArr2;
    }

    public static int[] h(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        k61.e(iArr, "<this>");
        k61.e(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
        return iArr2;
    }

    public static long[] i(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        k61.e(jArr, "<this>");
        k61.e(jArr2, "destination");
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
        return jArr2;
    }

    public static Object[] j(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        k61.e(objArr, "<this>");
        k61.e(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
        return objArr2;
    }

    public static /* synthetic */ byte[] k(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        return f(bArr, bArr2, i, i2, i3);
    }

    public static /* synthetic */ float[] l(float[] fArr, float[] fArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = fArr.length;
        }
        return g(fArr, fArr2, i, i2, i3);
    }

    public static /* synthetic */ int[] m(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length;
        }
        return h(iArr, iArr2, i, i2, i3);
    }

    public static /* synthetic */ Object[] n(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        return j(objArr, objArr2, i, i2, i3);
    }

    public static byte[] o(byte[] bArr, int i, int i2) {
        k61.e(bArr, "<this>");
        g8.c(i2, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
        k61.d(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static Object[] p(Object[] objArr, int i, int i2) {
        k61.e(objArr, "<this>");
        g8.c(i2, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i, i2);
        k61.d(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static final void q(long[] jArr, long j, int i, int i2) {
        k61.e(jArr, "<this>");
        Arrays.fill(jArr, i, i2, j);
    }

    public static final void r(Object[] objArr, Object obj, int i, int i2) {
        k61.e(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    public static final void s(boolean[] zArr, boolean z, int i, int i2) {
        k61.e(zArr, "<this>");
        Arrays.fill(zArr, i, i2, z);
    }

    public static /* synthetic */ void t(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length;
        }
        q(jArr, j, i, i2);
    }

    public static /* synthetic */ void u(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        r(objArr, obj, i, i2);
    }

    public static /* synthetic */ void v(boolean[] zArr, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = zArr.length;
        }
        s(zArr, z, i, i2);
    }

    public static float[] w(float[] fArr, float[] fArr2) {
        k61.e(fArr, "<this>");
        k61.e(fArr2, "elements");
        int length = fArr.length;
        int length2 = fArr2.length;
        float[] copyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(fArr2, 0, copyOf, length, length2);
        k61.b(copyOf);
        return copyOf;
    }

    public static int[] x(int[] iArr, int[] iArr2) {
        k61.e(iArr, "<this>");
        k61.e(iArr2, "elements");
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] copyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, copyOf, length, length2);
        k61.b(copyOf);
        return copyOf;
    }

    public static long[] y(long[] jArr, long[] jArr2) {
        k61.e(jArr, "<this>");
        k61.e(jArr2, "elements");
        int length = jArr.length;
        int length2 = jArr2.length;
        long[] copyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(jArr2, 0, copyOf, length, length2);
        k61.b(copyOf);
        return copyOf;
    }

    public static Object[] z(Object[] objArr, Object[] objArr2) {
        k61.e(objArr, "<this>");
        k61.e(objArr2, "elements");
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] copyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(objArr2, 0, copyOf, length, length2);
        k61.b(copyOf);
        return copyOf;
    }
}
