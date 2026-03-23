package net.metaquotes.metatrader4.ui.history;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import defpackage.dr2;
import defpackage.er2;
import defpackage.f53;
import defpackage.hs1;
import defpackage.i71;
import defpackage.mw0;
import defpackage.of1;
import defpackage.ow0;
import defpackage.rg2;
import defpackage.sy1;
import defpackage.u10;
import defpackage.yj0;
import net.metaquotes.common.ui.Toolbar;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.TradeRecord;
import net.metaquotes.metatrader4.ui.MainActivity;
import net.metaquotes.metatrader4.ui.common.EmptyDataStub;
import net.metaquotes.metatrader4.ui.history.HistoryFragment;
import net.metaquotes.metatrader4.ui.history.a;
import net.metaquotes.metatrader4.ui.history.c;
import net.metaquotes.metatrader4.ui.trade.TradeRecordView;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class HistoryFragment extends net.metaquotes.metatrader4.ui.history.b implements AdapterView.OnItemClickListener, c.InterfaceC0161c {
    private net.metaquotes.metatrader4.ui.history.c J0;
    private mw0 K0;
    private i L0;
    private j M0;
    private boolean N0;
    private final Handler O0;
    private net.metaquotes.metatrader4.ui.history.e P0;
    private ow0 Q0;
    private rg2 R0;
    private SwipeRefreshLayout S0;
    hs1 T0;
    private final sy1 U0;
    private final sy1 V0;
    private final sy1 W0;
    private final sy1 X0;
    private final a.InterfaceC0160a Y0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (i == 3) {
                HistoryFragment historyFragment = HistoryFragment.this;
                historyFragment.Y2(historyFragment.P0.h(), false);
                HistoryFragment historyFragment2 = HistoryFragment.this;
                historyFragment2.Z2(historyFragment2.Q0.a());
                HistoryFragment.this.b3();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements sy1 {
        b() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (HistoryFragment.this.Q0 != null) {
                HistoryFragment.this.Q0.f();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (HistoryFragment.this.Q0 != null) {
                HistoryFragment.this.Q0.f();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HistoryFragment.this.u2();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f implements f53.a {
        f() {
        }

        @Override // f53.a
        public void a(int i) {
            HistoryFragment.this.Y2(i, true);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class g implements f53.a {
        g() {
        }

        @Override // f53.a
        public void a(int i) {
            if (HistoryFragment.this.Q0 != null) {
                HistoryFragment.this.Q0.d(i);
                HistoryFragment historyFragment = HistoryFragment.this;
                historyFragment.Z2(historyFragment.Q0.a());
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class h implements f53.a {
        h() {
        }

        @Override // f53.a
        public void a(int i) {
            rg2.a aVar = (rg2.a) HistoryFragment.this.R0.getItem(i);
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (aVar == null || r0 == null) {
                return;
            }
            int tradeHistorySortMode = r0.tradeHistorySortMode();
            boolean tradeHistorySortDirection = r0.tradeHistorySortDirection();
            HistoryFragment.this.O0.removeCallbacks(HistoryFragment.this.L0);
            j jVar = HistoryFragment.this.M0;
            int i2 = aVar.b;
            jVar.a(i2, tradeHistorySortDirection ^ (tradeHistorySortMode == i2));
            HistoryFragment.this.O0.post(HistoryFragment.this.M0);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class i implements Runnable {
        private String m;

        public void a(String str) {
            this.m = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return;
            }
            if (TextUtils.isEmpty(this.m)) {
                r0.tradeHistoryFilter(null);
                return;
            }
            MQString mQString = new MQString();
            mQString.a(this.m);
            r0.tradeHistoryFilter(mQString);
            mQString.e();
        }

        private i() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class j implements Runnable {
        private int m;
        private boolean n;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                HistoryFragment.this.e3();
            }
        }

        public void a(int i, boolean z) {
            this.m = i;
            this.n = z;
            Settings.o("History.Sort", i);
            Settings.m("History.Sort.Direction", z);
        }

        @Override // java.lang.Runnable
        public void run() {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return;
            }
            r0.tradeHistorySort(this.m, this.n);
            HistoryFragment.this.J0.notifyDataSetInvalidated();
            FragmentActivity H = HistoryFragment.this.H();
            if (H != null) {
                H.runOnUiThread(new a());
            }
        }

        private j() {
        }
    }

    public HistoryFragment() {
        super(true);
        this.L0 = new i();
        this.M0 = new j();
        this.N0 = false;
        this.O0 = new Handler();
        this.Q0 = null;
        this.R0 = null;
        this.U0 = new sy1() { // from class: iw0
            @Override // defpackage.sy1
            public final void a(int i2, int i3, Object obj) {
                HistoryFragment.this.W2(i2, i3, obj);
            }
        };
        this.V0 = new a();
        this.W0 = new b();
        this.X0 = new sy1() { // from class: jw0
            @Override // defpackage.sy1
            public final void a(int i2, int i3, Object obj) {
                HistoryFragment.this.X2(i2, i3, obj);
            }
        };
        this.Y0 = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(int i2, int i3, Object obj) {
        c3(false, true);
        SwipeRefreshLayout swipeRefreshLayout = this.S0;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(int i2, int i3, Object obj) {
        b3();
        SwipeRefreshLayout swipeRefreshLayout = this.S0;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2(String str) {
        Resources resources;
        if (str == null) {
            return;
        }
        this.O0.removeCallbacks(this.L0);
        this.L0.a(str);
        this.O0.postDelayed(this.L0, 600L);
        FragmentActivity H = H();
        if (H == null || (resources = H.getResources()) == null) {
            return;
        }
        if (str.length() == 0) {
            str = resources.getString(R.string.all_symbols);
        }
        y2(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a3() {
        net.metaquotes.metatrader4.terminal.a r0;
        SwipeRefreshLayout swipeRefreshLayout;
        if (this.P0 == null || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null) {
            return;
        }
        int h2 = this.P0.h();
        if ((h2 == 4 ? r0.setCustomTradePeriod(this.P0.a(), this.P0.i(), true) : r0.setTradePeriod(h2, true)) || (swipeRefreshLayout = this.S0) == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3() {
        net.metaquotes.metatrader4.ui.history.c cVar = this.J0;
        if (cVar == null || !cVar.i()) {
            c3(false, false);
        } else {
            c3(true, this.J0.isEmpty());
            this.K0.b();
        }
        d3(false);
        FragmentActivity H = H();
        if (H != null) {
            H.runOnUiThread(new c());
        }
    }

    private void c3(boolean z, boolean z2) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        View findViewById = s0.findViewById(R.id.swipe_refresh_layout);
        ViewFlipper viewFlipper = (ViewFlipper) s0.findViewById(R.id.view_flipper);
        EmptyDataStub emptyDataStub = (EmptyDataStub) s0.findViewById(R.id.empty_data_stub);
        View findViewById2 = s0.findViewById(R.id.header);
        View findViewById3 = s0.findViewById(R.id.divider);
        if (findViewById == null || viewFlipper == null || findViewById2 == null || findViewById3 == null) {
            return;
        }
        int i2 = (!z || z2) ? 0 : 1;
        viewFlipper.setDisplayedChild(i2);
        if (i2 == 0) {
            emptyDataStub.h(EmptyDataStub.a.q);
        } else {
            emptyDataStub.g();
        }
        if (!z) {
            findViewById.setVisibility(8);
            findViewById3.setVisibility(8);
            findViewById2.setVisibility(8);
        } else {
            if (z2) {
                if (findViewById.getVisibility() == 0) {
                    findViewById.setVisibility(8);
                    findViewById3.setVisibility(8);
                    findViewById2.setVisibility(8);
                    return;
                }
                return;
            }
            if (findViewById.getVisibility() != 0) {
                findViewById.setVisibility(0);
                if (of1.j()) {
                    findViewById3.setVisibility(0);
                    findViewById2.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3(boolean z) {
        this.N0 = z;
        FragmentActivity H = H();
        if (H != null) {
            H.runOnUiThread(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e3() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        int tradeHistorySortMode = r0.tradeHistorySortMode();
        rg2 rg2Var = this.R0;
        if (rg2Var != null) {
            rg2Var.a(tradeHistorySortMode, r0.tradeHistorySortDirection());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_history, viewGroup, false);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        Toolbar s2 = s2();
        if (s2 != null) {
            s2.setMenuLayout(null);
        }
    }

    public void Y2(int i2, boolean z) {
        net.metaquotes.metatrader4.ui.history.e eVar;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (eVar = this.P0) == null) {
            return;
        }
        if (i2 != 4) {
            eVar.k(i2);
            if (r0.setTradePeriod(i2, z)) {
                d3(true);
                return;
            }
            return;
        }
        if (!z) {
            d3(true);
            r0.setCustomTradePeriod(this.P0.a(), this.P0.i(), false);
            return;
        }
        long[] jArr = new long[2];
        if (r0.tradePeriod(jArr)) {
            Bundle bundle = new Bundle();
            bundle.putLong("from", jArr[0]);
            bundle.putLong("to", jArr[1]);
            net.metaquotes.metatrader4.ui.history.a aVar = new net.metaquotes.metatrader4.ui.history.a();
            aVar.setArguments(bundle);
            aVar.a(this.Y0);
            FragmentActivity H = H();
            if (H != null) {
                aVar.show(H.getFragmentManager(), "");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem == null) {
            return false;
        }
        FragmentActivity H = H();
        if (H == null) {
            return super.c1(menuItem);
        }
        switch (menuItem.getItemId()) {
            case R.id.menu_history_sort /* 2131362525 */:
                View findViewById = H.findViewById(R.id.menu_history_sort);
                f53 f53Var = new f53(H);
                f53Var.a(this.R0);
                f53Var.b(new h());
                E2(f53Var, findViewById);
                break;
            case R.id.menu_history_symbols /* 2131362526 */:
                View findViewById2 = H.findViewById(R.id.menu_history_symbols);
                f53 f53Var2 = new f53(H);
                f53Var2.a(this.Q0);
                f53Var2.b(new g());
                E2(f53Var2, findViewById2);
                break;
            case R.id.menu_periodicity /* 2131362552 */:
                if (this.N0) {
                    return true;
                }
                View findViewById3 = H.findViewById(R.id.menu_periodicity);
                f53 f53Var3 = new f53(H());
                if (this.P0 == null) {
                    this.P0 = new net.metaquotes.metatrader4.ui.history.e(H);
                }
                f53Var3.a(this.P0);
                f53Var3.b(new f());
                E2(f53Var3, findViewById3);
                return true;
        }
        return super.c1(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.f((short) 1001, this.X0);
        r0.f((short) 1002, this.U0);
        r0.f((short) 1, this.V0);
        if (this.Q0 != null) {
            r0.f((short) 9100, this.W0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        b3();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        ow0 ow0Var = this.Q0;
        if (ow0Var != null) {
            ow0Var.f();
        }
        r0.e((short) 1001, this.X0);
        r0.e((short) 1002, this.U0);
        r0.e((short) 1, this.V0);
        if (this.Q0 != null) {
            r0.e((short) 9100, this.W0);
        }
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        z2(R.string.tab_history);
        B2();
        ow0 ow0Var = this.Q0;
        if (ow0Var != null) {
            y2(ow0Var.c());
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.tradeHistorySort(Settings.c("History.Sort", 1), Settings.a("History.Sort.Direction", true));
        }
        e3();
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.Q0 = new ow0(R1());
        this.P0 = new net.metaquotes.metatrader4.ui.history.e(R1());
        this.R0 = new rg2(R1(), true);
        this.K0 = new mw0(R1());
        this.J0 = new net.metaquotes.metatrader4.ui.history.c(R1(), this);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipe_refresh_layout);
        this.S0 = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: hw0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void a() {
                HistoryFragment.this.a3();
            }
        });
        ListView listView = (ListView) view.findViewById(R.id.history);
        if (listView != null) {
            new i71(listView, R.id.list_view_state_history).a(t0());
            if (!of1.j()) {
                listView.addHeaderView(this.K0, null, false);
            }
            listView.setAdapter((ListAdapter) this.J0);
            listView.setOnItemClickListener(this);
        }
        if (of1.j()) {
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.header);
            if (viewGroup != null) {
                viewGroup.addView(this.J0.f());
            }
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
        }
        if (this.Q0 != null) {
            Y2(this.P0.h(), false);
            Z2(this.Q0.a());
            H().invalidateOptionsMenu();
        }
        yj0.b.HISTORY.b();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        if (view == null) {
            return;
        }
        if (!of1.j() || this.J0 == null) {
            if (view instanceof TradeRecordView) {
                ((TradeRecordView) view).o();
                return;
            }
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof TradeRecord) {
            er2 er2Var = new er2(R1());
            er2Var.h(new dr2(this.T0, M()));
            er2Var.j((TradeRecord) tag, true);
            View contentView = er2Var.getContentView();
            MainActivity mainActivity = (MainActivity) H();
            if (mainActivity == null || contentView == null) {
                return;
            }
            mainActivity.x0(er2Var, view, this.J0.g() - (contentView.getMeasuredWidth() / 2), -(contentView.getMeasuredHeight() + view.getMeasuredHeight()));
        }
    }

    @Override // net.metaquotes.metatrader4.ui.history.c.InterfaceC0161c
    public void v(int i2, boolean z) {
        Handler handler;
        if (this.M0 == null || (handler = this.O0) == null) {
            return;
        }
        handler.removeCallbacks(this.L0);
        this.M0.a(i2, z);
        this.O0.post(this.M0);
    }

    @Override // defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        u10 u10Var = new u10(N());
        int i2 = of1.j() ? R.color.gray_6 : R.color.toolbar_icon_selector;
        if (!this.N0) {
            MenuItem add = menu.add(0, R.id.menu_history_symbols, 1, R.string.symbol);
            add.setIcon(u10Var.c(R.drawable.ic_change_symbol, i2));
            add.setShowAsAction(6);
            if (!of1.j()) {
                MenuItem add2 = menu.add(0, R.id.menu_history_sort, 1, R.string.sort);
                add2.setIcon(u10Var.c(R.drawable.ic_menu_sort, i2));
                add2.setShowAsAction(6);
            }
        }
        MenuItem add3 = menu.add(0, R.id.menu_periodicity, 1, R.string.period);
        net.metaquotes.metatrader4.ui.history.e eVar = this.P0;
        add3.setIcon(u10Var.c(eVar == null ? R.drawable.ic_menu_period_day : eVar.c(), i2));
        add3.setShowAsAction(6);
        if (this.N0) {
            add3.setActionView(H().getLayoutInflater().inflate(R.layout.action_progress_bar, (ViewGroup) null));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements a.InterfaceC0160a {
        d() {
        }

        @Override // net.metaquotes.metatrader4.ui.history.a.InterfaceC0160a
        public void a(long j, long j2) {
            if (HistoryFragment.this.P0 != null) {
                HistoryFragment.this.P0.k(4);
            }
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null && r0.setCustomTradePeriod(j, j2, true)) {
                if (HistoryFragment.this.P0 != null) {
                    HistoryFragment.this.P0.j(j, j2);
                }
                HistoryFragment.this.d3(true);
            }
        }

        @Override // net.metaquotes.metatrader4.ui.history.a.InterfaceC0160a
        public void onCancel() {
        }
    }
}
