package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i11 implements jl0 {
    private static final i11 b = new i11(null);
    private final Object a;

    private i11(Object obj) {
        this.a = obj;
    }

    public static jl0 a(Object obj) {
        return new i11(jw1.c(obj, "instance cannot be null"));
    }

    @Override // defpackage.ny1
    public Object get() {
        return this.a;
    }
}
