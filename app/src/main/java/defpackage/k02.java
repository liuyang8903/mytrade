package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class k02 {
    public static final k02 a = new k02();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a implements jc1 {
        public static final C0108a i = new C0108a(null);
        private final k22 a;
        private final k22 b;
        private final jc1 c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: k02$a$a, reason: collision with other inner class name */
        public static final class C0108a {
            public /* synthetic */ C0108a(qc0 qc0Var) {
                this();
            }

            private C0108a() {
            }
        }

        public a(k22 k22Var, k22 k22Var2, jc1 jc1Var) {
            k61.e(k22Var, "oldList");
            k61.e(k22Var2, "newList");
            k61.e(jc1Var, "callback");
            this.a = k22Var;
            this.b = k22Var2;
            this.c = jc1Var;
            this.d = k22Var.b();
            this.e = k22Var.c();
            this.f = k22Var.a();
            this.g = 1;
            this.h = 1;
        }

        private final boolean e(int i2, int i3) {
            if (i2 < this.f || this.h == 2) {
                return false;
            }
            int min = Math.min(i3, this.e);
            if (min > 0) {
                this.h = 3;
                this.c.d(this.d + i2, min, qf0.PLACEHOLDER_TO_ITEM);
                this.e -= min;
            }
            int i4 = i3 - min;
            if (i4 <= 0) {
                return true;
            }
            this.c.b(i2 + min + this.d, i4);
            return true;
        }

        private final boolean f(int i2, int i3) {
            if (i2 > 0 || this.g == 2) {
                return false;
            }
            int min = Math.min(i3, this.d);
            if (min > 0) {
                this.g = 3;
                this.c.d((0 - min) + this.d, min, qf0.PLACEHOLDER_TO_ITEM);
                this.d -= min;
            }
            int i4 = i3 - min;
            if (i4 <= 0) {
                return true;
            }
            this.c.b(this.d, i4);
            return true;
        }

        private final boolean g(int i2, int i3) {
            if (i2 + i3 < this.f || this.h == 3) {
                return false;
            }
            int a = jc2.a(Math.min(this.b.c() - this.e, i3), 0);
            int i4 = i3 - a;
            if (a > 0) {
                this.h = 2;
                this.c.d(this.d + i2, a, qf0.ITEM_TO_PLACEHOLDER);
                this.e += a;
            }
            if (i4 <= 0) {
                return true;
            }
            this.c.c(i2 + a + this.d, i4);
            return true;
        }

        private final boolean h(int i2, int i3) {
            if (i2 > 0 || this.g == 3) {
                return false;
            }
            int a = jc2.a(Math.min(this.b.b() - this.d, i3), 0);
            int i4 = i3 - a;
            if (i4 > 0) {
                this.c.c(this.d, i4);
            }
            if (a <= 0) {
                return true;
            }
            this.g = 2;
            this.c.d(this.d, a, qf0.ITEM_TO_PLACEHOLDER);
            this.d += a;
            return true;
        }

        private final void i() {
            int min = Math.min(this.a.b(), this.d);
            int b = this.b.b() - this.d;
            if (b > 0) {
                if (min > 0) {
                    this.c.d(0, min, qf0.PLACEHOLDER_POSITION_CHANGE);
                }
                this.c.b(0, b);
            } else if (b < 0) {
                this.c.c(0, -b);
                int i2 = min + b;
                if (i2 > 0) {
                    this.c.d(0, i2, qf0.PLACEHOLDER_POSITION_CHANGE);
                }
            }
            this.d = this.b.b();
        }

        private final void k() {
            int min = Math.min(this.a.c(), this.e);
            int c = this.b.c();
            int i2 = this.e;
            int i3 = c - i2;
            int i4 = this.d + this.f + i2;
            int i5 = i4 - min;
            boolean z = i5 != this.a.d() - min;
            if (i3 > 0) {
                this.c.b(i4, i3);
            } else if (i3 < 0) {
                this.c.c(i4 + i3, -i3);
                min += i3;
            }
            if (min > 0 && z) {
                this.c.d(i5, min, qf0.PLACEHOLDER_POSITION_CHANGE);
            }
            this.e = this.b.c();
        }

        @Override // defpackage.jc1
        public void a(int i2, int i3) {
            jc1 jc1Var = this.c;
            int i4 = this.d;
            jc1Var.a(i2 + i4, i3 + i4);
        }

        @Override // defpackage.jc1
        public void b(int i2, int i3) {
            if (!e(i2, i3) && !f(i2, i3)) {
                this.c.b(i2 + this.d, i3);
            }
            this.f += i3;
        }

        @Override // defpackage.jc1
        public void c(int i2, int i3) {
            if (!g(i2, i3) && !h(i2, i3)) {
                this.c.c(i2 + this.d, i3);
            }
            this.f -= i3;
        }

        @Override // defpackage.jc1
        public void d(int i2, int i3, Object obj) {
            this.c.d(i2 + this.d, i3, obj);
        }

        public final void j() {
            i();
            k();
        }
    }

    private k02() {
    }

    public final void a(k22 k22Var, k22 k22Var2, jc1 jc1Var, j22 j22Var) {
        k61.e(k22Var, "oldList");
        k61.e(k22Var2, "newList");
        k61.e(jc1Var, "callback");
        k61.e(j22Var, "diffResult");
        a aVar = new a(k22Var, k22Var2, jc1Var);
        j22Var.a().c(aVar);
        aVar.j();
    }
}
