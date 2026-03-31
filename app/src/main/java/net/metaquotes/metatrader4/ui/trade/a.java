package net.metaquotes.metatrader4.ui.trade;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.d82;
import defpackage.jg2;
import defpackage.qm2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.SelectedRecord;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.types.TradeSymbol;
import net.metaquotes.metatrader4.types.TradeTransaction;
import net.metaquotes.metatrader4.ui.trade.widgets.TickChartView;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a extends c implements d82 {
    protected TradeTransaction J0;
    protected SelectedRecord K0;
    private View L0;
    private TickChartView M0;
    jg2 N0;

    public a() {
        super(2);
        this.L0 = null;
        this.M0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void M2() {
        /*
            r6 = this;
            r0 = 0
            android.content.res.Resources r1 = r6.i0()     // Catch: java.lang.IllegalStateException -> L10
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.IllegalStateException -> L10
            int r1 = r1.orientation     // Catch: java.lang.IllegalStateException -> L10
            r2 = 2
            if (r1 != r2) goto L30
            r1 = 1
            goto L31
        L10:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "get screen orientation failed ["
            r2.append(r3)
            java.lang.String r1 = r1.getMessage()
            r2.append(r1)
            java.lang.String r1 = "]"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "Charts"
            net.metaquotes.metatrader4.tools.Journal.add(r2, r1)
        L30:
            r1 = r0
        L31:
            android.view.View r2 = r6.s0()
            if (r2 != 0) goto L39
            r2 = 0
            goto L40
        L39:
            r3 = 2131363046(0x7f0a04e6, float:1.834589E38)
            android.view.View r2 = r2.findViewById(r3)
        L40:
            boolean r3 = defpackage.ml1.j()
            if (r3 != 0) goto L5d
            net.metaquotes.metatrader4.ui.trade.widgets.TickChartView r3 = r6.M0
            r4 = 8
            if (r3 == 0) goto L54
            if (r1 == 0) goto L50
            r5 = r4
            goto L51
        L50:
            r5 = r0
        L51:
            r3.setVisibility(r5)
        L54:
            if (r2 == 0) goto L5d
            if (r1 == 0) goto L59
            goto L5a
        L59:
            r0 = r4
        L5a:
            r2.setVisibility(r0)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.trade.a.M2():void");
    }

    protected void I2() {
        TickChartView tickChartView = this.M0;
        if (tickChartView != null) {
            tickChartView.invalidate();
        }
    }

    protected boolean J2(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        if (bundle.containsKey("trade_transaction")) {
            this.J0 = (TradeTransaction) bundle.getParcelable("trade_transaction");
        } else {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return false;
            }
            this.J0 = new TradeTransaction();
            if (bundle.containsKey("order")) {
                TradeRecord tradeGet = r0.tradeGet(bundle.getInt("order", -1));
                if (tradeGet != null) {
                    TradeTransaction tradeTransaction = this.J0;
                    tradeTransaction.t = tradeGet.g;
                    tradeTransaction.u = tradeGet.h;
                    tradeTransaction.m = tradeGet.c;
                    tradeTransaction.s = tradeGet.e;
                    tradeTransaction.q = tradeGet.f;
                    tradeTransaction.x = tradeGet.k;
                    tradeTransaction.v = tradeGet.m;
                    tradeTransaction.o = tradeGet.a;
                    tradeTransaction.p = tradeGet.b;
                    MQString mQString = new MQString();
                    mQString.a(tradeGet.a);
                    this.K0 = r0.selectedGet(mQString);
                    mQString.e();
                }
            } else {
                MQString mQString2 = new MQString();
                TradeTransaction tradeTransaction2 = this.J0;
                String string = bundle.getString("symbol");
                tradeTransaction2.o = string;
                if (string == null) {
                    mQString2.a(r0.Y());
                } else {
                    mQString2.a(this.J0.o);
                }
                this.K0 = r0.selectedGet(mQString2);
                mQString2.e();
                SelectedRecord selectedRecord = this.K0;
                if (selectedRecord != null) {
                    TradeTransaction tradeTransaction3 = this.J0;
                    tradeTransaction3.o = selectedRecord.b;
                    tradeTransaction3.p = selectedRecord.d;
                }
                if (this.J0.o == null) {
                    SelectedRecord selectedGetAt = r0.selectedGetAt(0);
                    this.K0 = selectedGetAt;
                    if (selectedGetAt != null) {
                        TradeTransaction tradeTransaction4 = this.J0;
                        tradeTransaction4.o = selectedGetAt.b;
                        tradeTransaction4.p = selectedGetAt.d;
                    }
                }
            }
            TradeTransaction tradeTransaction5 = this.J0;
            if (tradeTransaction5.q <= 0) {
                tradeTransaction5.q = Settings.c("Trade.Volume", 100);
            }
        }
        TradeTransaction tradeTransaction6 = this.J0;
        if (tradeTransaction6 != null) {
            tradeTransaction6.w = Settings.c("Trade.Deviation", 0);
        }
        return this.K0 != null;
    }

    protected void K2() {
        if (this.J0 == null) {
            this.N0.g(this);
        }
        Settings.r("Trade.SymbolName", this.J0.o);
        Settings.o("Trade.Volume", this.J0.q);
        Settings.o("Trade.Deviation", this.J0.w);
        NavHostFragment.o2(this).K(R.id.nav_order_send, new qm2(this.J0).b());
    }

    protected void L2(TradeSymbol tradeSymbol) {
        TickChartView tickChartView = this.M0;
        if (tickChartView == null) {
            return;
        }
        tickChartView.setCurrentSymbol(tradeSymbol.a);
        this.M0.b(this.K0);
    }

    protected void N2(SelectedRecord selectedRecord) {
        View view = this.L0;
        if (view != null) {
            view.setTag(selectedRecord);
        }
    }

    @Override // defpackage.d82
    public void a(int i, int i2, Object obj) {
        SelectedRecord selectedRecord;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (selectedRecord = this.K0) == null) {
            return;
        }
        if (r0.selectedUpdate(selectedRecord.a, selectedRecord)) {
            TickChartView tickChartView = this.M0;
            if (tickChartView != null) {
                tickChartView.b(this.K0);
            }
            O2(this.J0, this.K0);
        }
        View view = this.L0;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        Publisher.unsubscribe(9101, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        Publisher.subscribe(9101, this);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.tradeCheckTimeout();
        this.L0 = view.findViewById(R.id.quotes);
        M2();
        if (!J2(L())) {
            this.N0.d(R.id.content, R.id.nav_accounts, null);
        }
        TickChartView tickChartView = (TickChartView) view.findViewById(R.id.tick_chart);
        this.M0 = tickChartView;
        if (tickChartView != null) {
            tickChartView.setTradeParams(this.J0);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        M2();
    }

    public a(boolean z) {
        super(2, z);
        this.L0 = null;
        this.M0 = null;
    }

    protected void O2(TradeTransaction tradeTransaction, SelectedRecord selectedRecord) {
    }
}
