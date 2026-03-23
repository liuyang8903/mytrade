package defpackage;

import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class os2 implements al1 {
    private final int a;
    private final int b;
    private final int c;

    public os2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // defpackage.al1
    public zk1 a(il1 il1Var, int i) {
        v11.e(il1Var, "inflater");
        zk1 b = il1Var.b(this.a);
        int i2 = i == R.id.content ? this.b : this.c;
        b.I(il1Var.b(R.navigation.stub));
        b.V(i2);
        return b;
    }
}
