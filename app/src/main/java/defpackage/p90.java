package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class p90 {
    public static final void a(f90 f90Var, Throwable th) {
        Iterator it = o90.a().iterator();
        while (it.hasNext()) {
            try {
                ((n90) it.next()).u(f90Var, th);
            } catch (Throwable th2) {
                o90.b(q90.b(th, th2));
            }
        }
        try {
            nm0.a(th, new df0(f90Var));
        } catch (Throwable unused) {
        }
        o90.b(th);
    }
}
