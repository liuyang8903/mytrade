package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class lv0 extends o50 implements jv0 {
    public o50[] G0 = new o50[4];
    public int H0 = 0;

    @Override // defpackage.jv0
    public void a(o50 o50Var) {
        if (o50Var == this || o50Var == null) {
            return;
        }
        int i = this.H0 + 1;
        o50[] o50VarArr = this.G0;
        if (i > o50VarArr.length) {
            this.G0 = (o50[]) Arrays.copyOf(o50VarArr, o50VarArr.length * 2);
        }
        o50[] o50VarArr2 = this.G0;
        int i2 = this.H0;
        o50VarArr2[i2] = o50Var;
        this.H0 = i2 + 1;
    }

    @Override // defpackage.jv0
    public void b() {
        this.H0 = 0;
        Arrays.fill(this.G0, (Object) null);
    }

    @Override // defpackage.o50
    public void l(o50 o50Var, HashMap hashMap) {
        super.l(o50Var, hashMap);
        lv0 lv0Var = (lv0) o50Var;
        this.H0 = 0;
        int i = lv0Var.H0;
        for (int i2 = 0; i2 < i; i2++) {
            a((o50) hashMap.get(lv0Var.G0[i2]));
        }
    }

    @Override // defpackage.jv0
    public void c(p50 p50Var) {
    }
}
