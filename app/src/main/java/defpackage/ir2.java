package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ir2 extends ho1 {
    private final AtomicBoolean l = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(zx1 zx1Var, Object obj) {
        if (this.l.compareAndSet(true, false)) {
            zx1Var.d(obj);
        }
    }

    @Override // androidx.lifecycle.q
    public void j(ob1 ob1Var, final zx1 zx1Var) {
        super.j(ob1Var, new zx1() { // from class: hr2
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ir2.this.s(zx1Var, obj);
            }
        });
    }

    @Override // defpackage.ho1, androidx.lifecycle.q
    public void q(Object obj) {
        this.l.set(true);
        super.q(obj);
    }
}
