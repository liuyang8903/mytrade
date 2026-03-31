package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class u3 {
    public static final Set a(Set set) {
        k61.e(set, "set");
        Set unmodifiableSet = Collections.unmodifiableSet(j20.A0(set));
        k61.d(unmodifiableSet, "unmodifiableSet(set.toSet())");
        return unmodifiableSet;
    }

    public static final Map b(Map map) {
        k61.e(map, "map");
        Map unmodifiableMap = Collections.unmodifiableMap(map);
        k61.d(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }
}
