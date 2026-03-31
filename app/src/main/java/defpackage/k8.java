package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class k8 extends i8 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Iterable, b91 {
        final /* synthetic */ Object[] m;

        public a(Object[] objArr) {
            this.m = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return x7.a(this.m);
        }
    }

    public static Iterable I(Object[] objArr) {
        k61.e(objArr, "<this>");
        return objArr.length == 0 ? l20.j() : new a(objArr);
    }

    public static boolean J(int[] iArr, int i) {
        k61.e(iArr, "<this>");
        return R(iArr, i) >= 0;
    }

    public static final boolean K(Object[] objArr, Object obj) {
        k61.e(objArr, "<this>");
        return S(objArr, obj) >= 0;
    }

    public static List L(Object[] objArr, int i) {
        k61.e(objArr, "<this>");
        if (i >= 0) {
            return d0(objArr, jc2.a(objArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static List M(Object[] objArr) {
        k61.e(objArr, "<this>");
        return (List) N(objArr, new ArrayList());
    }

    public static final Collection N(Object[] objArr, Collection collection) {
        k61.e(objArr, "<this>");
        k61.e(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static final int O(int[] iArr) {
        k61.e(iArr, "<this>");
        return iArr.length - 1;
    }

    public static final int P(Object[] objArr) {
        k61.e(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Object Q(Object[] objArr, int i) {
        k61.e(objArr, "<this>");
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static final int R(int[] iArr, int i) {
        k61.e(iArr, "<this>");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static int S(Object[] objArr, Object obj) {
        k61.e(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (k61.a(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final Appendable T(byte[] bArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var) {
        k61.e(bArr, "<this>");
        k61.e(appendable, "buffer");
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (nv0Var != null) {
                appendable.append((CharSequence) nv0Var.invoke(Byte.valueOf(b)));
            } else {
                appendable.append(String.valueOf((int) b));
            }
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final Appendable U(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var) {
        k61.e(objArr, "<this>");
        k61.e(appendable, "buffer");
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            vu2.a(appendable, obj, nv0Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String V(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var) {
        k61.e(bArr, "<this>");
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        return ((StringBuilder) T(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, nv0Var)).toString();
    }

    public static final String W(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var) {
        k61.e(objArr, "<this>");
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        return ((StringBuilder) U(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, nv0Var)).toString();
    }

    public static /* synthetic */ String X(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            nv0Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        nv0 nv0Var2 = nv0Var;
        return V(bArr, charSequence, charSequence2, charSequence3, i, charSequence5, nv0Var2);
    }

    public static /* synthetic */ String Y(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            nv0Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        nv0 nv0Var2 = nv0Var;
        return W(objArr, charSequence, charSequence2, charSequence3, i, charSequence5, nv0Var2);
    }

    public static Integer Z(int[] iArr) {
        k61.e(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int O = O(iArr);
        int i2 = 1;
        if (1 <= O) {
            while (true) {
                int i3 = iArr[i2];
                if (i < i3) {
                    i = i3;
                }
                if (i2 == O) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static Integer a0(int[] iArr) {
        k61.e(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int O = O(iArr);
        int i2 = 1;
        if (1 <= O) {
            while (true) {
                int i3 = iArr[i2];
                if (i > i3) {
                    i = i3;
                }
                if (i2 == O) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static char b0(char[] cArr) {
        k61.e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object c0(Object[] objArr) {
        k61.e(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final List d0(Object[] objArr, int i) {
        k61.e(objArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return l20.j();
        }
        int length = objArr.length;
        if (i >= length) {
            return i0(objArr);
        }
        if (i == 1) {
            return k20.d(objArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(objArr[i2]);
        }
        return arrayList;
    }

    public static final Collection e0(Object[] objArr, Collection collection) {
        k61.e(objArr, "<this>");
        k61.e(collection, "destination");
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    public static List f0(float[] fArr) {
        k61.e(fArr, "<this>");
        int length = fArr.length;
        return length != 0 ? length != 1 ? k0(fArr) : k20.d(Float.valueOf(fArr[0])) : l20.j();
    }

    public static List g0(int[] iArr) {
        k61.e(iArr, "<this>");
        int length = iArr.length;
        return length != 0 ? length != 1 ? l0(iArr) : k20.d(Integer.valueOf(iArr[0])) : l20.j();
    }

    public static List h0(long[] jArr) {
        k61.e(jArr, "<this>");
        int length = jArr.length;
        return length != 0 ? length != 1 ? m0(jArr) : k20.d(Long.valueOf(jArr[0])) : l20.j();
    }

    public static List i0(Object[] objArr) {
        k61.e(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? n0(objArr) : k20.d(objArr[0]) : l20.j();
    }

    public static List j0(boolean[] zArr) {
        k61.e(zArr, "<this>");
        int length = zArr.length;
        return length != 0 ? length != 1 ? o0(zArr) : k20.d(Boolean.valueOf(zArr[0])) : l20.j();
    }

    public static final List k0(float[] fArr) {
        k61.e(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static List l0(int[] iArr) {
        k61.e(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static final List m0(long[] jArr) {
        k61.e(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static List n0(Object[] objArr) {
        k61.e(objArr, "<this>");
        return new ArrayList(l20.g(objArr, false, 1, null));
    }

    public static final List o0(boolean[] zArr) {
        k61.e(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static Set p0(Object[] objArr) {
        k61.e(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? (Set) e0(objArr, new LinkedHashSet(nh1.e(objArr.length))) : vo2.c(objArr[0]) : wo2.d();
    }

    public static Iterable q0(final Object[] objArr) {
        k61.e(objArr, "<this>");
        return new w21(new lv0() { // from class: j8
            @Override // defpackage.lv0
            public final Object invoke() {
                Iterator r0;
                r0 = k8.r0(objArr);
                return r0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator r0(Object[] objArr) {
        return x7.a(objArr);
    }
}
