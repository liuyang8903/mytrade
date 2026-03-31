package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class gm2 extends ql2 {
    private final /* synthetic */ AtomicReferenceArray e;

    public gm2(long j, gm2 gm2Var, int i) {
        super(j, gm2Var, i);
        int i2;
        i2 = fm2.f;
        this.e = new AtomicReferenceArray(i2);
    }

    @Override // defpackage.ql2
    public int r() {
        int i;
        i = fm2.f;
        return i;
    }

    @Override // defpackage.ql2
    public void s(int i, Throwable th, f90 f90Var) {
        sw2 sw2Var;
        sw2Var = fm2.e;
        v().set(i, sw2Var);
        t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }

    public final /* synthetic */ AtomicReferenceArray v() {
        return this.e;
    }
}
