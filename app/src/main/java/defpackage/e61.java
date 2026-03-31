package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e61 extends c61 implements r10 {
    public static final a q = new a(null);
    private static final e61 r = new e61(1, 0);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final e61 a() {
            return e61.r;
        }

        private a() {
        }
    }

    public e61(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // defpackage.c61
    public boolean equals(Object obj) {
        if (!(obj instanceof e61)) {
            return false;
        }
        if (isEmpty() && ((e61) obj).isEmpty()) {
            return true;
        }
        e61 e61Var = (e61) obj;
        return h() == e61Var.h() && i() == e61Var.i();
    }

    @Override // defpackage.c61
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (h() * 31) + i();
    }

    @Override // defpackage.c61, defpackage.r10
    public boolean isEmpty() {
        return h() > i();
    }

    public boolean o(int i) {
        return h() <= i && i <= i();
    }

    @Override // defpackage.r10
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Integer f() {
        return Integer.valueOf(i());
    }

    @Override // defpackage.r10
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer a() {
        return Integer.valueOf(h());
    }

    @Override // defpackage.c61
    public String toString() {
        return h() + ".." + i();
    }
}
