package defpackage;

import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class h53 implements ir1 {
    private final int a;
    private final int b;
    private final int c;

    public h53(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // defpackage.ir1
    public hr1 a(qr1 qr1Var, int i) {
        k61.e(qr1Var, "inflater");
        hr1 b = qr1Var.b(this.a);
        int i2 = i == R.id.content ? this.b : this.c;
        b.K(qr1Var.b(R.navigation.stub));
        b.W(i2);
        return b;
    }
}
