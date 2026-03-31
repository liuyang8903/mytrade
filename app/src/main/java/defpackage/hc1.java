package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class hc1 {
    public static Object a(List list, Class cls) {
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (cls.isInstance(obj2)) {
                    obj = obj2;
                }
            }
        }
        return obj;
    }
}
