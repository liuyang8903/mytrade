package defpackage;

import defpackage.wi3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class cz1 extends wi3 {
    public static final b e = new b(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        public final cz1 a(Class cls) {
            k61.e(cls, "workerClass");
            return (cz1) new a(cls).a();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz1(a aVar) {
        super(aVar.d(), aVar.g(), aVar.e());
        k61.e(aVar, "builder");
    }

    public static final cz1 e(Class cls) {
        return e.a(cls);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends wi3.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls) {
            super(cls);
            k61.e(cls, "workerClass");
        }

        @Override // wi3.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public cz1 b() {
            if (c() && g().j.j()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new cz1(this);
        }

        @Override // wi3.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public a f() {
            return this;
        }
    }
}
