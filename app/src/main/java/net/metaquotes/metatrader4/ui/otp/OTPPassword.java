package net.metaquotes.metatrader4.ui.otp;

import android.os.Bundle;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.e62;
import defpackage.ij1;
import defpackage.jl1;
import defpackage.uo1;
import java.util.Arrays;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.widgets.PassDots;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class OTPPassword extends b implements View.OnClickListener, PassDots.a {
    PassDots J0;
    char[] K0 = null;
    char[] L0 = null;
    int M0 = 0;
    e62 N0;

    void H2() {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        TextView textView = (TextView) s0.findViewById(R.id.header);
        TextView textView2 = (TextView) s0.findViewById(R.id.notice);
        int i = this.M0;
        if (i == 0) {
            textView.setVisibility(0);
            textView2.setVisibility(4);
            textView.setText(R.string.otp_enter_code);
            return;
        }
        if (i == 1) {
            textView.setVisibility(0);
            textView2.setVisibility(0);
            textView.setText(R.string.otp_enter_code);
            textView2.setText(R.string.otp_validation_incorrect);
            return;
        }
        if (i == 2) {
            textView.setVisibility(0);
            textView2.setVisibility(0);
            textView.setText(R.string.otp_new_code);
            textView2.setText(R.string.otp_description);
            return;
        }
        if (i == 3) {
            textView.setVisibility(0);
            textView2.setVisibility(0);
            textView.setText(R.string.otp_repeat_code);
            textView2.setText(R.string.otp_description);
            return;
        }
        if (i != 4) {
            return;
        }
        textView.setVisibility(0);
        textView2.setVisibility(0);
        textView.setText(R.string.otp_new_code);
        textView2.setText(R.string.otp_pass_not_equal);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_otp_password, viewGroup, false);
    }

    @Override // net.metaquotes.metatrader4.ui.widgets.PassDots.a
    public void f(char[] cArr) {
        net.metaquotes.metatrader4.terminal.a r0;
        Vibrator vibrator;
        if (cArr == null || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null) {
            return;
        }
        if (!new uo1(L()).k()) {
            if (r0.accountsOTPCheck(cArr)) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("OTPSecurity.Checked", true);
                NavHostFragment.o2(this).L(R.id.nav_otp, bundle, new jl1.a().g(R.id.nav_otp_password, true).a());
                return;
            }
            this.J0.b();
            this.J0.invalidate();
            this.M0 = 1;
            H2();
            FragmentActivity H = H();
            if (H == null || (vibrator = (Vibrator) H.getSystemService("vibrator")) == null) {
                return;
            }
            vibrator.vibrate(100L);
            return;
        }
        if (this.K0 == null && r0.accountsOTPIsSet()) {
            this.K0 = Arrays.copyOf(cArr, cArr.length);
            this.J0.b();
            if (r0.accountsOTPCheck(this.K0)) {
                this.M0 = 2;
                H2();
                return;
            } else {
                this.K0 = null;
                this.M0 = 1;
                H2();
                return;
            }
        }
        char[] cArr2 = this.L0;
        if (cArr2 == null) {
            this.L0 = Arrays.copyOf(cArr, cArr.length);
            this.J0.b();
            this.M0 = 3;
            H2();
            return;
        }
        if (!Arrays.equals(cArr2, cArr)) {
            this.M0 = 4;
            this.J0.b();
            this.L0 = null;
            H2();
            return;
        }
        if (r0.accountsOTPPassword(this.K0, cArr)) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("OTPSecurity.Checked", true);
            ij1 o2 = NavHostFragment.o2(this);
            o2.R(R.id.nav_otp_password, true);
            o2.R(R.id.nav_otp, true);
            o2.L(R.id.nav_otp, bundle2, null);
        }
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        z2(R.string.otp_title);
        if (new uo1(L()).k()) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null || !r0.accountsOTPIsSet()) {
                this.M0 = 2;
            } else {
                this.M0 = 0;
            }
            y2(o0(R.string.otp_change_password));
        } else {
            this.M0 = 0;
            y2(o0(R.string.otp_authorization));
        }
        this.J0.b();
        H2();
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.J0 = (PassDots) view.findViewById(R.id.dots);
        view.findViewById(R.id.number_0).setOnClickListener(this);
        view.findViewById(R.id.number_1).setOnClickListener(this);
        view.findViewById(R.id.number_2).setOnClickListener(this);
        view.findViewById(R.id.number_3).setOnClickListener(this);
        view.findViewById(R.id.number_4).setOnClickListener(this);
        view.findViewById(R.id.number_5).setOnClickListener(this);
        view.findViewById(R.id.number_6).setOnClickListener(this);
        view.findViewById(R.id.number_7).setOnClickListener(this);
        view.findViewById(R.id.number_8).setOnClickListener(this);
        view.findViewById(R.id.number_9).setOnClickListener(this);
        view.findViewById(R.id.number_delete).setOnClickListener(this);
        this.J0.setOnFilledListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Vibrator vibrator;
        if (view == null) {
            return;
        }
        int id = view.getId();
        boolean a = id == R.id.number_0 ? this.J0.a('0') : id == R.id.number_1 ? this.J0.a('1') : id == R.id.number_2 ? this.J0.a('2') : id == R.id.number_3 ? this.J0.a('3') : id == R.id.number_4 ? this.J0.a('4') : id == R.id.number_5 ? this.J0.a('5') : id == R.id.number_6 ? this.J0.a('6') : id == R.id.number_7 ? this.J0.a('7') : id == R.id.number_8 ? this.J0.a('8') : id == R.id.number_9 ? this.J0.a('9') : id == R.id.number_delete ? this.J0.c() : false;
        FragmentActivity H = H();
        if (H != null && (vibrator = (Vibrator) H.getSystemService("vibrator")) != null) {
            vibrator.vibrate(10L);
        }
        if (a) {
            this.J0.invalidate();
        }
    }
}
