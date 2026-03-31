package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class jk3 {
    public static void a(kk3 kk3Var, String str, Set set) {
        k61.e(str, "id");
        k61.e(set, "tags");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            kk3Var.a(new ik3((String) it.next(), str));
        }
    }
}
