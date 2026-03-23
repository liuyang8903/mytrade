package defpackage;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class li0 {
    private static final String a = e91.i("EnqueueRunnable");

    public static boolean a(p23 p23Var) {
        l33 j = p23Var.j();
        WorkDatabase r = j.r();
        r.e();
        try {
            mi0.a(r, j.k(), p23Var);
            boolean e = e(p23Var);
            r.D();
            return e;
        } finally {
            r.i();
        }
    }

    public static void b(p23 p23Var) {
        if (!p23Var.k()) {
            if (a(p23Var)) {
                f(p23Var);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + p23Var + ")");
        }
    }

    private static boolean c(p23 p23Var) {
        boolean d = d(p23Var.j(), p23Var.i(), (String[]) p23.o(p23Var).toArray(new String[0]), p23Var.g(), p23Var.e());
        p23Var.n();
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean d(defpackage.l33 r18, java.util.List r19, java.lang.String[] r20, java.lang.String r21, defpackage.uk0 r22) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li0.d(l33, java.util.List, java.lang.String[], java.lang.String, uk0):boolean");
    }

    private static boolean e(p23 p23Var) {
        List<p23> h = p23Var.h();
        boolean z = false;
        if (h != null) {
            for (p23 p23Var2 : h) {
                if (p23Var2.m()) {
                    e91.e().k(a, "Already enqueued work ids (" + TextUtils.join(", ", p23Var2.f()) + ")");
                } else {
                    z |= e(p23Var2);
                }
            }
        }
        return c(p23Var) | z;
    }

    public static void f(p23 p23Var) {
        l33 j = p23Var.j();
        a.f(j.k(), j.r(), j.p());
    }
}
