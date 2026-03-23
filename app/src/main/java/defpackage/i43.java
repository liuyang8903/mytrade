package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract /* synthetic */ class i43 {
    public static void a(j43 j43Var, String str, Set set) {
        v11.e(str, "id");
        v11.e(set, "tags");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            j43Var.a(new h43((String) it.next(), str));
        }
    }
}
