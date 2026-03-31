package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class lx2 implements ss2 {
    private final ss2 b;
    private final Object c;

    public lx2(ss2 ss2Var) {
        k61.e(ss2Var, "delegate");
        this.b = ss2Var;
        this.c = new Object();
    }

    @Override // defpackage.ss2
    public /* synthetic */ qs2 a(aj3 aj3Var) {
        return rs2.a(this, aj3Var);
    }

    @Override // defpackage.ss2
    public qs2 b(uh3 uh3Var) {
        qs2 b;
        k61.e(uh3Var, "id");
        synchronized (this.c) {
            b = this.b.b(uh3Var);
        }
        return b;
    }

    @Override // defpackage.ss2
    public qs2 c(uh3 uh3Var) {
        qs2 c;
        k61.e(uh3Var, "id");
        synchronized (this.c) {
            c = this.b.c(uh3Var);
        }
        return c;
    }

    @Override // defpackage.ss2
    public boolean d(uh3 uh3Var) {
        boolean d;
        k61.e(uh3Var, "id");
        synchronized (this.c) {
            d = this.b.d(uh3Var);
        }
        return d;
    }

    @Override // defpackage.ss2
    public List remove(String str) {
        List remove;
        k61.e(str, "workSpecId");
        synchronized (this.c) {
            remove = this.b.remove(str);
        }
        return remove;
    }
}
