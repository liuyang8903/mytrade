package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract /* synthetic */ class go0 {
    private static final lr0 a = b.n;
    private static final zr0 b = a.n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements zr0 {
        public static final a n = new a();

        a() {
            super(2);
        }

        @Override // defpackage.zr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean r(Object obj, Object obj2) {
            return Boolean.valueOf(v11.a(obj, obj2));
        }
    }

    public static final vn0 a(vn0 vn0Var) {
        return vn0Var instanceof oh2 ? vn0Var : b(vn0Var, a, b);
    }

    private static final vn0 b(vn0 vn0Var, lr0 lr0Var, zr0 zr0Var) {
        if (vn0Var instanceof me0) {
            me0 me0Var = (me0) vn0Var;
            if (me0Var.n == lr0Var && me0Var.o == zr0Var) {
                return vn0Var;
            }
        }
        return new me0(vn0Var, lr0Var, zr0Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends z41 implements lr0 {
        public static final b n = new b();

        b() {
            super(1);
        }

        @Override // defpackage.lr0
        public final Object g(Object obj) {
            return obj;
        }
    }
}
