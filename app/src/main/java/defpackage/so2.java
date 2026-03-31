package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class so2 {
    private final List a;

    private so2(int i) {
        this.a = new ArrayList(i);
    }

    public static so2 c(int i) {
        return new so2(i);
    }

    public so2 a(Object obj) {
        this.a.add(a52.c(obj, "Set contributions cannot be null"));
        return this;
    }

    public Set b() {
        return this.a.isEmpty() ? Collections.EMPTY_SET : this.a.size() == 1 ? Collections.singleton(this.a.get(0)) : Collections.unmodifiableSet(new HashSet(this.a));
    }
}
