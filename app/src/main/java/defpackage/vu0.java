package defpackage;

import android.graphics.Rect;
import defpackage.po0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class vu0 implements po0 {
    public static final a d = new a(null);
    private final hg a;
    private final b b;
    private final po0.b c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final void a(hg hgVar) {
            v11.e(hgVar, "bounds");
            if (hgVar.d() == 0 && hgVar.a() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero");
            }
            if (hgVar.b() != 0 && hgVar.c() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
            }
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public static final a b = new a(null);
        private static final b c = new b("FOLD");
        private static final b d = new b("HINGE");
        private final String a;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static final class a {
            public /* synthetic */ a(sa0 sa0Var) {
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

    public vu0(hg hgVar, b bVar, po0.b bVar2) {
        v11.e(hgVar, "featureBounds");
        v11.e(bVar, "type");
        v11.e(bVar2, "state");
        this.a = hgVar;
        this.b = bVar;
        this.c = bVar2;
        d.a(hgVar);
    }

    @Override // defpackage.po0
    public boolean a() {
        b bVar = this.b;
        b.a aVar = b.b;
        if (v11.a(bVar, aVar.b())) {
            return true;
        }
        return v11.a(this.b, aVar.a()) && v11.a(c(), po0.b.d);
    }

    @Override // defpackage.po0
    public po0.a b() {
        return this.a.d() > this.a.a() ? po0.a.d : po0.a.c;
    }

    public po0.b c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!v11.a(vu0.class, obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        }
        vu0 vu0Var = (vu0) obj;
        return v11.a(this.a, vu0Var.a) && v11.a(this.b, vu0Var.b) && v11.a(c(), vu0Var.c());
    }

    @Override // defpackage.je0
    public Rect getBounds() {
        return this.a.f();
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + c().hashCode();
    }

    public String toString() {
        return ((Object) vu0.class.getSimpleName()) + " { " + this.a + ", type=" + this.b + ", state=" + c() + " }";
    }
}
