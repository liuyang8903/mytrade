package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zg0 {
    public static final a c = new a(null);
    public static final zg0 d;
    private final fo1 a;
    private final fo1 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    static {
        Float valueOf = Float.valueOf(0.0f);
        i12 a2 = f53.a(valueOf, valueOf);
        Float valueOf2 = Float.valueOf(0.5f);
        d = new zg0(a2, f53.a(valueOf2, valueOf2));
    }

    public zg0(i12... i12VarArr) {
        k61.e(i12VarArr, "mappings");
        this.a = new fo1(i12VarArr.length);
        this.b = new fo1(i12VarArr.length);
        int length = i12VarArr.length;
        for (int i = 0; i < length; i++) {
            this.a.h(((Number) i12VarArr[i].c()).floatValue());
            this.b.h(((Number) i12VarArr[i].d()).floatValue());
        }
        fr0.c(this.a);
        fr0.c(this.b);
    }

    public final float a(float f) {
        return fr0.a(this.a, this.b, f);
    }

    public final float b(float f) {
        return fr0.a(this.b, this.a, f);
    }
}
