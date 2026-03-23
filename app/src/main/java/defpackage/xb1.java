package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xb1 {
    private final Map a;

    private xb1(int i) {
        this.a = s90.b(i);
    }

    public static xb1 b(int i) {
        return new xb1(i);
    }

    public Map a() {
        return this.a.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.a);
    }

    public xb1 c(Object obj, Object obj2) {
        this.a.put(obj, obj2);
        return this;
    }
}
