package defpackage;

import android.graphics.Rect;
import defpackage.ks0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cz0 implements ks0 {
    public static final a d = new a(null);
    private final pg a;
    private final b b;
    private final ks0.b c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final void a(pg pgVar) {
            k61.e(pgVar, "bounds");
            if (pgVar.d() == 0 && pgVar.a() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero");
            }
            if (pgVar.b() != 0 && pgVar.c() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
            }
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public static final a b = new a(null);
        private static final b c = new b("FOLD");
        private static final b d = new b("HINGE");
        private final String a;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class a {
            public /* synthetic */ a(qc0 qc0Var) {
                this();
            }

            public final b a() {
                return b.c;
            }

            public final b b() {
                return b.d;
            }

            private a() {
            }
        }

        private b(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public cz0(pg pgVar, b bVar, ks0.b bVar2) {
        k61.e(pgVar, "featureBounds");
        k61.e(bVar, "type");
        k61.e(bVar2, "state");
        this.a = pgVar;
        this.b = bVar;
        this.c = bVar2;
        d.a(pgVar);
    }

    @Override // defpackage.ks0
    public boolean a() {
        b bVar = this.b;
        b.a aVar = b.b;
        if (k61.a(bVar, aVar.b())) {
            return true;
        }
        return k61.a(this.b, aVar.a()) && k61.a(c(), ks0.b.d);
    }

    @Override // defpackage.ks0
    public ks0.a b() {
        return this.a.d() > this.a.a() ? ks0.a.d : ks0.a.c;
    }

    public ks0.b c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k61.a(cz0.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        cz0 cz0Var = (cz0) obj;
        return k61.a(this.a, cz0Var.a) && k61.a(this.b, cz0Var.b) && k61.a(c(), cz0Var.c());
    }

    @Override // defpackage.mg0
    public Rect getBounds() {
        return this.a.f();
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + c().hashCode();
    }

    public String toString() {
        return ((Object) cz0.class.getSimpleName()) + " { " + this.a + ", type=" + this.b + ", state=" + c() + " }";
    }
}
