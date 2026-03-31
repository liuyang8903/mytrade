package defpackage;

import defpackage.mi2;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class mo0 extends mi2 {
    private final HashMap q = new HashMap();

    public boolean contains(Object obj) {
        return this.q.containsKey(obj);
    }

    @Override // defpackage.mi2
    protected mi2.c d(Object obj) {
        return (mi2.c) this.q.get(obj);
    }

    @Override // defpackage.mi2
    public Object k(Object obj, Object obj2) {
        mi2.c d = d(obj);
        if (d != null) {
            return d.n;
        }
        this.q.put(obj, i(obj, obj2));
        return null;
    }

    @Override // defpackage.mi2
    public Object m(Object obj) {
        Object m = super.m(obj);
        this.q.remove(obj);
        return m;
    }

    public Map.Entry n(Object obj) {
        if (contains(obj)) {
            return ((mi2.c) this.q.get(obj)).p;
        }
        return null;
    }
}
