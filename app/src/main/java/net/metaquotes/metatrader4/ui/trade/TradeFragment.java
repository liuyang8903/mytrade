package net.metaquotes.metatrader4.ui.trade;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.FragmentActivity;
import defpackage.c03;
import defpackage.d82;
import defpackage.du1;
import defpackage.h02;
import defpackage.hl3;
import defpackage.lc1;
import defpackage.lj1;
import defpackage.lm0;
import defpackage.ml1;
import defpackage.p33;
import defpackage.q33;
import defpackage.qw2;
import defpackage.s33;
import defpackage.t33;
import defpackage.u20;
import defpackage.v33;
import defpackage.zh1;
import defpackage.zr2;
import net.metaquotes.common.ui.Toolbar;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.SelectedRecord;
import net.metaquotes.metatrader4.types.TradeInfoRecord;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.ui.MainActivity;
import net.metaquotes.metatrader4.ui.common.EmptyDataStub;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TradeFragment extends net.metaquotes.metatrader4.ui.trade.f implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    private s33 J0;
    private t33 K0;
    private zr2 L0;
    private final TradeInfoRecord M0;
    h02 N0;
    protected final d82 O0;
    private final d82 P0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            TradeFragment.this.V2();
            if (ml1.j() && TradeFragment.this.K0 != null) {
                TradeFragment.this.K0.l();
            }
            TradeFragment.this.v2();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements d82 {
        b() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            if (i == 0) {
                TradeFragment.this.Z2();
            } else {
                TradeFragment.this.Y2();
            }
            TradeFragment.this.V2();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements hl3.a {
        c() {
        }

        @Override // hl3.a
        public void a(int i) {
            zr2.a aVar = (zr2.a) TradeFragment.this.L0.getItem(i);
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (aVar == null || r0 == null) {
                return;
            }
            int tradeSortMode = r0.tradeSortMode();
            boolean tradeSortDirection = r0.tradeSortDirection();
            Settings.o("Trade.Sort", aVar.b);
            Settings.m("Trade.Sort.Direction", (tradeSortMode == aVar.b) ^ tradeSortDirection);
            int i2 = aVar.b;
            r0.tradeSort(i2, (tradeSortMode == i2) ^ tradeSortDirection);
            TradeFragment.this.Z2();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements DialogInterface.OnClickListener {
        final /* synthetic */ TradeRecord m;
        final /* synthetic */ lj1 n;

        d(TradeRecord tradeRecord, lj1 lj1Var) {
            this.m = tradeRecord;
            this.n = lj1Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            TradeFragment.this.P2(this.m, this.n.d(i));
            dialogInterface.dismiss();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private enum e {
        UNKNOWN,
        POSITIVE,
        NEGATIVE
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class f extends qw2 {
        private ListView C;
        private TradeRecord D;

        public f(ListView listView, int i) {
            super(listView, i);
            this.C = listView;
            this.D = null;
        }

        private TradeRecord s(int i) {
            int i2 = i - (!ml1.j() ? 1 : 0);
            if (TradeFragment.this.K0.getItemViewType(i2) == 0) {
                return null;
            }
            return (TradeRecord) TradeFragment.this.K0.getItem(i2);
        }

        @Override // defpackage.qw2, defpackage.pw2
        protected boolean j(View view, MotionEvent motionEvent) {
            this.D = s(this.C.getPositionForView(view));
            return super.j(view, motionEvent);
        }

        @Override // defpackage.qw2
        public void p(View view, int i) {
            int id;
            super.p(view, i);
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt != null && ((id = childAt.getId()) == R.id.add || id == R.id.close || id == R.id.edit)) {
                        TradeRecord tradeRecord = this.D;
                        boolean z = tradeRecord == null || tradeRecord.r;
                        if (r0 != null && r0.tradeAllowed() && z) {
                            childAt.setVisibility(0);
                        } else {
                            childAt.setVisibility(8);
                        }
                    }
                }
            }
        }

        @Override // defpackage.qw2
        public void r(View view, int i) {
            if (view == null || i < 0 || TradeFragment.this.K0 == null) {
                super.r(view, i);
                return;
            }
            TradeRecord s = s(i);
            if (s == null) {
                return;
            }
            switch (view.getId()) {
                case R.id.add /* 2131361948 */:
                    TradeFragment.this.N0.d(s.c);
                    break;
                case R.id.close /* 2131362143 */:
                    if (s.e > 1) {
                        TradeFragment tradeFragment = TradeFragment.this;
                        tradeFragment.N0.e(s.c, tradeFragment.M());
                        break;
                    } else {
                        TradeFragment.this.N0.b(s.c);
                        break;
                    }
                case R.id.delete_button /* 2131362219 */:
                    return;
                case R.id.edit /* 2131362277 */:
                    TradeFragment.this.N0.f(s.c);
                    break;
                case R.id.to_chart /* 2131363182 */:
                    TradeFragment.this.O2(s.a);
                    break;
            }
            super.r(view, i);
        }
    }

    public TradeFragment() {
        super(2, true);
        this.L0 = null;
        this.M0 = new TradeInfoRecord();
        this.O0 = new a();
        this.P0 = new b();
    }

    private static int Q2(e eVar) {
        int ordinal = eVar.ordinal();
        return ordinal != 1 ? ordinal != 2 ? R.color.gray_6 : R.color.nav_bar_text_profit_negative : R.color.nav_bar_text_profit_positive;
    }

    private void R2(boolean z, boolean z2) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        View findViewById = s0.findViewById(R.id.trades);
        EmptyDataStub emptyDataStub = (EmptyDataStub) s0.findViewById(R.id.empty_data_stub);
        View findViewById2 = s0.findViewById(R.id.no_content);
        View findViewById3 = s0.findViewById(R.id.header);
        View findViewById4 = s0.findViewById(R.id.divider);
        if (findViewById == null || emptyDataStub == null || findViewById2 == null || findViewById3 == null) {
            return;
        }
        if (!z) {
            findViewById.setVisibility(8);
            emptyDataStub.h(EmptyDataStub.a.p);
            findViewById2.setVisibility(0);
            findViewById3.setVisibility(8);
            findViewById4.setVisibility(8);
            return;
        }
        findViewById2.setVisibility(8);
        if (findViewById.getVisibility() != 0) {
            findViewById.setVisibility(0);
        }
        if (z2) {
            emptyDataStub.h(EmptyDataStub.a.p);
        } else {
            emptyDataStub.g();
        }
        if (ml1.j()) {
            findViewById3.setVisibility(0);
            findViewById4.setVisibility(0);
        }
    }

    private void S2(String str, int i) {
        super.z2(str);
        T2(i);
    }

    private void T2(int i) {
        Toolbar t2 = t2();
        if (t2 != null) {
            t2.setSubTitleColor(i);
        }
    }

    private void U2() {
        if (ml1.j()) {
            return;
        }
        this.y0.d(R.id.content, R.id.nav_chart, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V2() {
        net.metaquotes.metatrader4.terminal.a r0;
        AccountRecord accountsGet;
        if (ml1.j() || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null) {
            return;
        }
        long h = r0.h();
        if (h == 0 || (accountsGet = r0.accountsGet(h)) == null || !r0.tradeGetInfo(this.M0)) {
            return;
        }
        W2(r0, accountsGet, this.M0);
    }

    private void W2(net.metaquotes.metatrader4.terminal.a aVar, AccountRecord accountRecord, TradeInfoRecord tradeInfoRecord) {
        boolean tradePositionExist = aVar.tradePositionExist();
        boolean z = aVar.networkConnectionState() == 3;
        double d2 = tradeInfoRecord.f;
        e eVar = e.UNKNOWN;
        if (z) {
            if (d2 >= 0.0d) {
                eVar = e.POSITIVE;
            } else if (d2 < 0.0d) {
                eVar = e.NEGATIVE;
            }
        }
        int Q2 = Q2(eVar);
        if (!tradePositionExist) {
            z2(null);
            return;
        }
        S2(c03.n(d2, tradeInfoRecord.a, 0) + " " + accountRecord.u, Q2);
    }

    private void X2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        int tradeSortMode = r0.tradeSortMode();
        zr2 zr2Var = this.L0;
        if (zr2Var != null) {
            zr2Var.a(tradeSortMode, r0.tradeSortDirection());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y2() {
        View s0;
        s33 s33Var = this.J0;
        if (s33Var != null) {
            s33Var.b();
        }
        t33 t33Var = this.K0;
        if (t33Var != null) {
            t33Var.l();
        }
        if (this.K0 == null || (s0 = s0()) == null) {
            return;
        }
        this.K0.i();
        ListView listView = (ListView) s0.findViewById(R.id.trades);
        if (listView == null) {
            return;
        }
        for (int i = 0; i < listView.getChildCount(); i++) {
            View childAt = listView.getChildAt(i);
            if (!ml1.j()) {
                View findViewById = childAt.findViewById(R.id.trade_record);
                if (findViewById != null) {
                    findViewById.invalidate();
                }
            } else if (childAt instanceof v33) {
                ((v33) childAt).w();
            } else {
                this.K0.n(childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2() {
        s33 s33Var = this.J0;
        if (s33Var != null) {
            s33Var.b();
        }
        t33 t33Var = this.K0;
        if (t33Var != null) {
            t33Var.l();
        }
        t33 t33Var2 = this.K0;
        if (t33Var2 != null) {
            if (t33Var2.m()) {
                R2(true, this.K0.isEmpty());
            } else {
                R2(false, false);
            }
        }
        X2();
    }

    public void O2(String str) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            MQString mQString = new MQString();
            mQString.a(str);
            r0.historyChartSymbol(mQString);
            mQString.e();
            r0.b(3000);
        }
        U2();
    }

    public boolean P2(TradeRecord tradeRecord, int i) {
        switch (i) {
            case R.id.menu_close /* 2131362547 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.N0.b(tradeRecord.c);
                    break;
                }
                break;
            case R.id.menu_close_by /* 2131362548 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.N0.c(tradeRecord.c);
                    break;
                }
                break;
            case R.id.menu_delete /* 2131362552 */:
                if (tradeRecord != null && tradeRecord.e > 1) {
                    this.N0.e(tradeRecord.c, M());
                    break;
                }
                break;
            case R.id.menu_modify /* 2131362571 */:
                if (tradeRecord != null) {
                    this.N0.f(tradeRecord.c);
                    break;
                }
                break;
            case R.id.menu_new_bases_order /* 2131362574 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.N0.d(tradeRecord.c);
                    break;
                }
                break;
            case R.id.menu_trade_chart /* 2131362594 */:
                if (tradeRecord != null) {
                    O2(tradeRecord.a);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_trade, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        Toolbar t2 = t2();
        if (t2 != null) {
            t2.setMenuLayout(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        FragmentActivity H;
        if (menuItem.getItemId() == R.id.menu_new_order) {
            this.N0.g(du1.a(net.metaquotes.metatrader4.terminal.a.r0()));
            return true;
        }
        if (menuItem.getItemId() != R.id.menu_trade_sort || (H = H()) == null) {
            return false;
        }
        View findViewById = H.findViewById(R.id.menu_trade_sort);
        hl3 hl3Var = new hl3(H);
        hl3Var.a(this.L0);
        hl3Var.b(new c());
        F2(hl3Var, findViewById);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        Publisher.unsubscribe(1000, this.P0);
        Publisher.unsubscribe(1, this.O0);
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        Publisher.subscribe(1000, this.P0);
        Publisher.subscribe(1, this.O0);
        Z2();
        V2();
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        B2(o0(R.string.tab_trade));
        if (!ml1.j()) {
            C2();
        }
        V2();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.tradeSort(Settings.c("Trade.Sort", 1), Settings.a("Trade.Sort.Direction", true));
        }
        X2();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        T2(R.color.nav_bar_text);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        Context context = view.getContext();
        this.J0 = new s33(context);
        this.K0 = new t33(context);
        this.L0 = new zr2(context, false);
        ListView listView = (ListView) view.findViewById(R.id.trades);
        if (listView != null) {
            net.metaquotes.metatrader4.ui.a.l(listView).c().a();
            new lc1(listView, R.id.list_view_state_trade).a(t0());
            if (!ml1.j()) {
                listView.addHeaderView(this.J0, null, false);
            }
            listView.setAdapter((ListAdapter) this.K0);
            listView.setOnItemClickListener(this);
        }
        if (ml1.j()) {
            ((ViewGroup) view.findViewById(R.id.header)).addView(this.K0.f());
            Toolbar t2 = t2();
            if (t2 != null) {
                t2.setVisibility(8);
                t2.setMenuLayout((ViewGroup) Q1().findViewById(R.id.bottom_menu));
            }
        } else {
            View findViewById = view.findViewById(R.id.header);
            View findViewById2 = view.findViewById(R.id.divider);
            if (findViewById2 != null) {
                findViewById2.setVisibility(8);
            }
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            if (listView != null) {
                listView.setOnTouchListener(new f(listView, R.id.delete_button));
                listView.setOnItemLongClickListener(this);
            }
        }
        lm0.b.TRADE.e();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (view == null) {
            return;
        }
        if (!ml1.j() || this.K0 == null) {
            View findViewById = view.findViewById(R.id.trade_record);
            if (findViewById != null && (findViewById instanceof TradeRecordView)) {
                if (this.K0 != null) {
                    Object tag = findViewById.getTag();
                    if (tag instanceof TradeRecord) {
                        this.K0.j(((TradeRecord) tag).c);
                    }
                }
                ((TradeRecordView) findViewById).o();
                return;
            }
            return;
        }
        Object tag2 = view.getTag();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        boolean z = r0 != null && r0.tradeAllowed();
        if (tag2 instanceof TradeRecord) {
            TradeRecord tradeRecord = (TradeRecord) tag2;
            t33 t33Var = this.K0;
            int d2 = t33Var.d(t33Var.g());
            if (d2 == 1 && z) {
                this.N0.f(tradeRecord.c);
                return;
            }
            if (d2 == 2 && z) {
                if (tradeRecord.d()) {
                    this.N0.e(tradeRecord.c, M());
                    return;
                } else {
                    this.N0.b(tradeRecord.c);
                    return;
                }
            }
            q33 q33Var = new q33(R1());
            q33Var.h(new p33(this.N0, M()));
            if (tradeRecord.d()) {
                q33Var.i(tradeRecord, false);
            } else {
                q33Var.j(tradeRecord, false);
            }
            View contentView = q33Var.getContentView();
            MainActivity mainActivity = (MainActivity) H();
            if (mainActivity == null || contentView == null) {
                return;
            }
            mainActivity.y0(q33Var, view, this.K0.h() - (contentView.getMeasuredWidth() / 2), -(contentView.getMeasuredHeight() + view.getMeasuredHeight()));
        }
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        TradeRecord tradeRecord;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        FragmentActivity H = H();
        if (r0 == null || H == null) {
            return false;
        }
        if (!ml1.j()) {
            i--;
        }
        boolean tradeAllowed = r0.tradeAllowed();
        if (this.K0.getItemViewType(i) == 0 || (tradeRecord = (TradeRecord) this.K0.getItem(i)) == null) {
            return false;
        }
        lj1 lj1Var = new lj1(H);
        if (tradeRecord.r) {
            if (tradeRecord.e <= 1) {
                lj1Var.c(H.getString(R.string.position_close), R.id.menu_close, tradeAllowed);
                if (r0.tradeIsCloseByEnabled(tradeRecord.c)) {
                    lj1Var.c(H.getString(R.string.position_close_by), R.id.menu_close_by, tradeAllowed);
                }
                MQString mQString = new MQString();
                mQString.a(tradeRecord.a);
                SelectedRecord selectedGet = r0.selectedGet(mQString);
                if (selectedGet != null && selectedGet.f() >= 0) {
                    lj1Var.c(H.getString(R.string.position_trade), R.id.menu_new_bases_order, tradeAllowed);
                }
                lj1Var.c(H.getString(R.string.order_modify), R.id.menu_modify, tradeAllowed);
            } else {
                lj1Var.c(H.getString(R.string.order_modify), R.id.menu_modify, tradeAllowed);
                lj1Var.c(H.getString(R.string.order_delete), R.id.menu_delete, tradeAllowed);
            }
        }
        lj1Var.a(H.getString(R.string.chart), R.id.menu_trade_chart);
        zh1 zh1Var = new zh1(H);
        zh1Var.u(tradeRecord.a + ", " + tradeRecord.b());
        zh1Var.c(lj1Var, new d(tradeRecord, lj1Var));
        zh1Var.a().show();
        return true;
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        u20 u20Var = new u20(r2());
        int i = ml1.j() ? R.color.gray_6 : R.color.toolbar_icon_selector;
        boolean z = false;
        MenuItem add = menu.add(0, R.id.menu_trade_sort, 1, R.string.sort);
        add.setIcon(u20Var.c(R.drawable.ic_menu_sort, i));
        add.setShowAsAction(6);
        MenuItem add2 = menu.add(0, R.id.menu_new_order, 1, R.string.new_order);
        if (r0.tradeAllowed() && r0.selectedHasTradable()) {
            z = true;
        }
        add2.setEnabled(z);
        add2.setIcon(u20Var.c(R.drawable.ic_actionbar_new_order, i));
        add2.setShowAsAction(6);
    }
}
