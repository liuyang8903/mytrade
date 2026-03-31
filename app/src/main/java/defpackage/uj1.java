package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class uj1 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends uj1 {
        private final bw0 a;
        private final z30 b;
        private final kt2 c;
        private final f90 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(bw0 bw0Var, z30 z30Var, kt2 kt2Var, f90 f90Var) {
            super(null);
            k61.e(bw0Var, "transform");
            k61.e(z30Var, "ack");
            k61.e(f90Var, "callerContext");
            this.a = bw0Var;
            this.b = z30Var;
            this.c = kt2Var;
            this.d = f90Var;
        }

        public final z30 a() {
            return this.b;
        }

        public final f90 b() {
            return this.d;
        }

        public kt2 c() {
            return this.c;
        }

        public final bw0 d() {
            return this.a;
        }
    }

    public /* synthetic */ uj1(qc0 qc0Var) {
        this();
    }

    private uj1() {
    }
}
