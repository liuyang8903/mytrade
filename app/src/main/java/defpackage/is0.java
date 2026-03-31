package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class is0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ sf2 n;
        final /* synthetic */ boolean o;
        final /* synthetic */ nv0 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: is0$a$a, reason: collision with other inner class name */
        public static final class C0104a implements or0 {
            final /* synthetic */ or0 m;
            final /* synthetic */ sf2 n;
            final /* synthetic */ boolean o;
            final /* synthetic */ nv0 p;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: is0$a$a$a, reason: collision with other inner class name */
            public static final class C0105a extends u80 {
                /* synthetic */ Object m;
                int n;
                Object o;

                public C0105a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return C0104a.this.a(null, this);
                }
            }

            public C0104a(or0 or0Var, sf2 sf2Var, boolean z, nv0 nv0Var) {
                this.m = or0Var;
                this.n = sf2Var;
                this.o = z;
                this.p = nv0Var;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
            
                if (r8.a(r9, r0) != r1) goto L23;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r8, defpackage.s80 r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof is0.a.C0104a.C0105a
                    if (r0 == 0) goto L13
                    r0 = r9
                    is0$a$a$a r0 = (is0.a.C0104a.C0105a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    is0$a$a$a r0 = new is0$a$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    defpackage.bf2.b(r9)
                    goto L63
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    java.lang.Object r8 = r0.o
                    or0 r8 = (defpackage.or0) r8
                    defpackage.bf2.b(r9)
                    goto L57
                L3c:
                    defpackage.bf2.b(r9)
                    or0 r9 = r7.m
                    java.util.Set r8 = (java.util.Set) r8
                    sf2 r8 = r7.n
                    boolean r2 = r7.o
                    nv0 r5 = r7.p
                    r0.o = r9
                    r0.n = r4
                    java.lang.Object r8 = defpackage.eb0.d(r8, r4, r2, r5, r0)
                    if (r8 != r1) goto L54
                    goto L62
                L54:
                    r6 = r9
                    r9 = r8
                    r8 = r6
                L57:
                    r2 = 0
                    r0.o = r2
                    r0.n = r3
                    java.lang.Object r8 = r8.a(r9, r0)
                    if (r8 != r1) goto L63
                L62:
                    return r1
                L63:
                    b83 r8 = defpackage.b83.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: is0.a.C0104a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public a(nr0 nr0Var, sf2 sf2Var, boolean z, nv0 nv0Var) {
            this.m = nr0Var;
            this.n = sf2Var;
            this.o = z;
            this.p = nv0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new C0104a(or0Var, this.n, this.o, this.p), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    public static final nr0 a(sf2 sf2Var, boolean z, String[] strArr, nv0 nv0Var) {
        k61.e(sf2Var, "db");
        k61.e(strArr, "tableNames");
        k61.e(nv0Var, "block");
        return new a(tr0.i(sf2Var.u().j((String[]) Arrays.copyOf(strArr, strArr.length), true)), sf2Var, z, nv0Var);
    }
}
