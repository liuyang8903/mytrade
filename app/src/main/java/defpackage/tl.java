package defpackage;

import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tl implements al1 {
    @Override // defpackage.al1
    public zk1 a(il1 il1Var, int i) {
        v11.e(il1Var, "inflater");
        zk1 b = il1Var.b(R.navigation.quotes);
        b.I(il1Var.b(R.navigation.trade));
        b.I(il1Var.b(R.navigation.charts));
        b.I(il1Var.b(R.navigation.journal));
        b.V(b(i));
        return b;
    }

    public final int b(int i) {
        return i != R.id.content ? i != R.id.content_bottom ? R.id.nav_chart : R.id.nav_trade : R.id.nav_quotes;
    }
}
