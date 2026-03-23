package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class r10 extends q10 {
    public static List G(List list) {
        v11.e(list, "<this>");
        return new o52(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int H(List list, int i) {
        if (i >= 0 && i <= l10.j(list)) {
            return l10.j(list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new t11(0, l10.j(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int I(List list, int i) {
        return l10.j(list) - i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int J(List list, int i) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new t11(0, list.size()) + "].");
    }
}
