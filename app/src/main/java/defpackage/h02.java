package defpackage;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import defpackage.rr1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.types.TradeTransaction;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class h02 {
    private final jg2 a;

    public h02(jg2 jg2Var) {
        this.a = jg2Var;
    }

    private int a() {
        return R.id.content;
    }

    public void b(int i) {
        if (h()) {
            return;
        }
        eu1 eu1Var = new eu1();
        eu1Var.l(i);
        eu1Var.k(1);
        this.a.b(a(), R.id.nav_order, eu1Var.b(), new rr1.a().g(R.id.nav_order, true).a());
    }

    public void c(int i) {
        if (h()) {
            return;
        }
        eu1 eu1Var = new eu1();
        eu1Var.l(i);
        this.a.b(a(), R.id.nav_order_close_by, eu1Var.b(), new rr1.a().g(R.id.nav_order, true).a());
    }

    public void d(int i) {
        if (h()) {
            return;
        }
        eu1 eu1Var = new eu1();
        eu1Var.l(i);
        this.a.b(a(), R.id.nav_order, eu1Var.b(), new rr1.a().g(R.id.nav_order, true).a());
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
        d02 d02Var = new d02();
        d02Var.X1(bundle);
        d02Var.A2(fragmentManager, "");
    }

    public void f(int i) {
        if (h()) {
            return;
        }
        eu1 eu1Var = new eu1();
        eu1Var.l(i);
        eu1Var.k(4);
        this.a.b(a(), R.id.nav_order, eu1Var.b(), new rr1.a().g(R.id.nav_order, true).a());
    }

    public void g(String str) {
        a r0;
        if (h() || (r0 = a.r0()) == null) {
            return;
        }
        MQString mQString = new MQString();
        mQString.a(str);
        eu1 eu1Var = new eu1();
        if (str != null && r0.selectedIsTradable(mQString)) {
            eu1Var.m(str);
        }
        mQString.e();
        this.a.b(a(), R.id.nav_order, eu1Var.b(), new rr1.a().g(R.id.nav_order, true).a());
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
