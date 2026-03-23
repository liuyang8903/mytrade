package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class bg2 extends gi1 {
    private final AtomicBoolean l = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(yp1 yp1Var, Object obj) {
        if (this.l.compareAndSet(true, false)) {
            yp1Var.d(obj);
        }
    }

    @Override // androidx.lifecycle.q
    public void j(p61 p61Var, final yp1 yp1Var) {
        super.j(p61Var, new yp1() { // from class: ag2
            @Override // defpackage.yp1
            public final void d(Object obj) {
                bg2.this.s(yp1Var, obj);
            }
        });
    }

    @Override // defpackage.gi1, androidx.lifecycle.q
    public void q(Object obj) {
        this.l.set(true);
        super.q(obj);
    }
}
