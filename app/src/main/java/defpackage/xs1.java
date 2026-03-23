package defpackage;

import defpackage.ps1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xs1 {
    public static final d e = new d(null);
    private static final au2 f = new c();
    private static final gw0 g = new b();
    private final vn0 a;
    private final au2 b;
    private final gw0 c;
    private final jr0 d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        public static final a n = new a();

        a() {
            super(0);
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void b() {
            return null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements gw0 {
        b() {
        }

        @Override // defpackage.gw0
        public void a(lz2 lz2Var) {
            v11.e(lz2Var, "viewportHint");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class d {
        public /* synthetic */ d(sa0 sa0Var) {
            this();
        }

        private d() {
        }
    }

    public xs1(vn0 vn0Var, au2 au2Var, gw0 gw0Var, jr0 jr0Var) {
        v11.e(vn0Var, "flow");
        v11.e(au2Var, "uiReceiver");
        v11.e(gw0Var, "hintReceiver");
        v11.e(jr0Var, "cachedPageEvent");
        this.a = vn0Var;
        this.b = au2Var;
        this.c = gw0Var;
        this.d = jr0Var;
    }

    public final ps1.b a() {
        return (ps1.b) this.d.b();
    }

    public final vn0 b() {
        return this.a;
    }

    public final gw0 c() {
        return this.c;
    }

    public final au2 d() {
        return this.b;
    }

    public /* synthetic */ xs1(vn0 vn0Var, au2 au2Var, gw0 gw0Var, jr0 jr0Var, int i, sa0 sa0Var) {
        this(vn0Var, au2Var, gw0Var, (i & 8) != 0 ? a.n : jr0Var);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements au2 {
        c() {
        }

        @Override // defpackage.au2
        public void a() {
        }

        @Override // defpackage.au2
        public void b() {
        }
    }
}
