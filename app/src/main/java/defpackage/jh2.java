package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class jh2 implements ih2 {
    private final Map b = new LinkedHashMap();

    @Override // defpackage.ih2
    public /* synthetic */ gh2 a(a43 a43Var) {
        return hh2.a(this, a43Var);
    }

    @Override // defpackage.ih2
    public gh2 b(x23 x23Var) {
        v11.e(x23Var, "id");
        Map map = this.b;
        Object obj = map.get(x23Var);
        if (obj == null) {
            obj = new gh2(x23Var);
            map.put(x23Var, obj);
        }
        return (gh2) obj;
    }

    @Override // defpackage.ih2
    public gh2 c(x23 x23Var) {
        v11.e(x23Var, "id");
        return (gh2) this.b.remove(x23Var);
    }

    @Override // defpackage.ih2
    public boolean d(x23 x23Var) {
        v11.e(x23Var, "id");
        return this.b.containsKey(x23Var);
    }

    @Override // defpackage.ih2
    public List remove(String str) {
        v11.e(str, "workSpecId");
        Map map = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (v11.a(((x23) entry.getKey()).b(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.b.remove((x23) it.next());
        }
        return j10.o0(linkedHashMap.values());
    }
}
