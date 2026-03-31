package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class r54 implements Comparator {
    r54() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        e64 e64Var = (e64) obj;
        e64 e64Var2 = (e64) obj2;
        q54 q54Var = new q54(e64Var);
        q54 q54Var2 = new q54(e64Var2);
        while (q54Var.hasNext() && q54Var2.hasNext()) {
            int compareTo = Integer.valueOf(q54Var.a() & 255).compareTo(Integer.valueOf(q54Var2.a() & 255));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.valueOf(e64Var.f()).compareTo(Integer.valueOf(e64Var2.f()));
    }
}
