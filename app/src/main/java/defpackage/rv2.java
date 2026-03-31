package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class rv2 extends vp2 implements lt2 {
    public rv2(int i) {
        super(1, Integer.MAX_VALUE, th.n);
        g(Integer.valueOf(i));
    }

    @Override // defpackage.lt2
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer valueOf;
        synchronized (this) {
            valueOf = Integer.valueOf(((Number) N()).intValue());
        }
        return valueOf;
    }

    public final boolean b0(int i) {
        boolean g;
        synchronized (this) {
            g = g(Integer.valueOf(((Number) N()).intValue() + i));
        }
        return g;
    }
}
