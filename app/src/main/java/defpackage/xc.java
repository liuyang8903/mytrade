package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xc extends bc {
    private final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(yc ycVar) {
        super(ycVar);
        v11.e(ycVar, "tracker");
        this.b = 5;
    }

    @Override // defpackage.i50
    public boolean c(a43 a43Var) {
        v11.e(a43Var, "workSpec");
        return a43Var.j.h();
    }

    @Override // defpackage.bc
    protected int e() {
        return this.b;
    }

    @Override // defpackage.bc
    public /* bridge */ /* synthetic */ boolean f(Object obj) {
        return g(((Boolean) obj).booleanValue());
    }

    protected boolean g(boolean z) {
        return !z;
    }
}
