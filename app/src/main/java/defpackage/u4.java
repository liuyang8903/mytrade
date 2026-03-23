package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class u4 {
    private final String a;
    private final Map b;

    public u4(String str) {
        this(str, null);
    }

    public Map a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "AnalyticsEvent{name='" + this.a + "', extra=" + this.b + '}';
    }

    public u4(String str, Map map) {
        this.a = str;
        if (map == null) {
            this.b = new HashMap();
        } else {
            this.b = map;
        }
    }
}
