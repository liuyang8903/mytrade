package defpackage;

import android.os.Build;
import defpackage.w33;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class br1 extends w33 {
    public static final b e = new b(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        public final br1 a(Class cls) {
            v11.e(cls, "workerClass");
            return (br1) new a(cls).a();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br1(a aVar) {
        super(aVar.d(), aVar.g(), aVar.e());
        v11.e(aVar, "builder");
    }

    public static final br1 e(Class cls) {
        return e.a(cls);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends w33.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls) {
            super(cls);
            v11.e(cls, "workerClass");
        }

        @Override // w33.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public br1 b() {
            if (c() && Build.VERSION.SDK_INT >= 23 && g().j.j()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new br1(this);
        }

        @Override // w33.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public a f() {
            return this;
        }
    }
}
