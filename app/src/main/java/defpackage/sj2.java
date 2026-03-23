package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class sj2 extends se2 implements oh2 {
    public sj2(int i) {
        super(1, Integer.MAX_VALUE, jh.DROP_OLDEST);
        l(Integer.valueOf(i));
    }

    @Override // defpackage.oh2
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer valueOf;
        synchronized (this) {
            valueOf = Integer.valueOf(((Number) N()).intValue());
        }
        return valueOf;
    }

    public final boolean b0(int i) {
        boolean l;
        synchronized (this) {
            l = l(Integer.valueOf(((Number) N()).intValue() + i));
        }
        return l;
    }
}
