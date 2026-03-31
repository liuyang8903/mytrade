package net.metaquotes.metatrader4.ui.accounts;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import defpackage.as2;
import defpackage.c03;
import defpackage.d82;
import defpackage.g1;
import defpackage.jg2;
import defpackage.ml1;
import defpackage.rr1;
import defpackage.u20;
import defpackage.vm1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.DemoResultRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.accounts.AllocDemoAccountFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AllocDemoAccountFragment extends n implements View.OnClickListener {
    jg2 L0;
    private DemoResultRecord J0 = null;
    private ServerRecord K0 = null;
    private final d82 M0 = new d82() { // from class: i4
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            AllocDemoAccountFragment.this.K2(i, i2, obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K2(int i, int i2, Object obj) {
        g1 w = g1.w();
        if (this.J0 == null) {
            this.J0 = w.q();
        }
        R2();
    }

    private void L2() {
        if (ml1.j()) {
            this.L0.c(this);
        } else {
            this.L0.b(R.id.content, R.id.nav_accounts, null, new rr1.a().g(R.id.nav_accounts, true).a());
        }
    }

    private void Q2(View view, ServerRecord serverRecord) {
        if (serverRecord == null || view == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.server_name);
        if (textView != null) {
            textView.setText(serverRecord.m);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.server_title);
        if (textView2 != null) {
            textView2.setText(serverRecord.n);
        }
        vm1.F((ImageView) view.findViewById(R.id.icon), serverRecord, false);
    }

    private void R2() {
        g1 w = g1.w();
        if (w == null) {
            return;
        }
        Resources i0 = i0();
        ServerRecord r = w.r();
        int p = w.p();
        if (p != -1) {
            if (p != 0) {
                if (p != 1) {
                    if (p != 2) {
                        if (p == 3 && w.Q() == g1.e.IDLE) {
                            as2.b(3, H());
                            P2(R.string.cant_alloc_demo);
                        }
                    } else if (this.J0 != null) {
                        this.K0 = w.r();
                        DemoResultRecord demoResultRecord = this.J0;
                        J2(p, demoResultRecord.a, demoResultRecord.b, demoResultRecord.c);
                    }
                }
            } else if (r != null) {
                O2(i0.getString(R.string.connecting_to, r.m));
            }
            T2();
            v2();
        }
        N2(R.string.allocating_account);
        T2();
        v2();
    }

    private void S2(int i) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        int i2 = i == 2 ? 0 : 8;
        int i3 = i != 2 ? 0 : 8;
        View findViewById = s0.findViewById(R.id.login_row);
        if (findViewById != null) {
            findViewById.setVisibility(i2);
        }
        View findViewById2 = s0.findViewById(R.id.master_password_row);
        if (findViewById2 != null) {
            findViewById2.setVisibility(i2);
        }
        View findViewById3 = s0.findViewById(R.id.investor_password_row);
        if (findViewById3 != null) {
            findViewById3.setVisibility(i2);
        }
        View findViewById4 = s0.findViewById(R.id.progress_row);
        if (findViewById4 != null) {
            findViewById4.setVisibility(i3);
        }
        View findViewById5 = s0.findViewById(R.id.ready_button);
        if (findViewById5 != null) {
            findViewById5.setEnabled(true);
            findViewById5.setVisibility(i2);
        }
        View findViewById6 = s0.findViewById(R.id.divider);
        if (findViewById6 != null) {
            findViewById6.setVisibility(i2);
        }
    }

    private void T2() {
        g1 w = g1.w();
        if (w == null) {
            return;
        }
        String t = w.t();
        String u = w.u();
        int x = w.x();
        int s = w.s();
        ServerRecord r = w.r();
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        Q2(s0, r);
        TextView textView = (TextView) s0.findViewById(R.id.name);
        if (textView != null) {
            textView.setText(t);
        }
        TextView textView2 = (TextView) s0.findViewById(R.id.account_type);
        if (textView2 != null) {
            textView2.setText(u + " (1:" + x + ")");
        }
        TextView textView3 = (TextView) s0.findViewById(R.id.deposit);
        if (textView3 != null) {
            textView3.setText(Integer.toString(s));
        }
    }

    public void J2(int i, long j, String str, String str2) {
        S2(i);
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        TextView textView = (TextView) s0.findViewById(R.id.login);
        if (textView != null) {
            textView.setText(Long.toString(j));
        }
        TextView textView2 = (TextView) s0.findViewById(R.id.password);
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = (TextView) s0.findViewById(R.id.investor_password);
        if (textView3 != null) {
            textView3.setText(str2);
        }
        Button button = (Button) s0.findViewById(R.id.cancel_button);
        if (button != null) {
            button.setVisibility(8);
        }
        Settings.m("Registration.FirstRun", false);
    }

    @Override // net.metaquotes.metatrader4.ui.accounts.n, defpackage.i01, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        if (ml1.j()) {
            return;
        }
        Z1(true);
    }

    void M2(int i) {
        DemoResultRecord demoResultRecord;
        Toast makeText;
        FragmentActivity H = H();
        if (i == 0) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null && (demoResultRecord = this.J0) != null) {
                r0.k(demoResultRecord.a);
            }
            L2();
            return;
        }
        if (i == 1) {
            P2(R.string.allocation_terminated);
            g1 w = g1.w();
            if (w != null) {
                w.n();
            }
            L2();
            return;
        }
        if (i != 3 || this.J0 == null || this.K0 == null) {
            return;
        }
        c03.b(H(), "Server: " + this.K0.m + "\r\nCompany: " + this.K0.n + "\r\nLogin: " + this.J0.a + "\r\nPassword: " + this.J0.b + "\r\nInvestor: " + this.J0.c + "\r\n");
        if (H == null || (makeText = Toast.makeText(H(), R.string.account_info_was_copied, 1)) == null) {
            return;
        }
        makeText.show();
    }

    public void N2(int i) {
        TextView textView;
        View s0 = s0();
        if (s0 == null || (textView = (TextView) s0.findViewById(R.id.connection_status)) == null) {
            return;
        }
        textView.setText(i);
    }

    public void O2(CharSequence charSequence) {
        TextView textView;
        View s0 = s0();
        if (s0 == null || (textView = (TextView) s0.findViewById(R.id.connection_status)) == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public void P2(int i) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        TextView textView = (TextView) s0.findViewById(R.id.connection_status);
        if (textView != null) {
            textView.setText(i);
        }
        View findViewById = s0.findViewById(R.id.progress_spinner);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_new_account, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_copy) {
            return super.c1(menuItem);
        }
        M2(3);
        return true;
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        E2();
        A2(R.string.open_demo_account_title);
        z2(o0(R.string.demo_account_request));
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        g1 w = g1.w();
        if (r0 == null || w == null) {
            return;
        }
        r0.e((short) 32758, this.M0);
        w.N();
        R2();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.f((short) 32758, this.M0);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        T2();
        View findViewById = view.findViewById(R.id.cancel_button);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        View findViewById2 = view.findViewById(R.id.ready_button);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.ready_button) {
            M2(0);
        } else if (id == R.id.cancel_button) {
            M2(1);
        }
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        FragmentActivity H = H();
        if (H == null || H.getResources() == null) {
            return;
        }
        MenuItem add = menu.add(0, R.id.menu_copy, 0, R.string.copy_to_clipboard);
        if (add != null) {
            add.setShowAsAction(2);
            add.setIcon(new u20(N()).d(R.drawable.ic_copy));
            add.setEnabled(this.J0 != null);
        }
    }
}
