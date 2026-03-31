package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class t20 extends s20 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements um2 {
        final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // defpackage.um2
        public Iterator iterator() {
            return this.a.iterator();
        }
    }

    public static Set A0(Iterable iterable) {
        k61.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return wo2.f((Set) r0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return wo2.d();
        }
        if (size != 1) {
            return (Set) r0(iterable, new LinkedHashSet(nh1.e(collection.size())));
        }
        return vo2.c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static List B0(Iterable iterable, Iterable iterable2) {
        k61.e(iterable, "<this>");
        k61.e(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(m20.t(iterable, 10), m20.t(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(f53.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static um2 P(Iterable iterable) {
        k61.e(iterable, "<this>");
        return new a(iterable);
    }

    public static boolean Q(Iterable iterable, Object obj) {
        k61.e(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : X(iterable, obj) >= 0;
    }

    public static List R(Iterable iterable, int i) {
        ArrayList arrayList;
        k61.e(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return v0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i;
            if (size <= 0) {
                return l20.j();
            }
            if (size == 1) {
                return k20.d(d0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i < size2) {
                        arrayList.add(list.get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (Object obj : iterable) {
            if (i2 >= i) {
                arrayList.add(obj);
            } else {
                i2++;
            }
        }
        return l20.p(arrayList);
    }

    public static final Object S(Iterable iterable) {
        k61.e(iterable, "<this>");
        if (iterable instanceof List) {
            return T((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object T(List list) {
        k61.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object U(Iterable iterable) {
        k61.e(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object V(List list) {
        k61.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object W(List list, int i) {
        k61.e(list, "<this>");
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static final int X(Iterable iterable, Object obj) {
        k61.e(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                l20.s();
            }
            if (k61.a(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static Set Y(Iterable iterable, Iterable iterable2) {
        k61.e(iterable, "<this>");
        k61.e(iterable2, "other");
        Set z0 = z0(iterable);
        q20.G(z0, iterable2);
        return z0;
    }

    public static final Appendable Z(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var) {
        k61.e(iterable, "<this>");
        k61.e(appendable, "buffer");
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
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

    public static final String b0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var) {
        k61.e(iterable, "<this>");
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        return ((StringBuilder) Z(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, nv0Var)).toString();
    }

    public static /* synthetic */ String c0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var, int i2, Object obj) {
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
        return b0(iterable, charSequence, charSequence2, charSequence3, i, charSequence5, nv0Var2);
    }

    public static final Object d0(Iterable iterable) {
        k61.e(iterable, "<this>");
        if (iterable instanceof List) {
            return e0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object e0(List list) {
        k61.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(l20.l(list));
    }

    public static Object f0(List list) {
        k61.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable g0(Iterable iterable) {
        k61.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable h0(Iterable iterable) {
        k61.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static List i0(Collection collection, Iterable iterable) {
        k61.e(collection, "<this>");
        k61.e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            q20.w(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List j0(Collection collection, Object obj) {
        k61.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List k0(Iterable iterable) {
        k61.e(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return v0(iterable);
        }
        List x0 = x0(iterable);
        s20.O(x0);
        return x0;
    }

    public static Object l0(Iterable iterable) {
        k61.e(iterable, "<this>");
        if (iterable instanceof List) {
            return m0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final Object m0(List list) {
        k61.e(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static List n0(Iterable iterable) {
        k61.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List x0 = x0(iterable);
            p20.u(x0);
            return x0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return v0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        i8.B((Comparable[]) array);
        return i8.e(array);
    }

    public static List o0(Iterable iterable, Comparator comparator) {
        k61.e(iterable, "<this>");
        k61.e(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List x0 = x0(iterable);
            p20.v(x0, comparator);
            return x0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return v0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        i8.C(array, comparator);
        return i8.e(array);
    }

    public static List p0(Iterable iterable, int i) {
        k61.e(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return l20.j();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return v0(iterable);
            }
            if (i == 1) {
                return k20.d(S(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return l20.p(arrayList);
    }

    public static boolean[] q0(Collection collection) {
        k61.e(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = ((Boolean) it.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    public static final Collection r0(Iterable iterable, Collection collection) {
        k61.e(iterable, "<this>");
        k61.e(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static float[] s0(Collection collection) {
        k61.e(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = ((Number) it.next()).floatValue();
            i++;
        }
        return fArr;
    }

    public static HashSet t0(Iterable iterable) {
        k61.e(iterable, "<this>");
        return (HashSet) r0(iterable, new HashSet(nh1.e(m20.t(iterable, 12))));
    }

    public static int[] u0(Collection collection) {
        k61.e(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List v0(Iterable iterable) {
        k61.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return l20.p(x0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return l20.j();
        }
        if (size != 1) {
            return y0(collection);
        }
        return k20.d(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static long[] w0(Collection collection) {
        k61.e(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Number) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    public static final List x0(Iterable iterable) {
        k61.e(iterable, "<this>");
        return iterable instanceof Collection ? y0((Collection) iterable) : (List) r0(iterable, new ArrayList());
    }

    public static List y0(Collection collection) {
        k61.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set z0(Iterable iterable) {
        k61.e(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) r0(iterable, new LinkedHashSet());
    }
}
