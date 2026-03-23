package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class t11 extends r11 implements w00 {
    public static final a q = new a(null);
    private static final t11 r = new t11(1, 0);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final t11 a() {
            return t11.r;
        }

        private a() {
        }
    }

    public t11(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // defpackage.r11
    public boolean equals(Object obj) {
        if (!(obj instanceof t11)) {
            return false;
        }
        if (isEmpty() && ((t11) obj).isEmpty()) {
            return true;
        }
        t11 t11Var = (t11) obj;
        return i() == t11Var.i() && k() == t11Var.k();
    }

    @Override // defpackage.r11
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (i() * 31) + k();
    }

    @Override // defpackage.r11, defpackage.w00
    public boolean isEmpty() {
        return i() > k();
    }

    public boolean p(int i) {
        return i() <= i && i <= k();
    }

    @Override // defpackage.w00
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer h() {
        return Integer.valueOf(k());
    }

    @Override // defpackage.w00
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer f() {
        return Integer.valueOf(i());
    }

    @Override // defpackage.r11
    public String toString() {
        return i() + ".." + k();
    }
}
