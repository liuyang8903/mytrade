package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class n60 implements um2 {
    private final AtomicReference a;

    public n60(um2 um2Var) {
        k61.e(um2Var, "sequence");
        this.a = new AtomicReference(um2Var);
    }

    @Override // defpackage.um2
    public Iterator iterator() {
        um2 um2Var = (um2) this.a.getAndSet(null);
        if (um2Var != null) {
            return um2Var.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
