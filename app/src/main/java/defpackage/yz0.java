package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yz0 extends v60 implements wz0 {
    public v60[] T0 = new v60[4];
    public int U0 = 0;

    @Override // defpackage.wz0
    public void a(v60 v60Var) {
        if (v60Var == this || v60Var == null) {
            return;
        }
        int i = this.U0 + 1;
        v60[] v60VarArr = this.T0;
        if (i > v60VarArr.length) {
            this.T0 = (v60[]) Arrays.copyOf(v60VarArr, v60VarArr.length * 2);
        }
        v60[] v60VarArr2 = this.T0;
        int i2 = this.U0;
        v60VarArr2[i2] = v60Var;
        this.U0 = i2 + 1;
    }

    @Override // defpackage.wz0
    public void b() {
        this.U0 = 0;
        Arrays.fill(this.T0, (Object) null);
    }

    @Override // defpackage.v60
    public void m(v60 v60Var, HashMap hashMap) {
        super.m(v60Var, hashMap);
        yz0 yz0Var = (yz0) v60Var;
        this.U0 = 0;
        int i = yz0Var.U0;
        for (int i2 = 0; i2 < i; i2++) {
            a((v60) hashMap.get(yz0Var.T0[i2]));
        }
    }

    public void m1(ArrayList arrayList, int i, yd3 yd3Var) {
        for (int i2 = 0; i2 < this.U0; i2++) {
            yd3Var.a(this.T0[i2]);
        }
        for (int i3 = 0; i3 < this.U0; i3++) {
            py0.a(this.T0[i3], i, arrayList, yd3Var);
        }
    }

    public int n1(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.U0; i4++) {
            v60 v60Var = this.T0[i4];
            if (i == 0 && (i3 = v60Var.Q0) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = v60Var.R0) != -1) {
                return i2;
            }
        }
        return -1;
    }

    public void c(w60 w60Var) {
    }
}
