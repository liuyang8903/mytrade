package net.metaquotes.metatrader4.ui.accounts;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.i93;
import defpackage.ih;
import defpackage.jg2;
import defpackage.k61;
import defpackage.l61;
import defpackage.ml1;
import defpackage.nw2;
import defpackage.o11;
import defpackage.pb1;
import defpackage.qc0;
import defpackage.rr1;
import defpackage.s80;
import defpackage.vm1;
import defpackage.w90;
import defpackage.ze2;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.network.BrokerInfo;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.terminal.b;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.accounts.LoginFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class LoginFragment extends q {
    public static final a S0 = new a(null);
    private static final InputFilter[] T0 = new InputFilter[0];
    private static final InputFilter[] U0 = {new InputFilter() { // from class: me1
        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            CharSequence N2;
            N2 = LoginFragment.N2(charSequence, i, i2, spanned, i3, i4);
            return N2;
        }
    }};
    public jg2 J0;
    public ih K0;
    private boolean L0 = true;
    private byte[] M0;
    private AccountRecord N0;
    private boolean O0;
    private i93 P0;
    private ServerRecord Q0;
    private View R0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final void a(jg2 jg2Var, long j, ServerRecord serverRecord, boolean z, boolean z2) {
            if (jg2Var == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("login", j);
            bundle.putParcelable("label", serverRecord);
            bundle.putBoolean("needOTP", z);
            bundle.putBoolean("checkLimitedAccess", z2);
            jg2Var.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_login, bundle);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return new b(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                b.a aVar = net.metaquotes.metatrader4.terminal.b.a;
                this.n = 1;
                if (aVar.b(null, false, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c implements ze2 {
        final /* synthetic */ o11 a;

        c(o11 o11Var) {
            this.a = o11Var;
        }

        @Override // defpackage.ze2
        public void b(Exception exc) {
            o11 o11Var = this.a;
            if (o11Var != null) {
                o11Var.a();
            }
        }

        @Override // defpackage.ze2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            net.metaquotes.metatrader4.terminal.a r0;
            if (list != null && !list.isEmpty() && (r0 = net.metaquotes.metatrader4.terminal.a.r0()) != null) {
                r0.u((BrokerInfo) list.get(0));
            }
            o11 o11Var = this.a;
            if (o11Var != null) {
                o11Var.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence N2(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        k61.b(charSequence);
        if (charSequence.length() != 0) {
            return "";
        }
        k61.b(spanned);
        return spanned.subSequence(i3, i4);
    }

    private final void O2() {
        CheckBox checkBox;
        View s0 = s0();
        if (s0 == null || (checkBox = (CheckBox) s0.findViewById(R.id.save_password)) == null) {
            return;
        }
        final boolean isChecked = checkBox.isChecked();
        EditText editText = (EditText) s0.findViewById(R.id.password);
        String obj = editText.getText().toString();
        AccountRecord accountRecord = this.N0;
        k61.b(accountRecord);
        if (accountRecord.s && k61.a(obj, "\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000")) {
            obj = null;
        } else {
            if (TextUtils.isEmpty(obj)) {
                Toast.makeText(H(), R.string.password_required, 0).show();
                editText.requestFocus();
                return;
            }
            k61.b(obj);
            if (obj.length() > 0 && obj.charAt(0) == 0 && !k61.a(obj, "\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000")) {
                Toast.makeText(H(), R.string.auth_failed, 0).show();
                editText.requestFocus();
                return;
            }
        }
        final String str = obj;
        final net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            AccountRecord accountRecord2 = this.N0;
            k61.b(accountRecord2);
            if (r0.getServerHash(accountRecord2.o) == null) {
                AccountRecord accountRecord3 = this.N0;
                k61.b(accountRecord3);
                X2(accountRecord3.o, new o11() { // from class: oe1
                    @Override // defpackage.o11
                    public final void a() {
                        LoginFragment.P2(a.this, this, str, isChecked);
                    }
                });
            } else {
                AccountRecord accountRecord4 = this.N0;
                k61.b(accountRecord4);
                r0.l(accountRecord4.n, str, isChecked);
            }
        }
        AccountRecord accountRecord5 = this.N0;
        k61.b(accountRecord5);
        R2(null, accountRecord5.n, str, isChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(net.metaquotes.metatrader4.terminal.a aVar, LoginFragment loginFragment, String str, boolean z) {
        AccountRecord accountRecord = loginFragment.N0;
        k61.b(accountRecord);
        aVar.l(accountRecord.n, str, z);
    }

    private final void Q2() {
        CheckBox checkBox;
        View s0 = s0();
        if (s0 == null || (checkBox = (CheckBox) s0.findViewById(R.id.save_password)) == null) {
            return;
        }
        boolean isChecked = checkBox.isChecked();
        EditText editText = (EditText) s0.findViewById(R.id.login);
        String obj = editText.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            Toast.makeText(H(), R.string.login_required, 0).show();
            editText.requestFocus();
            return;
        }
        try {
            long parseInt = Integer.parseInt(obj);
            if (parseInt <= 0) {
                Toast.makeText(H(), R.string.login_required, 0).show();
                editText.requestFocus();
                return;
            }
            EditText editText2 = (EditText) s0.findViewById(R.id.password);
            String obj2 = editText2.getText().toString();
            if (!TextUtils.isEmpty(obj2)) {
                R2(this.M0, parseInt, obj2, isChecked);
            } else {
                Toast.makeText(H(), R.string.password_required, 0).show();
                editText2.requestFocus();
            }
        } catch (NumberFormatException unused) {
            Toast.makeText(H(), R.string.incorrect_login, 0).show();
            editText.requestFocus();
        }
    }

    private final void S2() {
        if (this.L0 || this.N0 == null) {
            Q2();
        } else {
            O2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T2(View view, View view2, MotionEvent motionEvent) {
        if (view != null) {
            view.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 0);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U2(View view, View view2, MotionEvent motionEvent) {
        if (view != null) {
            view.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 0);
            }
        }
        return false;
    }

    private final void V2(View view, ServerRecord serverRecord, String str, String str2, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str)) {
            EditText editText = (EditText) view.findViewById(R.id.login);
            editText.setText(str);
            if (this.L0) {
                editText.setFilters(T0);
                editText.setFocusable(true);
                editText.setEnabled(true);
                editText.setInputType(2);
            } else {
                editText.setFilters(U0);
                editText.setFocusable(false);
                editText.setEnabled(false);
                editText.setInputType(0);
                Resources i0 = i0();
                k61.d(i0, "getResources(...)");
                editText.setTextColor(i0.getColor(R.color.hint_text));
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            ((EditText) view.findViewById(R.id.password)).setText(str2);
        }
        View findViewById = view.findViewById(R.id.otp_box);
        if (findViewById != null) {
            findViewById.setVisibility(z2 ? 0 : 8);
        }
        if (serverRecord != null) {
            ((TextView) view.findViewById(R.id.server_name)).setText(serverRecord.m);
            ((TextView) view.findViewById(R.id.server_title)).setText(serverRecord.n);
            vm1.F((ImageView) view.findViewById(R.id.icon), serverRecord, false);
        }
        float f = i0().getDisplayMetrics().density;
        View findViewById2 = view.findViewById(R.id.save_password);
        k61.c(findViewById2, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) findViewById2;
        checkBox.setChecked(z);
        checkBox.setPadding(checkBox.getPaddingLeft() + ((int) ((f * 5.0f) + 0.5f)), checkBox.getPaddingTop(), checkBox.getPaddingRight(), checkBox.getPaddingBottom());
        Button button = (Button) view.findViewById(R.id.login_button);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: ne1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LoginFragment.W2(LoginFragment.this, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W2(LoginFragment loginFragment, View view) {
        loginFragment.S2();
    }

    private final void X2(String str, o11 o11Var) {
        ih ihVar = this.K0;
        k61.b(ihVar);
        ihVar.d(str, new c(o11Var));
    }

    public final void R2(byte[] bArr, long j, String str, boolean z) {
        Bundle L;
        View s0;
        TextView textView;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && (L = L()) != null && L.getBoolean("needOTP", false) && (s0 = s0()) != null && (textView = (TextView) s0.findViewById(R.id.otp)) != null) {
            r0.accountsOTPSet(textView.getText().toString());
        }
        if (r0 != null && bArr != null) {
            MQString mQString = new MQString();
            mQString.a(String.valueOf(j));
            if (r0.accountsAdd(bArr, mQString, j, z ? str : null)) {
                r0.l(j, str, z);
            }
            mQString.e();
            r0.l(j, str, z);
        }
        if (!ml1.j()) {
            NavHostFragment.t0.a(this).L(R.id.nav_accounts, null, rr1.a.l(new rr1.a(), R.id.nav_accounts, true, false, 4, null).a());
            return;
        }
        jg2 jg2Var = this.J0;
        k61.b(jg2Var);
        jg2Var.c(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k61.e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_login, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        D2();
        Bundle L = L();
        k61.b(L);
        A2(L.getBoolean("is_demo", false) ? R.string.open_demo_account_title : R.string.login_with_existing_account_short_title);
        z2(o0(R.string.login_activity_title));
        this.P0 = net.metaquotes.metatrader4.terminal.b.a.a();
        ci.b(pb1.a(this), null, null, new b(null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ad, code lost:
    
        if (r2.s == false) goto L26;
     */
    @Override // defpackage.oc, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n1(android.view.View r15, android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.accounts.LoginFragment.n1(android.view.View, android.os.Bundle):void");
    }
}
