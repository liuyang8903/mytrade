package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class l10 extends k10 {
    public static final Collection f(Object[] objArr, boolean z) {
        v11.e(objArr, "<this>");
        return new x7(objArr, z);
    }

    public static /* synthetic */ Collection g(Object[] objArr, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return f(objArr, z);
    }

    public static List h() {
        return yh0.m;
    }

    public static t11 i(Collection collection) {
        v11.e(collection, "<this>");
        return new t11(0, collection.size() - 1);
    }

    public static int j(List list) {
        v11.e(list, "<this>");
        return list.size() - 1;
    }

    public static List k(Object... objArr) {
        v11.e(objArr, "elements");
        return objArr.length > 0 ? l8.e(objArr) : h();
    }

    public static List l(Object... objArr) {
        v11.e(objArr, "elements");
        return n8.C(objArr);
    }

    public static List m(Object... objArr) {
        v11.e(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(f(objArr, true));
    }

    public static final List n(List list) {
        v11.e(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : k10.d(list.get(0)) : h();
    }

    public static void o() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void p() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
