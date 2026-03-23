package androidx.work;

import androidx.work.b;
import defpackage.v11;
import defpackage.y01;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class OverwritingInputMerger extends y01 {
    @Override // defpackage.y01
    public b a(List list) {
        v11.e(list, "inputs");
        b.a aVar = new b.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(((b) it.next()).e());
        }
        aVar.d(linkedHashMap);
        return aVar.a();
    }
}
