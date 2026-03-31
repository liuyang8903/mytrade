package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class l20 extends k20 {
    public static final Collection f(Object[] objArr, boolean z) {
        k61.e(objArr, "<this>");
        return new u7(objArr, z);
    }

    public static /* synthetic */ Collection g(Object[] objArr, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return f(objArr, z);
    }

    public static final int h(List list, Comparable comparable, int i, int i2) {
        k61.e(list, "<this>");
        q(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int a = m30.a((Comparable) list.get(i4), comparable);
            if (a < 0) {
                i = i4 + 1;
            } else {
                if (a <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    public static /* synthetic */ int i(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return h(list, comparable, i, i2);
    }

    public static List j() {
        return lk0.m;
    }

    public static e61 k(Collection collection) {
        k61.e(collection, "<this>");
        return new e61(0, collection.size() - 1);
    }

    public static int l(List list) {
        k61.e(list, "<this>");
        return list.size() - 1;
    }

    public static List m(Object... objArr) {
        k61.e(objArr, "elements");
        return objArr.length > 0 ? i8.e(objArr) : j();
    }

    public static List n(Object... objArr) {
        k61.e(objArr, "elements");
        return k8.M(objArr);
    }

    public static List o(Object... objArr) {
        k61.e(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(f(objArr, true));
    }

    public static final List p(List list) {
        k61.e(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : k20.d(list.get(0)) : j();
    }

    private static final void q(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    public static void r() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void s() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
