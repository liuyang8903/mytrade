package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class f80 {
    public static final void a(z70 z70Var, Throwable th) {
        Iterator it = e80.a().iterator();
        while (it.hasNext()) {
            try {
                ((d80) it.next()).q(z70Var, th);
            } catch (Throwable th2) {
                e80.b(g80.b(th, th2));
            }
        }
        try {
            ak0.a(th, new bd0(z70Var));
        } catch (Throwable unused) {
        }
        e80.b(th);
    }
}
