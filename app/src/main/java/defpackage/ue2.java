package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ue2 extends x {
    public long a = -1;
    public n70 b;

    @Override // defpackage.x
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(se2 se2Var) {
        if (this.a >= 0) {
            return false;
        }
        this.a = se2Var.Z();
        return true;
    }

    @Override // defpackage.x
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public n70[] b(se2 se2Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return se2Var.Y(j);
    }
}
