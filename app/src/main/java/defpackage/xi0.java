package defpackage;

import defpackage.oc2;
import defpackage.oj2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class xi0 extends su1 {
    private final oc2 l;
    private final t51 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi0(final String str, final int i) {
        super(str, null, i, 2, null);
        v11.e(str, "name");
        this.l = oc2.b.a;
        this.m = w51.a(new jr0() { // from class: wi0
            @Override // defpackage.jr0
            public final Object b() {
                fc2[] w;
                w = xi0.w(i, str, this);
                return w;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fc2[] w(int i, String str, xi0 xi0Var) {
        fc2[] fc2VarArr = new fc2[i];
        for (int i2 = 0; i2 < i; i2++) {
            fc2VarArr[i2] = lc2.c(str + '.' + xi0Var.e(i2), oj2.c.a, new fc2[0], null, 8, null);
        }
        return fc2VarArr;
    }

    private final fc2[] x() {
        return (fc2[]) this.m.getValue();
    }

    @Override // defpackage.su1, defpackage.fc2
    public oc2 c() {
        return this.l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof fc2)) {
            return false;
        }
        fc2 fc2Var = (fc2) obj;
        return fc2Var.c() == oc2.b.a && v11.a(a(), fc2Var.a()) && v11.a(mu1.a(this), mu1.a(fc2Var));
    }

    @Override // defpackage.su1, defpackage.fc2
    public fc2 f(int i) {
        return x()[i];
    }

    @Override // defpackage.su1
    public int hashCode() {
        int hashCode = a().hashCode();
        int i = 1;
        for (String str : jc2.b(this)) {
            int i2 = i * 31;
            i = i2 + (str != null ? str.hashCode() : 0);
        }
        return (hashCode * 31) + i;
    }

    @Override // defpackage.su1
    public String toString() {
        return j10.X(jc2.b(this), ", ", a() + '(', ")", 0, null, null, 56, null);
    }
}
