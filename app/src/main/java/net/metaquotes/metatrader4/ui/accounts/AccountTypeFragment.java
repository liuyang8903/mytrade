package net.metaquotes.metatrader4.ui.accounts;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.c70;
import defpackage.e62;
import defpackage.n1;
import defpackage.of1;
import defpackage.sy1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.accounts.AccountTypeFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class AccountTypeFragment extends l implements View.OnClickListener, ViewTreeObserver.OnGlobalLayoutListener, n1.c {
    e62 J0;
    private final sy1 K0 = new sy1() { // from class: v1
        @Override // defpackage.sy1
        public final void a(int i, int i2, Object obj) {
            AccountTypeFragment.this.J2(i, i2, obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(int i, int i2, Object obj) {
        FragmentActivity H = H();
        if (H != null) {
            H.runOnUiThread(new Runnable() { // from class: w1
                @Override // java.lang.Runnable
                public final void run() {
                    AccountTypeFragment.this.M2();
                }
            });
        }
    }

    private void L2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        s0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        try {
            ((TextView) s0.findViewById(R.id.open_demo_account_desc)).setText(o0(R.string.open_demo_account_desc));
        } catch (ClassCastException | NullPointerException unused) {
        }
    }

    public void K2(int i) {
        boolean z = i == 2;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_demo", z);
        NavHostFragment.o2(this).K(R.id.nav_server_list, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_account_type, viewGroup, false);
    }

    @Override // n1.c
    public void c() {
        if (y0()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_fast", true);
            this.J0.d(of1.j() ? R.id.content_dialog : R.id.content, R.id.nav_alloc_demo_account, bundle);
        }
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        z2(R.string.new_account);
        C2();
        FragmentActivity H = H();
        if (!of1.j() && H != null) {
            H.setRequestedOrientation(1);
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.e((short) 100, this.K0);
        r0.e((short) 32760, this.K0);
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        r0.f((short) 100, this.K0);
        r0.f((short) 32760, this.K0);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        M2();
        View findViewById = view.findViewById(R.id.open_demo_account);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        View findViewById2 = view.findViewById(R.id.login_exist_account);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this);
        }
        if (of1.j()) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.open_demo_account) {
            K2(2);
        } else if (id == R.id.login_exist_account) {
            K2(1);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        try {
            L2();
        } catch (IllegalStateException | NullPointerException unused) {
        }
        try {
            Drawable e = c70.e(R1(), R.drawable.ic_logo_small_version);
            View s0 = s0();
            if (s0 != null && e != null) {
                View findViewById = s0.findViewById(R.id.logo);
                if (findViewById.getMeasuredHeight() < e.getIntrinsicHeight()) {
                    findViewById.setVisibility(8);
                } else {
                    findViewById.setVisibility(0);
                }
            }
        } catch (IllegalStateException | NullPointerException unused2) {
        }
    }

    @Override // n1.c
    public void t() {
        Settings.m("Registration.FirstRun", false);
        NavHostFragment.o2(this).J(R.id.nav_server_list);
    }
}
