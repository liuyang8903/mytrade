package defpackage;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import defpackage.jl1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.types.TradeTransaction;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class hs1 {
    private final e62 a;

    public hs1(e62 e62Var) {
        this.a = e62Var;
    }

    private int a() {
        return R.id.content;
    }

    public void b(int i) {
        if (h()) {
            return;
        }
        pn1 pn1Var = new pn1();
        pn1Var.l(i);
        pn1Var.k(1);
        this.a.b(a(), R.id.nav_order, pn1Var.b(), new jl1.a().g(R.id.nav_order, true).a());
    }

    public void c(int i) {
        if (h()) {
            return;
        }
        pn1 pn1Var = new pn1();
        pn1Var.l(i);
        this.a.b(a(), R.id.nav_order_close_by, pn1Var.b(), new jl1.a().g(R.id.nav_order, true).a());
    }

    public void d(int i) {
        if (h()) {
            return;
        }
        pn1 pn1Var = new pn1();
        pn1Var.l(i);
        this.a.b(a(), R.id.nav_order, pn1Var.b(), new jl1.a().g(R.id.nav_order, true).a());
    }

    public void e(int i, FragmentManager fragmentManager) {
        a r0;
        TradeRecord tradeGet;
        if (h() || (r0 = a.r0()) == null || (tradeGet = r0.tradeGet(i)) == null || !tradeGet.d()) {
            return;
        }
        TradeTransaction tradeTransaction = new TradeTransaction();
        tradeTransaction.m = tradeGet.c;
        tradeTransaction.o = tradeGet.a;
        tradeTransaction.p = tradeGet.b;
        tradeTransaction.s = tradeGet.e;
        tradeTransaction.q = tradeGet.f;
        tradeTransaction.t = tradeGet.g;
        tradeTransaction.u = tradeGet.h;
        tradeTransaction.v = tradeGet.m;
        tradeTransaction.x = tradeGet.k;
        tradeTransaction.r = 72;
        Bundle bundle = new Bundle();
        bundle.putParcelable("transaction", tradeTransaction);
        ds1 ds1Var = new ds1();
        ds1Var.X1(bundle);
        ds1Var.B2(fragmentManager, "");
    }

    public void f(int i) {
        if (h()) {
            return;
        }
        pn1 pn1Var = new pn1();
        pn1Var.l(i);
        pn1Var.k(4);
        this.a.b(a(), R.id.nav_order, pn1Var.b(), new jl1.a().g(R.id.nav_order, true).a());
    }

    public void g(String str) {
        a r0;
        if (h() || (r0 = a.r0()) == null) {
            return;
        }
        MQString mQString = new MQString();
        mQString.a(str);
        pn1 pn1Var = new pn1();
        if (str != null && r0.selectedIsTradable(mQString)) {
            pn1Var.m(str);
        }
        mQString.e();
        this.a.b(a(), R.id.nav_order, pn1Var.b(), new jl1.a().g(R.id.nav_order, true).a());
    }

    public boolean h() {
        a r0 = a.r0();
        if (r0 == null) {
            return true;
        }
        if (r0.isRiskAccepted()) {
            return false;
        }
        long h = r0.h();
        String p = r0.p();
        Bundle bundle = new Bundle();
        bundle.putLong("account", h);
        bundle.putString("server", p);
        this.a.d(a(), R.id.nav_risk_warning, bundle);
        return true;
    }
}
