package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ah1 {
    private final Map a;

    private ah1(int i) {
        this.a = hb0.b(i);
    }

    public static ah1 b(int i) {
        return new ah1(i);
    }

    public Map a() {
        return this.a.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.a);
    }

    public ah1 c(Object obj, Object obj2) {
        this.a.put(obj, obj2);
        return this;
    }
}
