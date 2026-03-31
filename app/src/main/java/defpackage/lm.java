package defpackage;

import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class lm implements ir1 {
    @Override // defpackage.ir1
    public hr1 a(qr1 qr1Var, int i) {
        k61.e(qr1Var, "inflater");
        hr1 b = qr1Var.b(R.navigation.quotes);
        b.K(qr1Var.b(R.navigation.trade));
        b.K(qr1Var.b(R.navigation.charts));
        b.K(qr1Var.b(R.navigation.journal));
        b.W(b(i));
        return b;
    }

    public final int b(int i) {
        return i != R.id.content ? i != R.id.content_bottom ? R.id.nav_chart : R.id.nav_trade : R.id.nav_quotes;
    }
}
