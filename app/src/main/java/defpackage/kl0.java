package defpackage;

import defpackage.nv2;
import defpackage.pn2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class kl0 extends x22 {
    private final pn2 l;
    private final ra1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl0(final String str, final int i) {
        super(str, null, i, 2, null);
        k61.e(str, "name");
        this.l = pn2.b.a;
        this.m = va1.a(new lv0() { // from class: jl0
            @Override // defpackage.lv0
            public final Object invoke() {
                gn2[] w;
                w = kl0.w(i, str, this);
                return w;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gn2[] w(int i, String str, kl0 kl0Var) {
        gn2[] gn2VarArr = new gn2[i];
        for (int i2 = 0; i2 < i; i2++) {
            gn2VarArr[i2] = mn2.c(str + '.' + kl0Var.e(i2), nv2.c.a, new gn2[0], null, 8, null);
        }
        return gn2VarArr;
    }

    private final gn2[] x() {
        return (gn2[]) this.m.getValue();
    }

    @Override // defpackage.x22, defpackage.gn2
    public pn2 c() {
        return this.l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof gn2)) {
            return false;
        }
        gn2 gn2Var = (gn2) obj;
        return gn2Var.c() == pn2.b.a && k61.a(a(), gn2Var.a()) && k61.a(r22.a(this), r22.a(gn2Var));
    }

    @Override // defpackage.x22, defpackage.gn2
    public gn2 f(int i) {
        return x()[i];
    }

    @Override // defpackage.x22
    public int hashCode() {
        int hashCode = a().hashCode();
        int i = 1;
        for (String str : kn2.b(this)) {
            int i2 = i * 31;
            i = i2 + (str != null ? str.hashCode() : 0);
        }
        return (hashCode * 31) + i;
    }

    @Override // defpackage.x22
    public String toString() {
        return j20.c0(kn2.b(this), ", ", a() + '(', ")", 0, null, null, 56, null);
    }
}
