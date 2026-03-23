package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class q10 extends p10 {
    public static Object A(List list) {
        v11.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(l10.j(list));
    }

    public static boolean B(Iterable iterable, lr0 lr0Var) {
        v11.e(iterable, "<this>");
        v11.e(lr0Var, "predicate");
        return v(iterable, lr0Var, false);
    }

    public static final boolean C(Collection collection, Iterable iterable) {
        v11.e(collection, "<this>");
        v11.e(iterable, "elements");
        return collection.retainAll(u(iterable));
    }

    public static boolean t(Collection collection, Iterable iterable) {
        v11.e(collection, "<this>");
        v11.e(iterable, "elements");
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

    public static final Collection u(Iterable iterable) {
        v11.e(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : t10.o0(iterable);
    }

    private static final boolean v(Iterable iterable, lr0 lr0Var, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) lr0Var.g(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    private static final boolean w(List list, lr0 lr0Var, boolean z) {
        int i;
        if (!(list instanceof RandomAccess)) {
            v11.c(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return v(qs2.b(list), lr0Var, z);
        }
        int j = l10.j(list);
        if (j >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (((Boolean) lr0Var.g(obj)).booleanValue() != z) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == j) {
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
        int j2 = l10.j(list);
        if (i > j2) {
            return true;
        }
        while (true) {
            list.remove(j2);
            if (j2 == i) {
                return true;
            }
            j2--;
        }
    }

    public static boolean x(Iterable iterable, lr0 lr0Var) {
        v11.e(iterable, "<this>");
        v11.e(lr0Var, "predicate");
        return v(iterable, lr0Var, true);
    }

    public static boolean y(List list, lr0 lr0Var) {
        v11.e(list, "<this>");
        v11.e(lr0Var, "predicate");
        return w(list, lr0Var, true);
    }

    public static Object z(List list) {
        v11.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }
}
