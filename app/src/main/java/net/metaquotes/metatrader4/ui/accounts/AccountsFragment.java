package net.metaquotes.metatrader4.ui.accounts;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentActivity;
import defpackage.c03;
import defpackage.d82;
import defpackage.gh;
import defpackage.h1;
import defpackage.jg2;
import defpackage.lc1;
import defpackage.ml1;
import defpackage.r1;
import defpackage.rr1;
import defpackage.tw1;
import defpackage.u20;
import defpackage.vm1;
import defpackage.y52;
import defpackage.zh1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.types.TradeInfoRecord;
import net.metaquotes.metatrader4.ui.accounts.AccountsFragment;
import net.metaquotes.metatrader4.ui.accounts.e;
import net.metaquotes.metatrader4.ui.accounts.s;
import net.metaquotes.metatrader4.ui.common.EmptyDataStub;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AccountsFragment extends m implements e.b, View.OnClickListener, s.b {
    jg2 J0;
    private Dialog K0;
    private ListView L0;
    private e P0;
    private final d82 M0 = new d82() { // from class: s1
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            AccountsFragment.this.Z2(i, i2, obj);
        }
    };
    protected final d82 N0 = new a();
    private final d82 O0 = new b();
    private final TradeInfoRecord Q0 = new TradeInfoRecord();
    private String R0 = "";
    private final d82 S0 = new c();
    private final d82 T0 = new d82() { // from class: t1
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            AccountsFragment.this.a3(i, i2, obj);
        }
    };

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            AccountsFragment.this.f3(0);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements d82 {
        private int m = -1;

        b() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            int i3 = this.m;
            if (i3 != i) {
                this.m = i;
                AccountsFragment.this.v2();
                AccountsFragment.this.i3();
                if (AccountsFragment.this.f3(i)) {
                    return;
                }
                this.m = i3;
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements d82 {
        c() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            if (AccountsFragment.this.P0 != null) {
                AccountsFragment.this.P0.notifyDataSetChanged();
            }
            AccountsFragment.this.h3();
        }
    }

    private String T2(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    private void U2(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("login", j);
        this.J0.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_login, bundle);
    }

    private void V2(final AccountRecord accountRecord) {
        FragmentActivity H = H();
        if (accountRecord == null || H == null) {
            return;
        }
        zh1 zh1Var = new zh1(H);
        zh1Var.R(R.string.delete_account_title);
        zh1Var.G(String.format(o0(R.string.delete_account_message), Long.valueOf(accountRecord.n)));
        zh1Var.M(R.string.yes, new DialogInterface.OnClickListener() { // from class: w1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AccountsFragment.this.Y2(accountRecord, dialogInterface, i);
            }
        });
        zh1Var.I(R.string.no, new DialogInterface.OnClickListener() { // from class: x1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        if (H.isFinishing()) {
            return;
        }
        this.K0 = zh1Var.w();
    }

    private void W2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        TextView textView = (TextView) s0.findViewById(R.id.balance);
        if (this.Q0 == null || TextUtils.isEmpty(this.R0) || r0 == null || !r0.tradeGetInfo(this.Q0)) {
            textView.setText("");
            return;
        }
        StringBuilder sb = new StringBuilder();
        TradeInfoRecord tradeInfoRecord = this.Q0;
        sb.append(c03.i(tradeInfoRecord.b, tradeInfoRecord.a));
        sb.append(" ");
        sb.append(this.R0);
        textView.setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(net.metaquotes.metatrader4.terminal.a aVar) {
        if (aVar != null) {
            f3(aVar.networkConnectionState());
        }
        FragmentActivity H = H();
        if (H != null) {
            H.invalidateOptionsMenu();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y2(AccountRecord accountRecord, DialogInterface dialogInterface, int i) {
        final net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.D(accountRecord.o, accountRecord.n);
            ServerRecord serversFind = r0.serversFind(accountRecord.o);
            if (serversFind != null) {
                y52.f(serversFind.m);
            }
        }
        dialogInterface.dismiss();
        i3();
        v2();
        FragmentActivity H = H();
        if (H != null) {
            H.runOnUiThread(new Runnable() { // from class: y1
                @Override // java.lang.Runnable
                public final void run() {
                    AccountsFragment.this.X2(r0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z2(int i, int i2, Object obj) {
        i3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a3(int i, int i2, Object obj) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || !r0.tradeGetInfo(this.Q0)) {
            return;
        }
        W2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b3(AccountRecord accountRecord, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            U2(accountRecord.n);
        } else if (i == 1) {
            V2(accountRecord);
        } else {
            if (i != 2) {
                return;
            }
            x(accountRecord);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c3(ServerRecord serverRecord, View view) {
        if (serverRecord != null) {
            w(serverRecord.m);
        }
    }

    private void d3(boolean z) {
        int i = ml1.j() ? R.id.content_dialog : R.id.content;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_investor_password", z);
        this.J0.d(i, R.id.nav_change_password, bundle);
    }

    private void e3() {
        if (net.metaquotes.metatrader4.terminal.a.r0() == null) {
            return;
        }
        this.J0.b(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_otp_password, new tw1(!r0.accountsOTPIsSet()).b(), new rr1.a().g(R.id.nav_otp, true).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f3(int i) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return false;
        }
        return g3(r0.h(), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean g3(long r21, int r23) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.accounts.AccountsFragment.g3(long, int):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3() {
        e eVar;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        e eVar2 = this.P0;
        if (eVar2 != null) {
            eVar2.c();
        }
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        View findViewById = s0.findViewById(R.id.connect_to_cation);
        ViewFlipper viewFlipper = (ViewFlipper) s0.findViewById(R.id.view_flipper);
        EmptyDataStub emptyDataStub = (EmptyDataStub) s0.findViewById(R.id.empty_data_stub);
        int i = 0;
        if (findViewById != null && (eVar = this.P0) != null) {
            findViewById.setVisibility(eVar.getCount() <= 0 ? 8 : 0);
        }
        if (r0 != null && r0.accountsTotal() > 0) {
            i = 1;
        }
        if (i == 0) {
            emptyDataStub.h(EmptyDataStub.a.u);
        } else {
            emptyDataStub.g();
        }
        viewFlipper.setDisplayedChild(i);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_accounts, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        ListView listView = this.L0;
        if (listView != null) {
            j2(listView);
        }
        Dialog dialog = this.K0;
        if (dialog != null) {
            dialog.dismiss();
            this.K0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        FragmentActivity H = H();
        if (!super.c1(menuItem)) {
            int itemId = menuItem.getItemId();
            if (itemId == R.id.menu_account_otp) {
                e3();
                return true;
            }
            if (itemId == R.id.menu_account_reconnect) {
                if (r0 != null) {
                    U2(r0.h());
                }
                if (H != null) {
                    H.invalidateOptionsMenu();
                }
                return true;
            }
            if (itemId == R.id.menu_account_add) {
                this.J0.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_account_type, new r1().b());
                return true;
            }
            if (itemId == R.id.menu_account_go_offline) {
                if (r0 != null) {
                    r0.o(false);
                }
                if (H != null) {
                    H.invalidateOptionsMenu();
                }
                return true;
            }
            if (itemId == R.id.menu_account_delete) {
                if (r0 != null) {
                    V2(r0.accountsGet(r0.h()));
                }
                return true;
            }
            if (itemId == R.id.menu_account_change_master_password) {
                d3(false);
                return true;
            }
            if (itemId == R.id.menu_account_change_investor_password) {
                d3(true);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        Publisher.unsubscribe(200, this.M0);
        Publisher.unsubscribe(3, this.N0);
    }

    @Override // androidx.fragment.app.Fragment
    public void g1(Menu menu) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        MenuItem findItem = menu.findItem(R.id.menu_account_reconnect);
        if (findItem != null) {
            findItem.setEnabled(r0 != null && r0.h() > 0);
        }
    }

    void h3() {
        View s0 = s0();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || s0 == null) {
            return;
        }
        vm1.F((ImageView) s0.findViewById(R.id.account_icon), r0.seversGetForAccount(r0.h()), true);
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        e eVar;
        super.j1();
        Publisher.subscribe(200, this.M0);
        Publisher.subscribe(3, this.N0);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        i3();
        A2(R.string.accounts_title);
        int networkConnectionState = r0.networkConnectionState();
        if (networkConnectionState >= 2) {
            f3(networkConnectionState);
        } else {
            g3(r0.h(), networkConnectionState);
        }
        View s0 = s0();
        View findViewById = s0 == null ? null : s0.findViewById(R.id.connect_to_cation);
        if (findViewById == null || (eVar = this.P0) == null) {
            return;
        }
        findViewById.setVisibility(eVar.getCount() <= 0 ? 8 : 0);
    }

    @Override // net.metaquotes.metatrader4.ui.accounts.e.b
    public void k(AccountRecord accountRecord) {
        if (accountRecord == null) {
            Journal.add("Accounts", "Can't obtain account info");
        } else {
            U2(accountRecord.n);
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        Publisher.subscribe(32760, this.S0);
        Publisher.subscribe(1000, this.T0);
        Publisher.subscribe(1, this.O0);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.tradeGetInfo(this.Q0);
            W2();
        }
    }

    @Override // net.metaquotes.metatrader4.ui.accounts.e.b
    public void m(final AccountRecord accountRecord) {
        FragmentActivity H = H();
        Resources resources = H == null ? null : H.getResources();
        if (resources == null) {
            return;
        }
        zh1 zh1Var = new zh1(H);
        CharSequence[] charSequenceArr = {resources.getString(R.string.login), resources.getString(R.string.delete), resources.getString(R.string.info)};
        zh1Var.u(accountRecord.m);
        zh1Var.E(charSequenceArr, new DialogInterface.OnClickListener() { // from class: u1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AccountsFragment.this.b3(accountRecord, dialogInterface, i);
            }
        });
        this.K0 = zh1Var.w();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(32760, this.S0);
        Publisher.unsubscribe(1000, this.T0);
        Publisher.unsubscribe(1, this.O0);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        View findViewById;
        super.n1(view, bundle);
        e eVar = new e(R1(), this);
        this.P0 = eVar;
        eVar.g(this);
        ListView listView = (ListView) view.findViewById(R.id.accounts_list);
        this.L0 = listView;
        if (listView != null) {
            net.metaquotes.metatrader4.ui.a.l(listView).c().a();
            O1(this.L0);
            this.L0.addHeaderView(X().inflate(R.layout.record_current_account, (ViewGroup) null, false));
            this.L0.setAdapter((ListAdapter) this.P0);
            new lc1(this.L0, R.id.list_view_state_accounts).a(t0());
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        f3(r0.networkConnectionState());
        View findViewById2 = view.findViewById(R.id.info);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this);
        }
        if (!ml1.j() || (findViewById = view.findViewById(R.id.back)) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AccountRecord accountsGet;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (accountsGet = r0.accountsGet(r0.h())) == null) {
            return;
        }
        x(accountsGet);
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }

    @Override // net.metaquotes.metatrader4.ui.accounts.s.b
    public void w(String str) {
        this.J0.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_broker_info, new gh(str).b());
    }

    @Override // net.metaquotes.metatrader4.ui.accounts.e.b
    public void x(AccountRecord accountRecord) {
        h1 h1Var = new h1();
        Bundle bundle = new Bundle();
        bundle.putParcelable("account", accountRecord);
        h1Var.X1(bundle);
        h1Var.A2(M(), "account_info");
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        MenuItem add;
        u20 u20Var = new u20(R1());
        MenuItem add2 = menu.add(0, R.id.menu_account_otp, 0, R.string.otp_menu_title);
        if (add2 != null) {
            add2.setIcon(u20Var.d(R.drawable.ic_otp_menu));
            add2.setShowAsAction(5);
        }
        MenuItem add3 = menu.add(0, R.id.menu_account_add, 0, R.string.add_account);
        if (add3 != null) {
            add3.setIcon(u20Var.d(R.drawable.ic_menu_add));
            add3.setShowAsAction(6);
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && r0.networkConnectionState() == 0 && (add = menu.add(0, R.id.menu_account_reconnect, 0, R.string.go_online)) != null) {
            add.setEnabled(r0.h() > 0);
        }
        if (r0 != null) {
            AccountRecord accountsGet = r0.accountsGet(r0.h());
            boolean z = (accountsGet == null || accountsGet.r || r0.networkConnectionState() != 3) ? false : true;
            if (z) {
                MenuItem add4 = menu.add(0, R.id.menu_account_change_master_password, 0, R.string.change_master_password);
                if (add4 != null) {
                    add4.setEnabled(z);
                }
                MenuItem add5 = menu.add(0, R.id.menu_account_change_investor_password, 0, R.string.change_investor_password);
                if (add5 != null) {
                    add5.setEnabled(z);
                }
            }
            if (r0.h() > 0) {
                menu.add(0, R.id.menu_account_delete, 1, R.string.delete_account_title);
            }
        }
    }
}
