package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class r20 extends q20 {
    public static List K(List list) {
        k61.e(list, "<this>");
        return new jf2(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int L(List list, int i) {
        if (i >= 0 && i <= l20.l(list)) {
            return l20.l(list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new e61(0, l20.l(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int M(List list, int i) {
        return l20.l(list) - i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int N(List list, int i) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new e61(0, list.size()) + "].");
    }
}
