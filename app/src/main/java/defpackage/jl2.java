package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class jl2 implements ih2 {
    private final ih2 b;
    private final Object c;

    public jl2(ih2 ih2Var) {
        v11.e(ih2Var, "delegate");
        this.b = ih2Var;
        this.c = new Object();
    }

    @Override // defpackage.ih2
    public /* synthetic */ gh2 a(a43 a43Var) {
        return hh2.a(this, a43Var);
    }

    @Override // defpackage.ih2
    public gh2 b(x23 x23Var) {
        gh2 b;
        v11.e(x23Var, "id");
        synchronized (this.c) {
            b = this.b.b(x23Var);
        }
        return b;
    }

    @Override // defpackage.ih2
    public gh2 c(x23 x23Var) {
        gh2 c;
        v11.e(x23Var, "id");
        synchronized (this.c) {
            c = this.b.c(x23Var);
        }
        return c;
    }

    @Override // defpackage.ih2
    public boolean d(x23 x23Var) {
        boolean d;
        v11.e(x23Var, "id");
        synchronized (this.c) {
            d = this.b.d(x23Var);
        }
        return d;
    }

    @Override // defpackage.ih2
    public List remove(String str) {
        List remove;
        v11.e(str, "workSpecId");
        synchronized (this.c) {
            remove = this.b.remove(str);
        }
        return remove;
    }
}
