package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class dg3 {
    private final g a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class a extends g {
        protected final Window a;
        private final pr2 b;

        a(Window window, pr2 pr2Var) {
            this.a = window;
            this.b = pr2Var;
        }

        private void f(int i) {
            if (i == 1) {
                g(4);
            } else if (i == 2) {
                g(2);
            } else {
                if (i != 8) {
                    return;
                }
                this.b.a();
            }
        }

        private void i(int i) {
            if (i == 1) {
                j(4);
                k(Segment.SHARE_MINIMUM);
            } else if (i == 2) {
                j(2);
            } else {
                if (i != 8) {
                    return;
                }
                this.b.b();
            }
        }

        @Override // dg3.g
        void a(int i) {
            for (int i2 = 1; i2 <= 512; i2 <<= 1) {
                if ((i & i2) != 0) {
                    f(i2);
                }
            }
        }

        @Override // dg3.g
        void e(int i) {
            for (int i2 = 1; i2 <= 512; i2 <<= 1) {
                if ((i & i2) != 0) {
                    i(i2);
                }
            }
        }

        protected void g(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        protected void h(int i) {
            this.a.addFlags(i);
        }

        protected void j(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        protected void k(int i) {
            this.a.clearFlags(i);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b extends a {
        b(Window window, pr2 pr2Var) {
            super(window, pr2Var);
        }

        @Override // dg3.g
        public boolean b() {
            return (this.a.getDecorView().getSystemUiVisibility() & Segment.SIZE) != 0;
        }

        @Override // dg3.g
        public void d(boolean z) {
            if (!z) {
                j(Segment.SIZE);
                return;
            }
            k(67108864);
            h(Integer.MIN_VALUE);
            g(Segment.SIZE);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends b {
        c(Window window, pr2 pr2Var) {
            super(window, pr2Var);
        }

        @Override // dg3.g
        public void c(boolean z) {
            if (!z) {
                j(16);
                return;
            }
            k(134217728);
            h(Integer.MIN_VALUE);
            g(16);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class e extends d {
        e(Window window, dg3 dg3Var, pr2 pr2Var) {
            super(window, dg3Var, pr2Var);
        }

        e(WindowInsetsController windowInsetsController, dg3 dg3Var, pr2 pr2Var) {
            super(windowInsetsController, dg3Var, pr2Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class f extends e {
        f(Window window, dg3 dg3Var, pr2 pr2Var) {
            super(window, dg3Var, pr2Var);
        }

        @Override // dg3.d, dg3.g
        public boolean b() {
            int systemBarsAppearance;
            systemBarsAppearance = this.b.getSystemBarsAppearance();
            return (systemBarsAppearance & 8) != 0;
        }

        f(WindowInsetsController windowInsetsController, dg3 dg3Var, pr2 pr2Var) {
            super(windowInsetsController, dg3Var, pr2Var);
        }
    }

    private dg3(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new f(windowInsetsController, this, new pr2(windowInsetsController));
        } else {
            this.a = new d(windowInsetsController, this, new pr2(windowInsetsController));
        }
    }

    public static dg3 f(WindowInsetsController windowInsetsController) {
        return new dg3(windowInsetsController);
    }

    public void a(int i) {
        this.a.a(i);
    }

    public boolean b() {
        return this.a.b();
    }

    public void c(boolean z) {
        this.a.c(z);
    }

    public void d(boolean z) {
        this.a.d(z);
    }

    public void e(int i) {
        this.a.e(i);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class d extends g {
        final dg3 a;
        final WindowInsetsController b;
        final pr2 c;
        private final br2 d;
        protected Window e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        d(android.view.Window r2, defpackage.dg3 r3, defpackage.pr2 r4) {
            /*
                r1 = this;
                android.view.WindowInsetsController r0 = defpackage.eg3.a(r2)
                r1.<init>(r0, r3, r4)
                r1.e = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: dg3.d.<init>(android.view.Window, dg3, pr2):void");
        }

        @Override // dg3.g
        void a(int i) {
            if ((i & 8) != 0) {
                this.c.a();
            }
            this.b.hide(i & (-9));
        }

        @Override // dg3.g
        public boolean b() {
            int systemBarsAppearance;
            this.b.setSystemBarsAppearance(0, 0);
            systemBarsAppearance = this.b.getSystemBarsAppearance();
            return (systemBarsAppearance & 8) != 0;
        }

        @Override // dg3.g
        public void c(boolean z) {
            if (z) {
                if (this.e != null) {
                    f(16);
                }
                this.b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.e != null) {
                    g(16);
                }
                this.b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // dg3.g
        public void d(boolean z) {
            if (z) {
                if (this.e != null) {
                    f(Segment.SIZE);
                }
                this.b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.e != null) {
                    g(Segment.SIZE);
                }
                this.b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // dg3.g
        void e(int i) {
            if ((i & 8) != 0) {
                this.c.b();
            }
            this.b.show(i & (-9));
        }

        protected void f(int i) {
            View decorView = this.e.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        protected void g(int i) {
            View decorView = this.e.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, dg3 dg3Var, pr2 pr2Var) {
            this.d = new br2();
            this.b = windowInsetsController;
            this.a = dg3Var;
            this.c = pr2Var;
        }
    }

    public dg3(Window window, View view) {
        pr2 pr2Var = new pr2(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new f(window, this, pr2Var);
            return;
        }
        if (i >= 30) {
            this.a = new d(window, this, pr2Var);
        } else if (i >= 26) {
            this.a = new c(window, pr2Var);
        } else {
            this.a = new b(window, pr2Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class g {
        g() {
        }

        abstract void a(int i);

        public abstract boolean b();

        public abstract void d(boolean z);

        abstract void e(int i);

        public void c(boolean z) {
        }
    }
}
