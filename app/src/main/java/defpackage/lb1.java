package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lb1 {
    public static final lb1 a;
    public static final jb1 b;

    static {
        lb1 lb1Var = new lb1();
        a = lb1Var;
        gm2.f("kotlinx.coroutines.fast.service.loader", true);
        b = lb1Var.a();
    }

    private lb1() {
    }

    private final jb1 a() {
        Object next;
        jb1 e;
        try {
            List r = wb2.r(wb2.b(ServiceLoader.load(kb1.class, kb1.class.getClassLoader()).iterator()));
            Iterator it = r.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int c = ((kb1) next).c();
                    do {
                        Object next2 = it.next();
                        int c2 = ((kb1) next2).c();
                        if (c < c2) {
                            next = next2;
                            c = c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            kb1 kb1Var = (kb1) next;
            if (kb1Var != null && (e = mb1.e(kb1Var, r)) != null) {
                return e;
            }
            mb1.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            mb1.b(th, null, 2, null);
            return null;
        }
    }
}
