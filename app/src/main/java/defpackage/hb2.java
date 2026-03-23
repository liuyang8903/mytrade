package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class hb2 extends ua2 {
    private final AtomicReferenceArray q;

    public hb2(long j, hb2 hb2Var, int i) {
        super(j, hb2Var, i);
        int i2;
        i2 = gb2.f;
        this.q = new AtomicReferenceArray(i2);
    }

    @Override // defpackage.ua2
    public int n() {
        int i;
        i = gb2.f;
        return i;
    }

    @Override // defpackage.ua2
    public void o(int i, Throwable th, z70 z70Var) {
        qk2 qk2Var;
        qk2Var = gb2.e;
        r().set(i, qk2Var);
        p();
    }

    public final AtomicReferenceArray r() {
        return this.q;
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.o + ", hashCode=" + hashCode() + ']';
    }
}
