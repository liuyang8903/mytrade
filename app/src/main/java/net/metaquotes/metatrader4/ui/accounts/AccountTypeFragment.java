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
import defpackage.d82;
import defpackage.g1;
import defpackage.i80;
import defpackage.jg2;
import defpackage.ml1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.accounts.AccountTypeFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AccountTypeFragment extends l implements View.OnClickListener, ViewTreeObserver.OnGlobalLayoutListener, g1.c {
    jg2 J0;
    private final d82 K0 = new d82() { // from class: o1
        @Override // defpackage.d82
        public final void a(int i, int i2, Object obj) {
            AccountTypeFragment.this.K2(i, i2, obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K2(int i, int i2, Object obj) {
        FragmentActivity H = H();
        if (H != null) {
            H.runOnUiThread(new Runnable() { // from class: p1
                @Override // java.lang.Runnable
                public final void run() {
                    AccountTypeFragment.this.N2();
                }
            });
        }
    }

    private void M2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        s0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        try {
            ((TextView) s0.findViewById(R.id.open_demo_account_desc)).setText(o0(R.string.open_demo_account_desc));
        } catch (ClassCastException | NullPointerException unused) {
        }
    }

    public void L2(int i) {
        boolean z = i == 2;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_demo", z);
        NavHostFragment.o2(this).K(R.id.nav_server_list, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_account_type, viewGroup, false);
    }

    @Override // g1.c
    public void c() {
        if (y0()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_fast", true);
            this.J0.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_alloc_demo_account, bundle);
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(R.string.new_account);
        D2();
        FragmentActivity H = H();
        if (!ml1.j() && H != null) {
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

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        N2();
        View findViewById = view.findViewById(R.id.open_demo_account);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        View findViewById2 = view.findViewById(R.id.login_exist_account);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this);
        }
        if (ml1.j()) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.open_demo_account) {
            L2(2);
        } else if (id == R.id.login_exist_account) {
            L2(1);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        try {
            M2();
        } catch (IllegalStateException | NullPointerException unused) {
        }
        try {
            Drawable e = i80.e(R1(), R.drawable.ic_logo_small_version);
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

    @Override // g1.c
    public void t() {
        Settings.m("Registration.FirstRun", false);
        NavHostFragment.o2(this).J(R.id.nav_server_list);
    }
}
