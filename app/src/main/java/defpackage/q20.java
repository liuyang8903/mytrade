package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class q20 extends p20 {
    public static boolean A(Iterable iterable, nv0 nv0Var) {
        k61.e(iterable, "<this>");
        k61.e(nv0Var, "predicate");
        return y(iterable, nv0Var, true);
    }

    public static boolean B(List list, nv0 nv0Var) {
        k61.e(list, "<this>");
        k61.e(nv0Var, "predicate");
        return z(list, nv0Var, true);
    }

    public static Object C(List list) {
        k61.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    public static Object D(List list) {
        k61.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(l20.l(list));
    }

    public static Object E(List list) {
        k61.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(l20.l(list));
    }

    public static boolean F(Iterable iterable, nv0 nv0Var) {
        k61.e(iterable, "<this>");
        k61.e(nv0Var, "predicate");
        return y(iterable, nv0Var, false);
    }

    public static final boolean G(Collection collection, Iterable iterable) {
        k61.e(collection, "<this>");
        k61.e(iterable, "elements");
        return collection.retainAll(x(iterable));
    }

    public static boolean w(Collection collection, Iterable iterable) {
        k61.e(collection, "<this>");
        k61.e(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static final Collection x(Iterable iterable) {
        k61.e(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : t20.v0(iterable);
    }

    private static final boolean y(Iterable iterable, nv0 nv0Var, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) nv0Var.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    private static final boolean z(List list, nv0 nv0Var, boolean z) {
        int i;
        if (!(list instanceof RandomAccess)) {
            k61.c(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return y(j53.b(list), nv0Var, z);
        }
        int l = l20.l(list);
        if (l >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (((Boolean) nv0Var.invoke(obj)).booleanValue() != z) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == l) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int l2 = l20.l(list);
        if (i > l2) {
            return true;
        }
        while (true) {
            list.remove(l2);
            if (l2 == i) {
                return true;
            }
            l2--;
        }
    }
}
