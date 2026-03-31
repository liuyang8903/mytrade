package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ng1 {
    public static final ng1 a;
    public static final lg1 b;

    static {
        ng1 ng1Var = new ng1();
        a = ng1Var;
        ly2.f("kotlinx.coroutines.fast.service.loader", true);
        b = ng1Var.a();
    }

    private ng1() {
    }

    private final lg1 a() {
        Object next;
        lg1 e;
        try {
            List w = xm2.w(xm2.d(ServiceLoader.load(mg1.class, mg1.class.getClassLoader()).iterator()));
            Iterator it = w.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int c = ((mg1) next).c();
                    do {
                        Object next2 = it.next();
                        int c2 = ((mg1) next2).c();
                        if (c < c2) {
                            next = next2;
                            c = c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            mg1 mg1Var = (mg1) next;
            if (mg1Var != null && (e = og1.e(mg1Var, w)) != null) {
                return e;
            }
            og1.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            og1.b(th, null, 2, null);
            return null;
        }
    }
}
