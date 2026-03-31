package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class as0 {
    private static final nv0 a = new nv0() { // from class: yr0
        @Override // defpackage.nv0
        public final Object invoke(Object obj) {
            Object d;
            d = as0.d(obj);
            return d;
        }
    };
    private static final bw0 b = new bw0() { // from class: zr0
        @Override // defpackage.bw0
        public final Object invoke(Object obj, Object obj2) {
            boolean c;
            c = as0.c(obj, obj2);
            return Boolean.valueOf(c);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(Object obj, Object obj2) {
        return k61.a(obj, obj2);
    }

    public static final nr0 e(nr0 nr0Var) {
        return nr0Var instanceof lt2 ? nr0Var : f(nr0Var, a, b);
    }

    private static final nr0 f(nr0 nr0Var, nv0 nv0Var, bw0 bw0Var) {
        if (nr0Var instanceof rg0) {
            rg0 rg0Var = (rg0) nr0Var;
            if (rg0Var.n == nv0Var && rg0Var.o == bw0Var) {
                return nr0Var;
            }
        }
        return new rg0(nr0Var, nv0Var, bw0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj) {
        return obj;
    }
}
