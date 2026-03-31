package defpackage;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class yk0 {
    private static final String a = ge1.i("EnqueueRunnable");

    public static boolean a(vg3 vg3Var) {
        hi3 j = vg3Var.j();
        WorkDatabase r = j.r();
        r.h();
        try {
            zk0.a(r, j.k(), vg3Var);
            boolean e = e(vg3Var);
            r.P();
            return e;
        } finally {
            r.p();
        }
    }

    public static void b(vg3 vg3Var) {
        if (!vg3Var.k()) {
            if (a(vg3Var)) {
                f(vg3Var);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + vg3Var + ")");
        }
    }

    private static boolean c(vg3 vg3Var) {
        boolean d = d(vg3Var.j(), vg3Var.i(), (String[]) vg3.o(vg3Var).toArray(new String[0]), vg3Var.g(), vg3Var.e());
        vg3Var.n();
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean d(defpackage.hi3 r18, java.util.List r19, java.lang.String[] r20, java.lang.String r21, defpackage.in0 r22) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk0.d(hi3, java.util.List, java.lang.String[], java.lang.String, in0):boolean");
    }

    private static boolean e(vg3 vg3Var) {
        List<vg3> h = vg3Var.h();
        boolean z = false;
        if (h != null) {
            for (vg3 vg3Var2 : h) {
                if (vg3Var2.m()) {
                    ge1.e().k(a, "Already enqueued work ids (" + TextUtils.join(", ", vg3Var2.f()) + ")");
                } else {
                    z |= e(vg3Var2);
                }
            }
        }
        return c(vg3Var) | z;
    }

    public static void f(vg3 vg3Var) {
        hi3 j = vg3Var.j();
        a.f(j.k(), j.r(), j.p());
    }
}
