package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class l8 extends k8 {
    public static List e(Object[] objArr) {
        v11.e(objArr, "<this>");
        List a = o8.a(objArr);
        v11.d(a, "asList(...)");
        return a;
    }

    public static int[] f(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        v11.e(iArr, "<this>");
        v11.e(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
        return iArr2;
    }

    public static long[] g(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        v11.e(jArr, "<this>");
        v11.e(jArr2, "destination");
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
        return jArr2;
    }

    public static Object[] h(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        v11.e(objArr, "<this>");
        v11.e(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
        return objArr2;
    }

    public static /* synthetic */ int[] i(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length;
        }
        return f(iArr, iArr2, i, i2, i3);
    }

    public static /* synthetic */ Object[] j(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        return h(objArr, objArr2, i, i2, i3);
    }

    public static Object[] k(Object[] objArr, int i, int i2) {
        v11.e(objArr, "<this>");
        j8.c(i2, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i, i2);
        v11.d(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static final void l(Object[] objArr, Object obj, int i, int i2) {
        v11.e(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    public static /* synthetic */ void m(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        l(objArr, obj, i, i2);
    }

    public static float[] n(float[] fArr, float[] fArr2) {
        v11.e(fArr, "<this>");
        v11.e(fArr2, "elements");
        int length = fArr.length;
        int length2 = fArr2.length;
        float[] copyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(fArr2, 0, copyOf, length, length2);
        v11.b(copyOf);
        return copyOf;
    }

    public static int[] o(int[] iArr, int[] iArr2) {
        v11.e(iArr, "<this>");
        v11.e(iArr2, "elements");
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] copyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, copyOf, length, length2);
        v11.b(copyOf);
        return copyOf;
    }

    public static long[] p(long[] jArr, long[] jArr2) {
        v11.e(jArr, "<this>");
        v11.e(jArr2, "elements");
        int length = jArr.length;
        int length2 = jArr2.length;
        long[] copyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(jArr2, 0, copyOf, length, length2);
        v11.b(copyOf);
        return copyOf;
    }

    public static Object[] q(Object[] objArr, Object[] objArr2) {
        v11.e(objArr, "<this>");
        v11.e(objArr2, "elements");
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] copyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(objArr2, 0, copyOf, length, length2);
        v11.b(copyOf);
        return copyOf;
    }

    public static boolean[] r(boolean[] zArr, boolean[] zArr2) {
        v11.e(zArr, "<this>");
        v11.e(zArr2, "elements");
        int length = zArr.length;
        int length2 = zArr2.length;
        boolean[] copyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(zArr2, 0, copyOf, length, length2);
        v11.b(copyOf);
        return copyOf;
    }

    public static final void s(Object[] objArr) {
        v11.e(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    public static Boolean[] t(boolean[] zArr) {
        v11.e(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    public static Float[] u(float[] fArr) {
        v11.e(fArr, "<this>");
        Float[] fArr2 = new Float[fArr.length];
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    public static Integer[] v(int[] iArr) {
        v11.e(iArr, "<this>");
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    public static Long[] w(long[] jArr) {
        v11.e(jArr, "<this>");
        Long[] lArr = new Long[jArr.length];
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }
}
