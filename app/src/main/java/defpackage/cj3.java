package defpackage;

import java.util.UUID;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class cj3 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0 m;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: cj3$a$a, reason: collision with other inner class name */
        public static final class C0062a implements or0 {
            final /* synthetic */ or0 m;

            /* renamed from: cj3$a$a$a, reason: collision with other inner class name */
            public static final class C0063a extends u80 {
                /* synthetic */ Object m;
                int n;

                public C0063a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return C0062a.this.a(null, this);
                }
            }

            public C0062a(or0 or0Var) {
                this.m = or0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r5, defpackage.s80 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof cj3.a.C0062a.C0063a
                    if (r0 == 0) goto L13
                    r0 = r6
                    cj3$a$a$a r0 = (cj3.a.C0062a.C0063a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    cj3$a$a$a r0 = new cj3$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.bf2.b(r6)
                    goto L4f
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.bf2.b(r6)
                    or0 r6 = r4.m
                    java.util.List r5 = (java.util.List) r5
                    java.lang.Object r5 = defpackage.j20.V(r5)
                    aj3$c r5 = (aj3.c) r5
                    if (r5 == 0) goto L45
                    vh3 r5 = r5.e()
                    goto L46
                L45:
                    r5 = 0
                L46:
                    r0.n = r3
                    java.lang.Object r5 = r6.a(r5, r0)
                    if (r5 != r1) goto L4f
                    return r1
                L4f:
                    b83 r5 = defpackage.b83.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: cj3.a.C0062a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public a(nr0 nr0Var) {
            this.m = nr0Var;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new C0062a(or0Var), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    public static final nr0 a(bj3 bj3Var, UUID uuid) {
        k61.e(bj3Var, "<this>");
        k61.e(uuid, "id");
        return tr0.k(new a(bj3Var.p(j20.d(String.valueOf(uuid)))));
    }
}
