package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class vs2 implements iq2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ lt2 p;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: vs2$a$a, reason: collision with other inner class name */
        static final class C0193a implements or0 {
            final /* synthetic */ ed2 m;
            final /* synthetic */ or0 n;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: vs2$a$a$a, reason: collision with other inner class name */
            static final class C0194a extends u80 {
                /* synthetic */ Object m;
                int o;

                C0194a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.o |= Integer.MIN_VALUE;
                    return C0193a.this.b(0, this);
                }
            }

            C0193a(ed2 ed2Var, or0 or0Var) {
                this.m = ed2Var;
                this.n = or0Var;
            }

            @Override // defpackage.or0
            public /* bridge */ /* synthetic */ Object a(Object obj, s80 s80Var) {
                return b(((Number) obj).intValue(), s80Var);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object b(int r5, defpackage.s80 r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof vs2.a.C0193a.C0194a
                    if (r0 == 0) goto L13
                    r0 = r6
                    vs2$a$a$a r0 = (vs2.a.C0193a.C0194a) r0
                    int r1 = r0.o
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.o = r1
                    goto L18
                L13:
                    vs2$a$a$a r0 = new vs2$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.o
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.bf2.b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    defpackage.bf2.b(r6)
                    if (r5 <= 0) goto L4e
                    ed2 r5 = r4.m
                    boolean r6 = r5.m
                    if (r6 != 0) goto L4e
                    r5.m = r3
                    or0 r5 = r4.n
                    gq2 r6 = defpackage.gq2.m
                    r0.o = r3
                    java.lang.Object r5 = r5.a(r6, r0)
                    if (r5 != r1) goto L4b
                    return r1
                L4b:
                    b83 r5 = defpackage.b83.a
                    return r5
                L4e:
                    b83 r5 = defpackage.b83.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: vs2.a.C0193a.b(int, s80):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(lt2 lt2Var, s80 s80Var) {
            super(2, s80Var);
            this.p = lt2Var;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = new a(this.p, s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                or0 or0Var = (or0) this.o;
                ed2 ed2Var = new ed2();
                lt2 lt2Var = this.p;
                C0193a c0193a = new C0193a(ed2Var, or0Var);
                this.n = 1;
                if (lt2Var.b(c0193a, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            throw new r91();
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(or0 or0Var, s80 s80Var) {
            return ((a) create(or0Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    @Override // defpackage.iq2
    public nr0 a(lt2 lt2Var) {
        return tr0.v(new a(lt2Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
