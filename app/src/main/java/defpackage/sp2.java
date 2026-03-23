package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class sp2 implements jl0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        private static final sp2 a = new sp2();
    }

    public static sp2 a() {
        return a.a;
    }

    public static p00 c() {
        return (p00) jw1.c(qp2.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p00 get() {
        return c();
    }
}
