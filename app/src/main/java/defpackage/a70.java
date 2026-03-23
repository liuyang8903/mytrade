package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a70 {
    private final Set a = new CopyOnWriteArraySet();
    private volatile Context b;

    public final void a(mq1 mq1Var) {
        v11.e(mq1Var, "listener");
        Context context = this.b;
        if (context != null) {
            mq1Var.a(context);
        }
        this.a.add(mq1Var);
    }

    public final void b() {
        this.b = null;
    }

    public final void c(Context context) {
        v11.e(context, "context");
        this.b = context;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((mq1) it.next()).a(context);
        }
    }
}
