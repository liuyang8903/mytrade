package net.metaquotes.metatrader4.ui.trade;

import android.app.AlertDialog;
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
import defpackage.dr2;
import defpackage.er2;
import defpackage.f53;
import defpackage.gr2;
import defpackage.hr2;
import defpackage.hs1;
import defpackage.i71;
import defpackage.jr2;
import defpackage.of1;
import defpackage.on1;
import defpackage.pk2;
import defpackage.rg2;
import defpackage.sy1;
import defpackage.u10;
import defpackage.vd1;
import defpackage.yj0;
import defpackage.yn2;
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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class TradeFragment extends net.metaquotes.metatrader4.ui.trade.f implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    private gr2 J0;
    private hr2 K0;
    private rg2 L0;
    private final TradeInfoRecord M0;
    hs1 N0;
    protected final sy1 O0;
    private final sy1 P0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            TradeFragment.this.U2();
            if (of1.j() && TradeFragment.this.K0 != null) {
                TradeFragment.this.K0.l();
            }
            TradeFragment.this.u2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements sy1 {
        b() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (i == 0) {
                TradeFragment.this.Y2();
            } else {
                TradeFragment.this.X2();
            }
            TradeFragment.this.U2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements f53.a {
        c() {
        }

        @Override // f53.a
        public void a(int i) {
            rg2.a aVar = (rg2.a) TradeFragment.this.L0.getItem(i);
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
            TradeFragment.this.Y2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements DialogInterface.OnClickListener {
        final /* synthetic */ TradeRecord m;
        final /* synthetic */ vd1 n;

        d(TradeRecord tradeRecord, vd1 vd1Var) {
            this.m = tradeRecord;
            this.n = vd1Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            TradeFragment.this.O2(this.m, this.n.d(i));
            dialogInterface.dismiss();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private enum e {
        UNKNOWN,
        POSITIVE,
        NEGATIVE
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class f extends pk2 {
        private ListView C;
        private TradeRecord D;

        public f(ListView listView, int i) {
            super(listView, i);
            this.C = listView;
            this.D = null;
        }

        private TradeRecord s(int i) {
            int i2 = i - (!of1.j() ? 1 : 0);
            if (TradeFragment.this.K0.getItemViewType(i2) == 0) {
                return null;
            }
            return (TradeRecord) TradeFragment.this.K0.getItem(i2);
        }

        @Override // defpackage.pk2, defpackage.ok2
        protected boolean j(View view, MotionEvent motionEvent) {
            this.D = s(this.C.getPositionForView(view));
            return super.j(view, motionEvent);
        }

        @Override // defpackage.pk2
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

        @Override // defpackage.pk2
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
                case R.id.add /* 2131361945 */:
                    TradeFragment.this.N0.d(s.c);
                    break;
                case R.id.close /* 2131362126 */:
                    if (s.e > 1) {
                        TradeFragment tradeFragment = TradeFragment.this;
                        tradeFragment.N0.e(s.c, tradeFragment.M());
                        break;
                    } else {
                        TradeFragment.this.N0.b(s.c);
                        break;
                    }
                case R.id.delete_button /* 2131362198 */:
                    return;
                case R.id.edit /* 2131362253 */:
                    TradeFragment.this.N0.f(s.c);
                    break;
                case R.id.to_chart /* 2131363131 */:
                    TradeFragment.this.N2(s.a);
                    break;
            }
            super.r(view, i);
        }
    }

    public TradeFragment() {
        super(true);
        this.L0 = null;
        this.M0 = new TradeInfoRecord();
        this.O0 = new a();
        this.P0 = new b();
    }

    private static int P2(e eVar) {
        int ordinal = eVar.ordinal();
        return ordinal != 1 ? ordinal != 2 ? R.color.gray_6 : R.color.nav_bar_text_profit_negative : R.color.nav_bar_text_profit_positive;
    }

    private void Q2(boolean z, boolean z2) {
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
        if (of1.j()) {
            findViewById3.setVisibility(0);
            findViewById4.setVisibility(0);
        }
    }

    private void R2(String str, int i) {
        super.y2(str);
        S2(i);
    }

    private void S2(int i) {
        Toolbar s2 = s2();
        if (s2 != null) {
            s2.setSubTitleColor(i);
        }
    }

    private void T2() {
        if (of1.j()) {
            return;
        }
        this.y0.d(R.id.content, R.id.nav_chart, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U2() {
        net.metaquotes.metatrader4.terminal.a r0;
        AccountRecord accountsGet;
        if (of1.j() || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null) {
            return;
        }
        long h = r0.h();
        if (h == 0 || (accountsGet = r0.accountsGet(h)) == null || !r0.tradeGetInfo(this.M0)) {
            return;
        }
        V2(r0, accountsGet, this.M0);
    }

    private void V2(net.metaquotes.metatrader4.terminal.a aVar, AccountRecord accountRecord, TradeInfoRecord tradeInfoRecord) {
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
        int P2 = P2(eVar);
        if (!tradePositionExist) {
            y2(null);
            return;
        }
        R2(yn2.n(d2, tradeInfoRecord.a, 0) + " " + accountRecord.u, P2);
    }

    private void W2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        int tradeSortMode = r0.tradeSortMode();
        rg2 rg2Var = this.L0;
        if (rg2Var != null) {
            rg2Var.a(tradeSortMode, r0.tradeSortDirection());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2() {
        View s0;
        gr2 gr2Var = this.J0;
        if (gr2Var != null) {
            gr2Var.b();
        }
        hr2 hr2Var = this.K0;
        if (hr2Var != null) {
            hr2Var.l();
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
            if (!of1.j()) {
                View findViewById = childAt.findViewById(R.id.trade_record);
                if (findViewById != null) {
                    findViewById.invalidate();
                }
            } else if (childAt instanceof jr2) {
                ((jr2) childAt).w();
            } else {
                this.K0.n(childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y2() {
        gr2 gr2Var = this.J0;
        if (gr2Var != null) {
            gr2Var.b();
        }
        hr2 hr2Var = this.K0;
        if (hr2Var != null) {
            hr2Var.l();
        }
        hr2 hr2Var2 = this.K0;
        if (hr2Var2 != null) {
            if (hr2Var2.m()) {
                Q2(true, this.K0.isEmpty());
            } else {
                Q2(false, false);
            }
        }
        W2();
    }

    public void N2(String str) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            MQString mQString = new MQString();
            mQString.a(str);
            r0.historyChartSymbol(mQString);
            mQString.e();
            r0.b(3000);
        }
        T2();
    }

    public boolean O2(TradeRecord tradeRecord, int i) {
        switch (i) {
            case R.id.menu_close /* 2131362516 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.N0.b(tradeRecord.c);
                    break;
                }
                break;
            case R.id.menu_close_by /* 2131362517 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.N0.c(tradeRecord.c);
                    break;
                }
                break;
            case R.id.menu_delete /* 2131362521 */:
                if (tradeRecord != null && tradeRecord.e > 1) {
                    this.N0.e(tradeRecord.c, M());
                    break;
                }
                break;
            case R.id.menu_modify /* 2131362540 */:
                if (tradeRecord != null) {
                    this.N0.f(tradeRecord.c);
                    break;
                }
                break;
            case R.id.menu_new_bases_order /* 2131362543 */:
                if (tradeRecord != null && tradeRecord.e <= 1) {
                    this.N0.d(tradeRecord.c);
                    break;
                }
                break;
            case R.id.menu_trade_chart /* 2131362563 */:
                if (tradeRecord != null) {
                    N2(tradeRecord.a);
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

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        Toolbar s2 = s2();
        if (s2 != null) {
            s2.setMenuLayout(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        FragmentActivity H;
        if (menuItem.getItemId() == R.id.menu_new_order) {
            this.N0.g(on1.a(net.metaquotes.metatrader4.terminal.a.r0()));
            return true;
        }
        if (menuItem.getItemId() != R.id.menu_trade_sort || (H = H()) == null) {
            return false;
        }
        View findViewById = H.findViewById(R.id.menu_trade_sort);
        f53 f53Var = new f53(H);
        f53Var.a(this.L0);
        f53Var.b(new c());
        E2(f53Var, findViewById);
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
        Y2();
        U2();
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(o0(R.string.tab_trade));
        if (!of1.j()) {
            B2();
        }
        U2();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.tradeSort(Settings.c("Trade.Sort", 1), Settings.a("Trade.Sort.Direction", true));
        }
        W2();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        S2(R.color.nav_bar_text);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        Context context = view.getContext();
        this.J0 = new gr2(context);
        this.K0 = new hr2(context);
        this.L0 = new rg2(context, false);
        ListView listView = (ListView) view.findViewById(R.id.trades);
        if (listView != null) {
            new i71(listView, R.id.list_view_state_trade).a(t0());
            if (!of1.j()) {
                listView.addHeaderView(this.J0, null, false);
            }
            listView.setAdapter((ListAdapter) this.K0);
            listView.setOnItemClickListener(this);
        }
        if (of1.j()) {
            ((ViewGroup) view.findViewById(R.id.header)).addView(this.K0.f());
            Toolbar s2 = s2();
            if (s2 != null) {
                s2.setVisibility(8);
                s2.setMenuLayout((ViewGroup) Q1().findViewById(R.id.bottom_menu));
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
        yj0.b.TRADE.b();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        if (view == null) {
            return;
        }
        if (!of1.j() || this.K0 == null) {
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
            hr2 hr2Var = this.K0;
            int d2 = hr2Var.d(hr2Var.g());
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
            er2 er2Var = new er2(R1());
            er2Var.h(new dr2(this.N0, M()));
            if (tradeRecord.d()) {
                er2Var.i(tradeRecord, false);
            } else {
                er2Var.j(tradeRecord, false);
            }
            View contentView = er2Var.getContentView();
            MainActivity mainActivity = (MainActivity) H();
            if (mainActivity == null || contentView == null) {
                return;
            }
            mainActivity.x0(er2Var, view, this.K0.h() - (contentView.getMeasuredWidth() / 2), -(contentView.getMeasuredHeight() + view.getMeasuredHeight()));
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
        if (!of1.j()) {
            i--;
        }
        boolean tradeAllowed = r0.tradeAllowed();
        if (this.K0.getItemViewType(i) == 0 || (tradeRecord = (TradeRecord) this.K0.getItem(i)) == null) {
            return false;
        }
        vd1 vd1Var = new vd1(H);
        if (tradeRecord.r) {
            if (tradeRecord.e <= 1) {
                vd1Var.c(H.getString(R.string.position_close), R.id.menu_close, tradeAllowed);
                if (r0.tradeIsCloseByEnabled(tradeRecord.c)) {
                    vd1Var.c(H.getString(R.string.position_close_by), R.id.menu_close_by, tradeAllowed);
                }
                MQString mQString = new MQString();
                mQString.a(tradeRecord.a);
                SelectedRecord selectedGet = r0.selectedGet(mQString);
                if (selectedGet != null && selectedGet.f() >= 0) {
                    vd1Var.c(H.getString(R.string.position_trade), R.id.menu_new_bases_order, tradeAllowed);
                }
                vd1Var.c(H.getString(R.string.order_modify), R.id.menu_modify, tradeAllowed);
            } else {
                vd1Var.c(H.getString(R.string.order_modify), R.id.menu_modify, tradeAllowed);
                vd1Var.c(H.getString(R.string.order_delete), R.id.menu_delete, tradeAllowed);
            }
        }
        vd1Var.a(H.getString(R.string.chart), R.id.menu_trade_chart);
        AlertDialog.Builder builder = new AlertDialog.Builder(H);
        builder.setTitle(tradeRecord.a + ", " + tradeRecord.b());
        builder.setAdapter(vd1Var, new d(tradeRecord, vd1Var));
        builder.create().show();
        return true;
    }

    @Override // defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        u10 u10Var = new u10(q2());
        int i = of1.j() ? R.color.gray_6 : R.color.toolbar_icon_selector;
        boolean z = false;
        MenuItem add = menu.add(0, R.id.menu_trade_sort, 1, R.string.sort);
        add.setIcon(u10Var.c(R.drawable.ic_menu_sort, i));
        add.setShowAsAction(6);
        MenuItem add2 = menu.add(0, R.id.menu_new_order, 1, R.string.new_order);
        if (r0.tradeAllowed() && r0.selectedHasTradable()) {
            z = true;
        }
        add2.setEnabled(z);
        add2.setIcon(u10Var.c(R.drawable.ic_actionbar_new_order, i));
        add2.setShowAsAction(6);
    }
}
