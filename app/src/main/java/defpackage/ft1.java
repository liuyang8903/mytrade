package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ft1 extends gc {
    private static final a c = new a(null);
    private static final String d;
    private final int b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    static {
        String i = ge1.i("NetworkMeteredCtrlr");
        k61.d(i, "tagWithPrefix(...)");
        d = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft1(s60 s60Var) {
        super(s60Var);
        k61.e(s60Var, "tracker");
        this.b = 7;
    }

    @Override // defpackage.p60
    public boolean c(aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        return aj3Var.j.f() == yt1.q;
    }

    @Override // defpackage.gc
    protected int e() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.gc
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean f(ut1 ut1Var) {
        k61.e(ut1Var, "value");
        if (Build.VERSION.SDK_INT >= 26) {
            return (ut1Var.a() && ut1Var.b()) ? false : true;
        }
        ge1.e().a(d, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !ut1Var.a();
    }
}
