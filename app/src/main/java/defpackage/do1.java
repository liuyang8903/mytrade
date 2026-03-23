package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class do1 extends h implements t21 {
    public static final do1 n = new do1();

    private do1() {
        super(t21.d);
    }

    @Override // defpackage.t21
    public boolean a() {
        return true;
    }

    @Override // defpackage.t21
    public vz b0(xz xzVar) {
        return eo1.m;
    }

    @Override // defpackage.t21
    public ke0 c0(lr0 lr0Var) {
        return eo1.m;
    }

    @Override // defpackage.t21
    public ke0 g(boolean z, boolean z2, lr0 lr0Var) {
        return eo1.m;
    }

    @Override // defpackage.t21
    public t21 getParent() {
        return null;
    }

    @Override // defpackage.t21
    public boolean isCancelled() {
        return false;
    }

    @Override // defpackage.t21
    public Object n(n70 n70Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.t21
    public CancellationException r() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.t21
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.t21
    public void c(CancellationException cancellationException) {
    }
}
