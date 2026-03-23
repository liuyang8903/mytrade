package defpackage;

import defpackage.w72;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sl0 extends w72 {
    private final HashMap q = new HashMap();

    public boolean contains(Object obj) {
        return this.q.containsKey(obj);
    }

    @Override // defpackage.w72
    protected w72.c f(Object obj) {
        return (w72.c) this.q.get(obj);
    }

    @Override // defpackage.w72
    public Object l(Object obj, Object obj2) {
        w72.c f = f(obj);
        if (f != null) {
            return f.n;
        }
        this.q.put(obj, k(obj, obj2));
        return null;
    }

    @Override // defpackage.w72
    public Object m(Object obj) {
        Object m = super.m(obj);
        this.q.remove(obj);
        return m;
    }

    public Map.Entry o(Object obj) {
        if (contains(obj)) {
            return ((w72.c) this.q.get(obj)).p;
        }
        return null;
    }
}
