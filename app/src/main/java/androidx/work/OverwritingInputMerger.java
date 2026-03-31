package androidx.work;

import androidx.work.b;
import defpackage.j51;
import defpackage.k61;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class OverwritingInputMerger extends j51 {
    @Override // defpackage.j51
    public b a(List list) {
        k61.e(list, "inputs");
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
