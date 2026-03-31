package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class xk {
    protected final String a;
    protected final Map b;

    public xk(String str) {
        this(str, null);
    }

    public xk(String str, Map map) {
        this.a = str;
        if (map == null) {
            this.b = new HashMap();
        } else {
            this.b = map;
        }
    }
}
