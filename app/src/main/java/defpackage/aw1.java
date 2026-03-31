package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class aw1 extends h implements p71 {
    public static final aw1 n = new aw1();

    private aw1() {
        super(p71.d);
    }

    @Override // defpackage.p71
    public boolean b() {
        return true;
    }

    @Override // defpackage.p71
    public n00 g0(p00 p00Var) {
        return bw1.m;
    }

    @Override // defpackage.p71
    public og0 h0(nv0 nv0Var) {
        return bw1.m;
    }

    @Override // defpackage.p71
    public boolean isCancelled() {
        return false;
    }

    @Override // defpackage.p71
    public og0 l(boolean z, boolean z2, nv0 nv0Var) {
        return bw1.m;
    }

    @Override // defpackage.p71
    public boolean start() {
        return false;
    }

    @Override // defpackage.p71
    public Object t(s80 s80Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.p71
    public CancellationException v() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.p71
    public void e(CancellationException cancellationException) {
    }
}
