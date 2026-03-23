package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class k52 implements a4, zx2 {
    private final Set a = new HashSet();
    private boolean b = false;

    public void a() {
        jp2.a();
        this.b = true;
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
    }
}
