package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class fk {
    protected final String a;
    protected final Map b;

    public fk(String str) {
        this(str, null);
    }

    public fk(String str, Map map) {
        this.a = str;
        if (map == null) {
            this.b = new HashMap();
        } else {
            this.b = map;
        }
    }
}
