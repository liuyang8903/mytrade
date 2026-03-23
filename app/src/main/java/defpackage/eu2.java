package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class eu2 extends c80 {
    public static final eu2 o = new eu2();

    private eu2() {
    }

    @Override // defpackage.c80
    public void X(z70 z70Var, Runnable runnable) {
        j53 j53Var = (j53) z70Var.b(j53.o);
        if (j53Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        j53Var.n = true;
    }

    @Override // defpackage.c80
    public boolean h0(z70 z70Var) {
        return false;
    }

    @Override // defpackage.c80
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
