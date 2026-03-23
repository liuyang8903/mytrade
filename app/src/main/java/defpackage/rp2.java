package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class rp2 implements jl0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        private static final rp2 a = new rp2();
    }

    public static rp2 a() {
        return a.a;
    }

    public static p00 b() {
        return (p00) jw1.c(qp2.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.ny1
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public p00 get() {
        return b();
    }
}
