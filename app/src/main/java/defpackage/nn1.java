package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class nn1 extends bc {
    private final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn1(l50 l50Var) {
        super(l50Var);
        v11.e(l50Var, "tracker");
        this.b = 7;
    }

    @Override // defpackage.i50
    public boolean c(a43 a43Var) {
        v11.e(a43Var, "workSpec");
        mn1 f = a43Var.j.f();
        if (f != mn1.UNMETERED) {
            return Build.VERSION.SDK_INT >= 30 && f == mn1.TEMPORARILY_UNMETERED;
        }
        return true;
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
        return !in1Var.a() || in1Var.b();
    }
}
