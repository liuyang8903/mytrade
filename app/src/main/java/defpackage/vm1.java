package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class vm1 extends bc {
    public static final a c = new a(null);
    private static final String d;
    private final int b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    static {
        String i = e91.i("NetworkMeteredCtrlr");
        v11.d(i, "tagWithPrefix(\"NetworkMeteredCtrlr\")");
        d = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm1(l50 l50Var) {
        super(l50Var);
        v11.e(l50Var, "tracker");
        this.b = 7;
    }

    @Override // defpackage.i50
    public boolean c(a43 a43Var) {
        v11.e(a43Var, "workSpec");
        return a43Var.j.f() == mn1.METERED;
    }

    @Override // defpackage.bc
    protected int e() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bc
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean f(in1 in1Var) {
        v11.e(in1Var, "value");
        if (Build.VERSION.SDK_INT >= 26) {
            return (in1Var.a() && in1Var.b()) ? false : true;
        }
        e91.e().a(d, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !in1Var.a();
    }
}
