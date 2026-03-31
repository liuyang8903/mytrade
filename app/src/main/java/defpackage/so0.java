package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class so0 {
    private final List a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends so0 {
        private final long b;
        private final long c;
        private final boolean d;

        public /* synthetic */ a(List list, long j, long j2, boolean z, qc0 qc0Var) {
            this(list, j, j2, z);
        }

        @Override // defpackage.so0
        public so0 b(b32 b32Var) {
            k61.e(b32Var, "f");
            List c = j20.c();
            int size = a().size();
            for (int i = 0; i < size; i++) {
                c.add(((na0) a().get(i)).n(b32Var));
            }
            return new a(j20.a(c), a32.m(this.b, b32Var), a32.m(this.c, b32Var), this.d, null);
        }

        public final boolean c() {
            return this.d;
        }

        public String toString() {
            return "Corner: vertex=" + ((Object) br0.f(this.b)) + ", center=" + ((Object) br0.f(this.c)) + ", convex=" + this.d;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(List list, long j, long j2, boolean z) {
            super(list);
            k61.e(list, "cubics");
            this.b = j;
            this.c = j2;
            this.d = z;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends so0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List list) {
            super(list);
            k61.e(list, "cubics");
        }

        @Override // defpackage.so0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public b b(b32 b32Var) {
            k61.e(b32Var, "f");
            List c = j20.c();
            int size = a().size();
            for (int i = 0; i < size; i++) {
                c.add(((na0) a().get(i)).n(b32Var));
            }
            return new b(j20.a(c));
        }

        public String toString() {
            return "Edge";
        }
    }

    public so0(List list) {
        k61.e(list, "cubics");
        this.a = list;
    }

    public final List a() {
        return this.a;
    }

    public abstract so0 b(b32 b32Var);
}
