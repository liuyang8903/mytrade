package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class gc1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        boolean a(Object obj);
    }

    public static void a(List list, a aVar) {
        int i = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (obj == null || aVar.a(obj)) {
                list.remove(i);
            } else {
                i++;
            }
        }
    }
}
