package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class n8 extends l8 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Iterable, f41 {
        final /* synthetic */ Object[] m;

        public a(Object[] objArr) {
            this.m = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return a8.a(this.m);
        }
    }

    public static final boolean A(Object[] objArr, Object obj) {
        v11.e(objArr, "<this>");
        return I(objArr, obj) >= 0;
    }

    public static List B(Object[] objArr, int i) {
        v11.e(objArr, "<this>");
        if (i >= 0) {
            return T(objArr, z22.a(objArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static List C(Object[] objArr) {
        v11.e(objArr, "<this>");
        return (List) D(objArr, new ArrayList());
    }

    public static final Collection D(Object[] objArr, Collection collection) {
        v11.e(objArr, "<this>");
        v11.e(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static final int E(int[] iArr) {
        v11.e(iArr, "<this>");
        return iArr.length - 1;
    }

    public static final int F(Object[] objArr) {
        v11.e(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Object G(Object[] objArr, int i) {
        v11.e(objArr, "<this>");
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static final int H(int[] iArr, int i) {
        v11.e(iArr, "<this>");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static int I(Object[] objArr, Object obj) {
        v11.e(objArr, "<this>");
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
            if (v11.a(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final Appendable J(byte[] bArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var) {
        v11.e(bArr, "<this>");
        v11.e(appendable, "buffer");
        v11.e(charSequence, "separator");
        v11.e(charSequence2, "prefix");
        v11.e(charSequence3, "postfix");
        v11.e(charSequence4, "truncated");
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
            if (lr0Var != null) {
                appendable.append((CharSequence) lr0Var.g(Byte.valueOf(b)));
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

    public static final Appendable K(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var) {
        v11.e(objArr, "<this>");
        v11.e(appendable, "buffer");
        v11.e(charSequence, "separator");
        v11.e(charSequence2, "prefix");
        v11.e(charSequence3, "postfix");
        v11.e(charSequence4, "truncated");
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
            yi2.a(appendable, obj, lr0Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String L(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var) {
        v11.e(bArr, "<this>");
        v11.e(charSequence, "separator");
        v11.e(charSequence2, "prefix");
        v11.e(charSequence3, "postfix");
        v11.e(charSequence4, "truncated");
        return ((StringBuilder) J(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, lr0Var)).toString();
    }

    public static final String M(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var) {
        v11.e(objArr, "<this>");
        v11.e(charSequence, "separator");
        v11.e(charSequence2, "prefix");
        v11.e(charSequence3, "postfix");
        v11.e(charSequence4, "truncated");
        return ((StringBuilder) K(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, lr0Var)).toString();
    }

    public static /* synthetic */ String N(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var, int i2, Object obj) {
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
            lr0Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        lr0 lr0Var2 = lr0Var;
        return L(bArr, charSequence, charSequence2, charSequence3, i, charSequence5, lr0Var2);
    }

    public static /* synthetic */ String O(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var, int i2, Object obj) {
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
            lr0Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        lr0 lr0Var2 = lr0Var;
        return M(objArr, charSequence, charSequence2, charSequence3, i, charSequence5, lr0Var2);
    }

    public static Integer P(int[] iArr) {
        v11.e(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int E = E(iArr);
        int i2 = 1;
        if (1 <= E) {
            while (true) {
                int i3 = iArr[i2];
                if (i < i3) {
                    i = i3;
                }
                if (i2 == E) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static Integer Q(int[] iArr) {
        v11.e(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int E = E(iArr);
        int i2 = 1;
        if (1 <= E) {
            while (true) {
                int i3 = iArr[i2];
                if (i > i3) {
                    i = i3;
                }
                if (i2 == E) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static char R(char[] cArr) {
        v11.e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object S(Object[] objArr) {
        v11.e(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final List T(Object[] objArr, int i) {
        v11.e(objArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return l10.h();
        }
        int length = objArr.length;
        if (i >= length) {
            return Y(objArr);
        }
        if (i == 1) {
            return k10.d(objArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(objArr[i2]);
        }
        return arrayList;
    }

    public static final Collection U(Object[] objArr, Collection collection) {
        v11.e(objArr, "<this>");
        v11.e(collection, "destination");
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    public static List V(float[] fArr) {
        v11.e(fArr, "<this>");
        int length = fArr.length;
        return length != 0 ? length != 1 ? a0(fArr) : k10.d(Float.valueOf(fArr[0])) : l10.h();
    }

    public static List W(int[] iArr) {
        v11.e(iArr, "<this>");
        int length = iArr.length;
        return length != 0 ? length != 1 ? b0(iArr) : k10.d(Integer.valueOf(iArr[0])) : l10.h();
    }

    public static List X(long[] jArr) {
        v11.e(jArr, "<this>");
        int length = jArr.length;
        return length != 0 ? length != 1 ? c0(jArr) : k10.d(Long.valueOf(jArr[0])) : l10.h();
    }

    public static List Y(Object[] objArr) {
        v11.e(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? d0(objArr) : k10.d(objArr[0]) : l10.h();
    }

    public static List Z(boolean[] zArr) {
        v11.e(zArr, "<this>");
        int length = zArr.length;
        return length != 0 ? length != 1 ? e0(zArr) : k10.d(Boolean.valueOf(zArr[0])) : l10.h();
    }

    public static final List a0(float[] fArr) {
        v11.e(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static List b0(int[] iArr) {
        v11.e(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static final List c0(long[] jArr) {
        v11.e(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static final List d0(Object[] objArr) {
        v11.e(objArr, "<this>");
        return new ArrayList(l10.g(objArr, false, 1, null));
    }

    public static final List e0(boolean[] zArr) {
        v11.e(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static final Set f0(Object[] objArr) {
        v11.e(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? (Set) U(objArr, new LinkedHashSet(fc1.e(objArr.length))) : td2.c(objArr[0]) : ud2.d();
    }

    public static Iterable g0(final Object[] objArr) {
        v11.e(objArr, "<this>");
        return new ny0(new jr0() { // from class: m8
            @Override // defpackage.jr0
            public final Object b() {
                Iterator h0;
                h0 = n8.h0(objArr);
                return h0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator h0(Object[] objArr) {
        return a8.a(objArr);
    }

    public static Iterable y(Object[] objArr) {
        v11.e(objArr, "<this>");
        return objArr.length == 0 ? l10.h() : new a(objArr);
    }

    public static boolean z(int[] iArr, int i) {
        v11.e(iArr, "<this>");
        return H(iArr, i) >= 0;
    }
}
