package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xp2 extends a0 {
    public long a = -1;
    public s80 b;

    @Override // defpackage.a0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(vp2 vp2Var) {
        if (this.a >= 0) {
            return false;
        }
        this.a = vp2Var.Z();
        return true;
    }

    @Override // defpackage.a0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public s80[] b(vp2 vp2Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return vp2Var.Y(j);
    }
}
