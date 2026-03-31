package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class g80 {
    private final Set a = new CopyOnWriteArraySet();
    private volatile Context b;

    public final void a(ny1 ny1Var) {
        k61.e(ny1Var, "listener");
        Context context = this.b;
        if (context != null) {
            ny1Var.a(context);
        }
        this.a.add(ny1Var);
    }

    public final void b() {
        this.b = null;
    }

    public final void c(Context context) {
        k61.e(context, "context");
        this.b = context;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ny1) it.next()).a(context);
        }
    }
}
