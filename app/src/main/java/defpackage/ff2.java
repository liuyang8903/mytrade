package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ff2 implements t3, rb3 {
    private final Set a = new HashSet();
    private boolean b = false;

    public void a() {
        s13.a();
        this.b = true;
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }
}
