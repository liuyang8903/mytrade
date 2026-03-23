package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class r01 extends su1 {
    private final boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r01(String str, ys0 ys0Var) {
        super(str, ys0Var, 1);
        v11.e(str, "name");
        v11.e(ys0Var, "generatedSerializer");
        this.l = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r01)) {
            return false;
        }
        fc2 fc2Var = (fc2) obj;
        if (!v11.a(a(), fc2Var.a())) {
            return false;
        }
        r01 r01Var = (r01) obj;
        if (!r01Var.v() || !Arrays.equals(r(), r01Var.r()) || d() != fc2Var.d()) {
            return false;
        }
        int d = d();
        for (int i = 0; i < d; i++) {
            if (!v11.a(f(i).a(), fc2Var.f(i).a()) || !v11.a(f(i).c(), fc2Var.f(i).c())) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.su1
    public int hashCode() {
        return super.hashCode() * 31;
    }

    public boolean v() {
        return this.l;
    }
}
