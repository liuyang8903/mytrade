package defpackage;

import defpackage.j61;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ec1 implements dc1 {
    ec1() {
    }

    static j61.b d(Object obj, long j) {
        return (j61.b) n83.z(obj, j);
    }

    @Override // defpackage.dc1
    public void a(Object obj, Object obj2, long j) {
        j61.b d = d(obj, j);
        j61.b d2 = d(obj2, j);
        int size = d.size();
        int size2 = d2.size();
        if (size > 0 && size2 > 0) {
            if (!d.i0()) {
                d = d.A(size2 + size);
            }
            d.addAll(d2);
        }
        if (size > 0) {
            d2 = d;
        }
        n83.O(obj, j, d2);
    }

    @Override // defpackage.dc1
    public void b(Object obj, long j) {
        d(obj, j).u();
    }

    @Override // defpackage.dc1
    public List c(Object obj, long j) {
        j61.b d = d(obj, j);
        if (d.i0()) {
            return d;
        }
        int size = d.size();
        j61.b A = d.A(size == 0 ? 10 : size * 2);
        n83.O(obj, j, A);
        return A;
    }
}
