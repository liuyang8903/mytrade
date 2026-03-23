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
import androidx.appcompat.app.a;
import androidx.fragment.app.FragmentActivity;
import defpackage.e62;
import defpackage.i71;
import defpackage.jl1;
import defpackage.o1;
import defpackage.of1;
import defpackage.sy1;
import defpackage.u10;
import defpackage.ug1;
import defpackage.uo1;
import defpackage.uw1;
import defpackage.y1;
import defpackage.yg;
import defpackage.yn2;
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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class AccountsFragment extends m implements e.b, View.OnClickListener, s.b {
    e62 J0;
    private Dialog K0;
    private ListView L0;
    private e P0;
    private final sy1 M0 = new sy1() { // from class: z1
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            AccountsFragment.this.Y2(i, i2, obj);
        }
    };
    protected final sy1 N0 = new a();
    private final sy1 O0 = new b();
    private final TradeInfoRecord Q0 = new TradeInfoRecord();
    private String R0 = "";
    private final sy1 S0 = new c();
    private final sy1 T0 = new sy1() { // from class: a2
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            AccountsFragment.this.Z2(i, i2, obj);
        }
    };

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            AccountsFragment.this.e3(0);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements sy1 {
        private int m = -1;

        b() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            int i3 = this.m;
            if (i3 != i) {
                this.m = i;
                AccountsFragment.this.u2();
                AccountsFragment.this.h3();
                if (AccountsFragment.this.e3(i)) {
                    return;
                }
                this.m = i3;
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements sy1 {
        c() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (AccountsFragment.this.P0 != null) {
                AccountsFragment.this.P0.notifyDataSetChanged();
            }
            AccountsFragment.this.g3();
        }
    }

    private String S2(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    private void T2(long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("login", j);
        this.J0.d(of1.j() ? R.id.content_dialog : R.id.content, R.id.nav_login, bundle);
    }

    private void U2(final AccountRecord accountRecord) {
        FragmentActivity H = H();
        if (accountRecord == null || H == null) {
            return;
        }
        a.C0006a c0006a = new a.C0006a(H);
        c0006a.o(R.string.delete_account_title);
        c0006a.g(String.format(o0(R.string.delete_account_message), Long.valueOf(accountRecord.n)));
        c0006a.l(R.string.yes, new DialogInterface.OnClickListener() { // from class: d2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AccountsFragment.this.X2(accountRecord, dialogInterface, i);
            }
        });
        c0006a.h(R.string.no, new DialogInterface.OnClickListener() { // from class: e2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        if (H.isFinishing()) {
            return;
        }
        this.K0 = c0006a.q();
    }

    private void V2() {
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
        sb.append(yn2.i(tradeInfoRecord.b, tradeInfoRecord.a));
        sb.append(" ");
        sb.append(this.R0);
        textView.setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(net.metaquotes.metatrader4.terminal.a aVar) {
        if (aVar != null) {
            e3(aVar.networkConnectionState());
        }
        FragmentActivity H = H();
        if (H != null) {
            H.invalidateOptionsMenu();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2(AccountRecord accountRecord, DialogInterface dialogInterface, int i) {
        final net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.D(accountRecord.o, accountRecord.n);
            ServerRecord serversFind = r0.serversFind(accountRecord.o);
            if (serversFind != null) {
                uw1.f(serversFind.m);
            }
        }
        dialogInterface.dismiss();
        h3();
        u2();
        FragmentActivity H = H();
        if (H != null) {
            H.runOnUiThread(new Runnable() { // from class: f2
                @Override // java.lang.Runnable
                public final void run() {
                    AccountsFragment.this.W2(r0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y2(int i, int i2, Object obj) {
        h3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z2(int i, int i2, Object obj) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || !r0.tradeGetInfo(this.Q0)) {
            return;
        }
        V2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a3(AccountRecord accountRecord, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            T2(accountRecord.n);
        } else if (i == 1) {
            U2(accountRecord);
        } else {
            if (i != 2) {
                return;
            }
            x(accountRecord);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b3(ServerRecord serverRecord, View view) {
        if (serverRecord != null) {
            w(serverRecord.m);
        }
    }

    private void c3(boolean z) {
        int i = of1.j() ? R.id.content_dialog : R.id.content;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_investor_password", z);
        this.J0.d(i, R.id.nav_change_password, bundle);
    }

    private void d3() {
        if (net.metaquotes.metatrader4.terminal.a.r0() == null) {
            return;
        }
        this.J0.b(of1.j() ? R.id.content_dialog : R.id.content, R.id.nav_otp_password, new uo1(!r0.accountsOTPIsSet()).b(), new jl1.a().g(R.id.nav_otp, true).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e3(int i) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return false;
        }
        return f3(r0.h(), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean f3(long r21, int r23) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.accounts.AccountsFragment.f3(long, int):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h3() {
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

    @Override // defpackage.jc, androidx.fragment.app.Fragment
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
                d3();
                return true;
            }
            if (itemId == R.id.menu_account_reconnect) {
                if (r0 != null) {
                    T2(r0.h());
                }
                if (H != null) {
                    H.invalidateOptionsMenu();
                }
                return true;
            }
            if (itemId == R.id.menu_account_add) {
                this.J0.d(of1.j() ? R.id.content_dialog : R.id.content, R.id.nav_account_type, new y1().b());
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
                    U2(r0.accountsGet(r0.h()));
                }
                return true;
            }
            if (itemId == R.id.menu_account_change_master_password) {
                c3(false);
                return true;
            }
            if (itemId == R.id.menu_account_change_investor_password) {
                c3(true);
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

    void g3() {
        View s0 = s0();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || s0 == null) {
            return;
        }
        ug1.E((ImageView) s0.findViewById(R.id.account_icon), r0.seversGetForAccount(r0.h()), true);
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
        h3();
        z2(R.string.accounts_title);
        int networkConnectionState = r0.networkConnectionState();
        if (networkConnectionState >= 2) {
            e3(networkConnectionState);
        } else {
            f3(r0.h(), networkConnectionState);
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
            T2(accountRecord.n);
        }
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        B2();
        Publisher.subscribe(32760, this.S0);
        Publisher.subscribe(1000, this.T0);
        Publisher.subscribe(1, this.O0);
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.tradeGetInfo(this.Q0);
            V2();
        }
    }

    @Override // net.metaquotes.metatrader4.ui.accounts.e.b
    public void m(final AccountRecord accountRecord) {
        FragmentActivity H = H();
        Resources resources = H == null ? null : H.getResources();
        if (resources == null) {
            return;
        }
        a.C0006a c0006a = new a.C0006a(H);
        CharSequence[] charSequenceArr = {resources.getString(R.string.login), resources.getString(R.string.delete), resources.getString(R.string.info)};
        c0006a.p(accountRecord.m);
        c0006a.f(charSequenceArr, new DialogInterface.OnClickListener() { // from class: b2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AccountsFragment.this.a3(accountRecord, dialogInterface, i);
            }
        });
        this.K0 = c0006a.q();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(32760, this.S0);
        Publisher.unsubscribe(1000, this.T0);
        Publisher.unsubscribe(1, this.O0);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        View findViewById;
        super.n1(view, bundle);
        e eVar = new e(R1(), this);
        this.P0 = eVar;
        eVar.g(this);
        ListView listView = (ListView) view.findViewById(R.id.accounts_list);
        this.L0 = listView;
        if (listView != null) {
            O1(listView);
            this.L0.addHeaderView(X().inflate(R.layout.record_current_account, (ViewGroup) null, false));
            this.L0.setAdapter((ListAdapter) this.P0);
            new i71(this.L0, R.id.list_view_state_accounts).a(t0());
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        e3(r0.networkConnectionState());
        View findViewById2 = view.findViewById(R.id.info);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this);
        }
        if (!of1.j() || (findViewById = view.findViewById(R.id.back)) == null) {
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

    @Override // net.metaquotes.metatrader4.ui.accounts.s.b
    public void w(String str) {
        this.J0.d(of1.j() ? R.id.content_dialog : R.id.content, R.id.nav_broker_info, new yg(str).b());
    }

    @Override // defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        MenuItem add;
        u10 u10Var = new u10(R1());
        MenuItem add2 = menu.add(0, R.id.menu_account_otp, 0, R.string.otp_menu_title);
        if (add2 != null) {
            add2.setIcon(u10Var.d(R.drawable.ic_otp_menu));
            add2.setShowAsAction(5);
        }
        MenuItem add3 = menu.add(0, R.id.menu_account_add, 0, R.string.add_account);
        if (add3 != null) {
            add3.setIcon(u10Var.d(R.drawable.ic_menu_add));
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

    @Override // net.metaquotes.metatrader4.ui.accounts.e.b
    public void x(AccountRecord accountRecord) {
        o1 o1Var = new o1();
        Bundle bundle = new Bundle();
        bundle.putParcelable("account", accountRecord);
        o1Var.X1(bundle);
        o1Var.B2(M(), "account_info");
    }
}
