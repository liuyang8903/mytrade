package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class xg1 implements dk2 {
    private static final ck1 b = new a();
    private final ck1 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ck1 {
        a() {
        }

        @Override // defpackage.ck1
        public bk1 a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // defpackage.ck1
        public boolean b(Class cls) {
            return false;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o72.values().length];
            a = iArr;
            try {
                iArr[o72.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c implements ck1 {
        private ck1[] a;

        c(ck1... ck1VarArr) {
            this.a = ck1VarArr;
        }

        @Override // defpackage.ck1
        public bk1 a(Class cls) {
            for (ck1 ck1Var : this.a) {
                if (ck1Var.b(cls)) {
                    return ck1Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // defpackage.ck1
        public boolean b(Class cls) {
            for (ck1 ck1Var : this.a) {
                if (ck1Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public xg1() {
        this(c());
    }

    private static boolean b(bk1 bk1Var) {
        return b.a[bk1Var.c().ordinal()] != 1;
    }

    private static ck1 c() {
        return new c(ax0.c(), d());
    }

    private static ck1 d() {
        if (q72.d) {
            return b;
        }
        try {
            return (ck1) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return b;
        }
    }

    private static ck2 e(Class cls, bk1 bk1Var) {
        if (f(cls)) {
            return kk1.N(cls, bk1Var, cu1.b(), fc1.b(), mk2.K(), b(bk1Var) ? un0.b() : null, ih1.b());
        }
        au1 a2 = cu1.a();
        sn0 sn0Var = null;
        dc1 a3 = fc1.a();
        d83 J = mk2.J();
        if (b(bk1Var)) {
            sn0Var = un0.a();
        }
        return kk1.N(cls, bk1Var, a2, a3, J, sn0Var, ih1.a());
    }

    private static boolean f(Class cls) {
        return q72.d || bx0.class.isAssignableFrom(cls);
    }

    @Override // defpackage.dk2
    public ck2 a(Class cls) {
        mk2.G(cls);
        bk1 a2 = this.a.a(cls);
        return a2.a() ? f(cls) ? nk1.l(mk2.K(), un0.b(), a2.b()) : nk1.l(mk2.J(), un0.a(), a2.b()) : e(cls, a2);
    }

    private xg1(ck1 ck1Var) {
        this.a = (ck1) j61.b(ck1Var, "messageInfoFactory");
    }
}
