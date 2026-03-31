package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class o4 {
    private final String a;
    private final Map b;

    public o4(String str) {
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

    public o4(String str, Map map) {
        this.a = str;
        if (map == null) {
            this.b = new HashMap();
        } else {
            this.b = map;
        }
    }
}
