package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class g50 implements vb2 {
    private final AtomicReference a;

    public g50(vb2 vb2Var) {
        v11.e(vb2Var, "sequence");
        this.a = new AtomicReference(vb2Var);
    }

    @Override // defpackage.vb2
    public Iterator iterator() {
        vb2 vb2Var = (vb2) this.a.getAndSet(null);
        if (vb2Var != null) {
            return vb2Var.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
