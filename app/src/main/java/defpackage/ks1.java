package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ks1 {
    public static final ks1 a = new ks1();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a implements f71 {
        public static final C0107a i = new C0107a(null);
        private final eu1 a;
        private final eu1 b;
        private final f71 c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: ks1$a$a, reason: collision with other inner class name */
        public static final class C0107a {
            public /* synthetic */ C0107a(sa0 sa0Var) {
                this();
            }

            private C0107a() {
            }
        }

        public a(eu1 eu1Var, eu1 eu1Var2, f71 f71Var) {
            v11.e(eu1Var, "oldList");
            v11.e(eu1Var2, "newList");
            v11.e(f71Var, "callback");
            this.a = eu1Var;
            this.b = eu1Var2;
            this.c = f71Var;
            this.d = eu1Var.b();
            this.e = eu1Var.c();
            this.f = eu1Var.a();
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
                this.c.d(this.d + i2, min, od0.PLACEHOLDER_TO_ITEM);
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
                this.c.d((0 - min) + this.d, min, od0.PLACEHOLDER_TO_ITEM);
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
            int a = z22.a(Math.min(this.b.c() - this.e, i3), 0);
            int i4 = i3 - a;
            if (a > 0) {
                this.h = 2;
                this.c.d(this.d + i2, a, od0.ITEM_TO_PLACEHOLDER);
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
            int a = z22.a(Math.min(this.b.b() - this.d, i3), 0);
            int i4 = i3 - a;
            if (i4 > 0) {
                this.c.c(this.d, i4);
            }
            if (a <= 0) {
                return true;
            }
            this.g = 2;
            this.c.d(this.d, a, od0.ITEM_TO_PLACEHOLDER);
            this.d += a;
            return true;
        }

        private final void i() {
            int min = Math.min(this.a.b(), this.d);
            int b = this.b.b() - this.d;
            if (b > 0) {
                if (min > 0) {
                    this.c.d(0, min, od0.PLACEHOLDER_POSITION_CHANGE);
                }
                this.c.b(0, b);
            } else if (b < 0) {
                this.c.c(0, -b);
                int i2 = min + b;
                if (i2 > 0) {
                    this.c.d(0, i2, od0.PLACEHOLDER_POSITION_CHANGE);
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
                this.c.d(i5, min, od0.PLACEHOLDER_POSITION_CHANGE);
            }
            this.e = this.b.c();
        }

        @Override // defpackage.f71
        public void a(int i2, int i3) {
            f71 f71Var = this.c;
            int i4 = this.d;
            f71Var.a(i2 + i4, i3 + i4);
        }

        @Override // defpackage.f71
        public void b(int i2, int i3) {
            if (!e(i2, i3) && !f(i2, i3)) {
                this.c.b(i2 + this.d, i3);
            }
            this.f += i3;
        }

        @Override // defpackage.f71
        public void c(int i2, int i3) {
            if (!g(i2, i3) && !h(i2, i3)) {
                this.c.c(i2 + this.d, i3);
            }
            this.f -= i3;
        }

        @Override // defpackage.f71
        public void d(int i2, int i3, Object obj) {
            this.c.d(i2 + this.d, i3, obj);
        }

        public final void j() {
            i();
            k();
        }
    }

    private ks1() {
    }

    public final void a(eu1 eu1Var, eu1 eu1Var2, f71 f71Var, du1 du1Var) {
        v11.e(eu1Var, "oldList");
        v11.e(eu1Var2, "newList");
        v11.e(f71Var, "callback");
        v11.e(du1Var, "diffResult");
        a aVar = new a(eu1Var, eu1Var2, f71Var);
        du1Var.a().c(aVar);
        aVar.j();
    }
}
