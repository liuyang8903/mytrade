package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xj0 implements jl0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a {
        private static final xj0 a = new xj0();
    }

    public static xj0 a() {
        return a.a;
    }

    public static sj0 c() {
        return (sj0) jw1.c(tj0.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // defpackage.ny1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sj0 get() {
        return c();
    }
}
