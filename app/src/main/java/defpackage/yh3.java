package defpackage;

import defpackage.gx2;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yh3 {
    private final Executor a;
    private final em0 b;
    private final xi3 c;
    private final gx2 d;

    yh3(Executor executor, em0 em0Var, xi3 xi3Var, gx2 gx2Var) {
        this.a = executor;
        this.b = em0Var;
        this.c = xi3Var;
        this.d = gx2Var;
    }

    public static /* synthetic */ Object a(yh3 yh3Var) {
        Iterator it = yh3Var.b.G().iterator();
        while (it.hasNext()) {
            yh3Var.c.a((p43) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: wh3
            @Override // java.lang.Runnable
            public final void run() {
                r0.d.e(new gx2.a() { // from class: xh3
                    @Override // gx2.a
                    public final Object h() {
                        return yh3.a(yh3.this);
                    }
                });
            }
        });
    }
}
