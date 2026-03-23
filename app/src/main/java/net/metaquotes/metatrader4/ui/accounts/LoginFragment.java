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
import defpackage.ah;
import defpackage.cx0;
import defpackage.e52;
import defpackage.e62;
import defpackage.g52;
import defpackage.jl1;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.of1;
import defpackage.oh;
import defpackage.q61;
import defpackage.qu2;
import defpackage.sa0;
import defpackage.sv2;
import defpackage.ug1;
import defpackage.v11;
import defpackage.w11;
import defpackage.zr0;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.network.BrokerInfo;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.terminal.b;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.accounts.LoginFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class LoginFragment extends q {
    public static final a S0 = new a(null);
    private static final InputFilter[] T0 = new InputFilter[0];
    private static final InputFilter[] U0 = {new InputFilter() { // from class: k91
        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            CharSequence M2;
            M2 = LoginFragment.M2(charSequence, i, i2, spanned, i3, i4);
            return M2;
        }
    }};
    public e62 J0;
    public ah K0;
    private boolean L0 = true;
    private byte[] M0;
    private AccountRecord N0;
    private boolean O0;
    private sv2 P0;
    private ServerRecord Q0;
    private View R0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final void a(e62 e62Var, long j, ServerRecord serverRecord, boolean z, boolean z2) {
            if (e62Var == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("login", j);
            bundle.putParcelable("label", serverRecord);
            bundle.putBoolean("needOTP", z);
            bundle.putBoolean("checkLimitedAccess", z2);
            e62Var.d(of1.j() ? R.id.content_dialog : R.id.content, R.id.nav_login, bundle);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;

        b(n70 n70Var) {
            super(2, n70Var);
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new b(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                b.a aVar = net.metaquotes.metatrader4.terminal.b.a;
                this.q = 1;
                if (aVar.b(null, false, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements e52 {
        final /* synthetic */ cx0 a;

        c(cx0 cx0Var) {
            this.a = cx0Var;
        }

        @Override // defpackage.e52
        public void b(Exception exc) {
            cx0 cx0Var = this.a;
            if (cx0Var != null) {
                cx0Var.a();
            }
        }

        @Override // defpackage.e52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            net.metaquotes.metatrader4.terminal.a r0;
            if (list != null && !list.isEmpty() && (r0 = net.metaquotes.metatrader4.terminal.a.r0()) != null) {
                r0.u((BrokerInfo) list.get(0));
            }
            cx0 cx0Var = this.a;
            if (cx0Var != null) {
                cx0Var.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence M2(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        v11.b(charSequence);
        if (charSequence.length() != 0) {
            return "";
        }
        v11.b(spanned);
        return spanned.subSequence(i3, i4);
    }

    private final void N2() {
        CheckBox checkBox;
        View s0 = s0();
        if (s0 == null || (checkBox = (CheckBox) s0.findViewById(R.id.save_password)) == null) {
            return;
        }
        final boolean isChecked = checkBox.isChecked();
        EditText editText = (EditText) s0.findViewById(R.id.password);
        String obj = editText.getText().toString();
        AccountRecord accountRecord = this.N0;
        v11.b(accountRecord);
        if (accountRecord.s && v11.a(obj, "\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000")) {
            obj = null;
        } else {
            if (TextUtils.isEmpty(obj)) {
                Toast.makeText(H(), R.string.password_required, 0).show();
                editText.requestFocus();
                return;
            }
            v11.b(obj);
            if (obj.length() > 0 && obj.charAt(0) == 0 && !v11.a(obj, "\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000")) {
                Toast.makeText(H(), R.string.auth_failed, 0).show();
                editText.requestFocus();
                return;
            }
        }
        final String str = obj;
        final net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            AccountRecord accountRecord2 = this.N0;
            v11.b(accountRecord2);
            if (r0.getServerHash(accountRecord2.o) == null) {
                AccountRecord accountRecord3 = this.N0;
                v11.b(accountRecord3);
                W2(accountRecord3.o, new cx0() { // from class: m91
                    @Override // defpackage.cx0
                    public final void a() {
                        LoginFragment.O2(a.this, this, str, isChecked);
                    }
                });
            } else {
                AccountRecord accountRecord4 = this.N0;
                v11.b(accountRecord4);
                r0.l(accountRecord4.n, str, isChecked);
            }
        }
        AccountRecord accountRecord5 = this.N0;
        v11.b(accountRecord5);
        Q2(null, accountRecord5.n, str, isChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(net.metaquotes.metatrader4.terminal.a aVar, LoginFragment loginFragment, String str, boolean z) {
        AccountRecord accountRecord = loginFragment.N0;
        v11.b(accountRecord);
        aVar.l(accountRecord.n, str, z);
    }

    private final void P2() {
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
                Q2(this.M0, parseInt, obj2, isChecked);
            } else {
                Toast.makeText(H(), R.string.password_required, 0).show();
                editText2.requestFocus();
            }
        } catch (NumberFormatException unused) {
            Toast.makeText(H(), R.string.incorrect_login, 0).show();
            editText.requestFocus();
        }
    }

    private final void R2() {
        if (this.L0 || this.N0 == null) {
            P2();
        } else {
            N2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S2(View view, View view2, MotionEvent motionEvent) {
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

    private final void U2(View view, ServerRecord serverRecord, String str, String str2, boolean z, boolean z2) {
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
                v11.d(i0, "getResources(...)");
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
            ug1.E((ImageView) view.findViewById(R.id.icon), serverRecord, false);
        }
        float f = i0().getDisplayMetrics().density;
        View findViewById2 = view.findViewById(R.id.save_password);
        v11.c(findViewById2, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) findViewById2;
        checkBox.setChecked(z);
        checkBox.setPadding(checkBox.getPaddingLeft() + ((int) ((f * 5.0f) + 0.5f)), checkBox.getPaddingTop(), checkBox.getPaddingRight(), checkBox.getPaddingBottom());
        Button button = (Button) view.findViewById(R.id.login_button);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: l91
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LoginFragment.V2(LoginFragment.this, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(LoginFragment loginFragment, View view) {
        loginFragment.R2();
    }

    private final void W2(String str, cx0 cx0Var) {
        ah ahVar = this.K0;
        v11.b(ahVar);
        ahVar.d(str, new c(cx0Var));
    }

    public final void Q2(byte[] bArr, long j, String str, boolean z) {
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
        if (!of1.j()) {
            NavHostFragment.t0.a(this).L(R.id.nav_accounts, null, jl1.a.l(new jl1.a(), R.id.nav_accounts, true, false, 4, null).a());
            return;
        }
        e62 e62Var = this.J0;
        v11.b(e62Var);
        e62Var.c(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v11.e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_login, viewGroup, false);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        Bundle L = L();
        v11.b(L);
        z2(L.getBoolean("is_demo", false) ? R.string.open_demo_account_title : R.string.login_with_existing_account_short_title);
        y2(o0(R.string.login_activity_title));
        this.P0 = net.metaquotes.metatrader4.terminal.b.a.a();
        oh.b(q61.a(this), null, null, new b(null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ad, code lost:
    
        if (r2.s == false) goto L26;
     */
    @Override // defpackage.jc, androidx.fragment.app.Fragment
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
