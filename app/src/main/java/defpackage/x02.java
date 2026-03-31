package defpackage;

import defpackage.p02;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x02 {
    public static final d e = new d(null);
    private static final i73 f = new c();
    private static final t01 g = new b();
    private final nr0 a;
    private final i73 b;
    private final t01 c;
    private final lv0 d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements lv0 {
        public static final a m = new a();

        a() {
            super(0);
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b implements t01 {
        b() {
        }

        @Override // defpackage.t01
        public void a(gd3 gd3Var) {
            k61.e(gd3Var, "viewportHint");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d {
        public /* synthetic */ d(qc0 qc0Var) {
            this();
        }

        private d() {
        }
    }

    public x02(nr0 nr0Var, i73 i73Var, t01 t01Var, lv0 lv0Var) {
        k61.e(nr0Var, "flow");
        k61.e(i73Var, "uiReceiver");
        k61.e(t01Var, "hintReceiver");
        k61.e(lv0Var, "cachedPageEvent");
        this.a = nr0Var;
        this.b = i73Var;
        this.c = t01Var;
        this.d = lv0Var;
    }

    public final p02.b a() {
        return (p02.b) this.d.invoke();
    }

    public final nr0 b() {
        return this.a;
    }

    public final t01 c() {
        return this.c;
    }

    public final i73 d() {
        return this.b;
    }

    public /* synthetic */ x02(nr0 nr0Var, i73 i73Var, t01 t01Var, lv0 lv0Var, int i, qc0 qc0Var) {
        this(nr0Var, i73Var, t01Var, (i & 8) != 0 ? a.m : lv0Var);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements i73 {
        c() {
        }

        @Override // defpackage.i73
        public void a() {
        }

        @Override // defpackage.i73
        public void b() {
        }
    }
}
