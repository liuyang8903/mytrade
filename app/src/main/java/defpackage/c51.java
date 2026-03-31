package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c51 extends x22 {
    private final boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c51(String str, cx0 cx0Var) {
        super(str, cx0Var, 1);
        k61.e(str, "name");
        k61.e(cx0Var, "generatedSerializer");
        this.l = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c51)) {
            return false;
        }
        gn2 gn2Var = (gn2) obj;
        if (!k61.a(a(), gn2Var.a())) {
            return false;
        }
        c51 c51Var = (c51) obj;
        if (!c51Var.v() || !Arrays.equals(r(), c51Var.r()) || d() != gn2Var.d()) {
            return false;
        }
        int d = d();
        for (int i = 0; i < d; i++) {
            if (!k61.a(f(i).a(), gn2Var.f(i).a()) || !k61.a(f(i).c(), gn2Var.f(i).c())) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.x22
    public int hashCode() {
        return super.hashCode() * 31;
    }

    public boolean v() {
        return this.l;
    }
}
