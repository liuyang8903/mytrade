package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class t10 extends s10 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements vb2 {
        final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // defpackage.vb2
        public Iterator iterator() {
            return this.a.iterator();
        }
    }

    public static vb2 L(Iterable iterable) {
        v11.e(iterable, "<this>");
        return new a(iterable);
    }

    public static boolean M(Iterable iterable, Object obj) {
        v11.e(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : S(iterable, obj) >= 0;
    }

    public static final Object N(Iterable iterable) {
        v11.e(iterable, "<this>");
        if (iterable instanceof List) {
            return O((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object O(List list) {
        v11.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object P(Iterable iterable) {
        v11.e(iterable, "<this>");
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

    public static Object Q(List list) {
        v11.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object R(List list, int i) {
        v11.e(list, "<this>");
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static final int S(Iterable iterable, Object obj) {
        v11.e(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                l10.p();
            }
            if (v11.a(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static Set T(Iterable iterable, Iterable iterable2) {
        v11.e(iterable, "<this>");
        v11.e(iterable2, "other");
        Set s0 = s0(iterable);
        q10.C(s0, iterable2);
        return s0;
    }

    public static final Appendable U(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var) {
        v11.e(iterable, "<this>");
        v11.e(appendable, "buffer");
        v11.e(charSequence, "separator");
        v11.e(charSequence2, "prefix");
        v11.e(charSequence3, "postfix");
        v11.e(charSequence4, "truncated");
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
            yi2.a(appendable, obj, lr0Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String W(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var) {
        v11.e(iterable, "<this>");
        v11.e(charSequence, "separator");
        v11.e(charSequence2, "prefix");
        v11.e(charSequence3, "postfix");
        v11.e(charSequence4, "truncated");
        return ((StringBuilder) U(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, lr0Var)).toString();
    }

    public static /* synthetic */ String X(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, lr0 lr0Var, int i2, Object obj) {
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
        return W(iterable, charSequence, charSequence2, charSequence3, i, charSequence5, lr0Var2);
    }

    public static Object Y(List list) {
        v11.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(l10.j(list));
    }

    public static Object Z(List list) {
        v11.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable a0(Iterable iterable) {
        v11.e(iterable, "<this>");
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

    public static Comparable b0(Iterable iterable) {
        v11.e(iterable, "<this>");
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

    public static List c0(Collection collection, Iterable iterable) {
        v11.e(collection, "<this>");
        v11.e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            q10.t(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List d0(Collection collection, Object obj) {
        v11.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List e0(Iterable iterable) {
        v11.e(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return o0(iterable);
        }
        List q0 = q0(iterable);
        s10.K(q0);
        return q0;
    }

    public static Object f0(Iterable iterable) {
        v11.e(iterable, "<this>");
        if (iterable instanceof List) {
            return g0((List) iterable);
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

    public static final Object g0(List list) {
        v11.e(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static List h0(Iterable iterable) {
        v11.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List q0 = q0(iterable);
            p10.r(q0);
            return q0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return o0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        l8.s((Comparable[]) array);
        return l8.e(array);
    }

    public static List i0(Iterable iterable, int i) {
        v11.e(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return l10.h();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return o0(iterable);
            }
            if (i == 1) {
                return k10.d(N(iterable));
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
        return l10.n(arrayList);
    }

    public static boolean[] j0(Collection collection) {
        v11.e(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = ((Boolean) it.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    public static final Collection k0(Iterable iterable, Collection collection) {
        v11.e(iterable, "<this>");
        v11.e(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static float[] l0(Collection collection) {
        v11.e(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = ((Number) it.next()).floatValue();
            i++;
        }
        return fArr;
    }

    public static HashSet m0(Iterable iterable) {
        v11.e(iterable, "<this>");
        return (HashSet) k0(iterable, new HashSet(fc1.e(m10.q(iterable, 12))));
    }

    public static int[] n0(Collection collection) {
        v11.e(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List o0(Iterable iterable) {
        v11.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return l10.n(q0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return l10.h();
        }
        if (size != 1) {
            return r0(collection);
        }
        return k10.d(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static long[] p0(Collection collection) {
        v11.e(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Number) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    public static final List q0(Iterable iterable) {
        v11.e(iterable, "<this>");
        return iterable instanceof Collection ? r0((Collection) iterable) : (List) k0(iterable, new ArrayList());
    }

    public static List r0(Collection collection) {
        v11.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set s0(Iterable iterable) {
        v11.e(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) k0(iterable, new LinkedHashSet());
    }

    public static Set t0(Iterable iterable) {
        v11.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return ud2.f((Set) k0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return ud2.d();
        }
        if (size != 1) {
            return (Set) k0(iterable, new LinkedHashSet(fc1.e(collection.size())));
        }
        return td2.c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static List u0(Iterable iterable, Iterable iterable2) {
        v11.e(iterable, "<this>");
        v11.e(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(m10.q(iterable, 10), m10.q(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(ms2.a(it.next(), it2.next()));
        }
        return arrayList;
    }
}
