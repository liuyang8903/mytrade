package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class ts2 implements ss2 {
    private final Map b = new LinkedHashMap();

    @Override // defpackage.ss2
    public /* synthetic */ qs2 a(aj3 aj3Var) {
        return rs2.a(this, aj3Var);
    }

    @Override // defpackage.ss2
    public qs2 b(uh3 uh3Var) {
        k61.e(uh3Var, "id");
        Map map = this.b;
        Object obj = map.get(uh3Var);
        if (obj == null) {
            obj = new qs2(uh3Var);
            map.put(uh3Var, obj);
        }
        return (qs2) obj;
    }

    @Override // defpackage.ss2
    public qs2 c(uh3 uh3Var) {
        k61.e(uh3Var, "id");
        return (qs2) this.b.remove(uh3Var);
    }

    @Override // defpackage.ss2
    public boolean d(uh3 uh3Var) {
        k61.e(uh3Var, "id");
        return this.b.containsKey(uh3Var);
    }

    @Override // defpackage.ss2
    public List remove(String str) {
        k61.e(str, "workSpecId");
        Map map = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (k61.a(((uh3) entry.getKey()).b(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.b.remove((uh3) it.next());
        }
        return j20.v0(linkedHashMap.values());
    }
}
