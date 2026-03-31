package net.metaquotes.metatrader4.ui.otp;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.d82;
import defpackage.dm0;
import defpackage.eu2;
import defpackage.f21;
import defpackage.g10;
import defpackage.oc;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.otp.OTPBindFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class OTPBindFragment extends oc implements View.OnClickListener {
    private ServerRecord G0;
    private boolean H0;
    private CheckBox I0;
    private TextView J0;
    private TextView K0;
    private final c L0 = new c();
    private final View.OnClickListener M0 = new a();
    private final View.OnClickListener N0 = new View.OnClickListener() { // from class: ow1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OTPBindFragment.this.U2(view);
        }
    };
    private final d82 O0 = new b();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                OTPBindFragment.this.L0.n2();
                r0.accountsOTPBindCancel();
                OTPBindFragment.this.H0 = false;
                FragmentActivity H = OTPBindFragment.this.H();
                if (H != null) {
                    H.invalidateOptionsMenu();
                }
                OTPBindFragment.this.a3(true);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements d82 {
        b() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            if (OTPBindFragment.this.H0) {
                if (i == 0) {
                    boolean isChecked = OTPBindFragment.this.I0 != null ? OTPBindFragment.this.I0.isChecked() : true;
                    OTPBindFragment.this.L0.L2(String.format(OTPBindFragment.this.o0(isChecked ? R.string.otp_bind_success : R.string.otp_unbind_success), Long.valueOf(OTPBindFragment.this.J0 != null ? Long.parseLong(OTPBindFragment.this.J0.getText().toString()) : 0L)), OTPBindFragment.this.o0(R.string.ok), OTPBindFragment.this.N0);
                    if (isChecked) {
                        dm0.m();
                    } else {
                        dm0.n();
                    }
                    NavHostFragment.o2(OTPBindFragment.this).P();
                } else {
                    int a = g10.a(i);
                    String o0 = a > 0 ? OTPBindFragment.this.o0(a) : String.valueOf(i);
                    OTPBindFragment.this.L0.J2(OTPBindFragment.this.o0(R.string.otp_operation_failed), "(" + o0 + ")", OTPBindFragment.this.o0(R.string.ok), OTPBindFragment.this.N0);
                }
            }
            OTPBindFragment.this.H0 = false;
            OTPBindFragment.this.a3(true);
            OTPBindFragment.this.v2();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c extends f21 {
        public void J2(String str, String str2, String str3, View.OnClickListener onClickListener) {
            B2();
            F2(str).D2(str2).E2(R.drawable.dialog_error).G2(str3, onClickListener);
            I2();
        }

        public void K2(String str, String str2, View.OnClickListener onClickListener) {
            B2();
            F2(str).H2().G2(str2, onClickListener);
            I2();
        }

        public void L2(String str, String str2, View.OnClickListener onClickListener) {
            B2();
            F2(str).E2(R.drawable.dialog_ok).G2(str2, onClickListener);
            I2();
        }
    }

    private void T2(Bundle bundle) {
        View s0 = s0();
        if (bundle == null || s0 == null) {
            return;
        }
        TextView textView = (TextView) s0.findViewById(R.id.login);
        TextView textView2 = (TextView) s0.findViewById(R.id.password);
        if (textView != null) {
            try {
                bundle.putLong("Bind.Login", Long.parseLong(textView.getText().toString()));
            } catch (NumberFormatException unused) {
                bundle.putLong("Bind.Login", 0L);
            }
        }
        if (textView2 != null) {
            bundle.putString("Bind.Password", textView2.getText().toString());
        } else {
            bundle.putString("Bind.Password", null);
        }
        CheckBox checkBox = this.I0;
        if (checkBox != null) {
            bundle.putBoolean("Bind.Bind", checkBox.isChecked());
        } else {
            bundle.putBoolean("Bind.Bind", true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        this.L0.n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        X2(this.J0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W2(Bundle bundle, View view, boolean z) {
        long j;
        if (z || view == null) {
            return;
        }
        boolean z2 = true;
        if (bundle != null && !bundle.getBoolean("Bind.Bind", true)) {
            z2 = false;
        }
        try {
            j = Long.parseLong(((TextView) view).getText().toString());
        } catch (NullPointerException | NumberFormatException unused) {
            j = 0;
        }
        Y2(z2, j, this.G0);
    }

    private void X2(TextView textView) {
        v2();
        try {
            long parseLong = Long.parseLong(textView.getText().toString());
            CheckBox checkBox = this.I0;
            if (checkBox != null) {
                Y2(checkBox.isChecked(), parseLong, this.G0);
            }
        } catch (NullPointerException | NumberFormatException unused) {
        }
    }

    private void Y2(boolean z, long j, ServerRecord serverRecord) {
        View findViewById;
        View s0 = s0();
        if (s0 == null || (findViewById = s0.findViewById(R.id.otp_description_box)) == null) {
            return;
        }
        if (j <= 0 || serverRecord == null || serverRecord.m == null) {
            findViewById.setVisibility(8);
            return;
        }
        findViewById.setVisibility(0);
        TextView textView = (TextView) s0.findViewById(R.id.otp_description);
        if (textView != null) {
            textView.setText(String.format(o0(z ? R.string.otp_bind_description : R.string.otp_unbind_description), Long.valueOf(j), serverRecord.m));
        }
    }

    private void Z2(ServerRecord serverRecord) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        TextView textView = (TextView) s0.findViewById(R.id.server_title);
        View findViewById = s0.findViewById(R.id.choose_server_hint);
        TextView textView2 = (TextView) s0.findViewById(R.id.server_hint);
        ImageView imageView = (ImageView) s0.findViewById(R.id.server_icon);
        if (serverRecord == null) {
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
                imageView.setImageResource(R.drawable.ic_server_default);
                return;
            }
            return;
        }
        if (findViewById == null || textView == null || textView2 == null || imageView == null || this.G0 == null) {
            return;
        }
        findViewById.setVisibility(8);
        textView.setText(this.G0.m);
        textView2.setText(this.G0.n);
        StringBuilder i = eu2.i();
        if (i != null) {
            i.append(serverRecord.o);
            Bitmap decodeFile = BitmapFactory.decodeFile(i.toString());
            if (decodeFile != null) {
                imageView.setImageBitmap(decodeFile);
                imageView.setVisibility(0);
            }
        } else {
            imageView.setVisibility(8);
        }
        textView.setVisibility(0);
        textView2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a3(boolean z) {
        FragmentActivity H = H();
        if (H != null) {
            View findViewById = H.findViewById(R.id.choose_server);
            if (findViewById != null) {
                findViewById.setEnabled(z);
            }
            View findViewById2 = H.findViewById(R.id.login);
            if (findViewById2 != null) {
                findViewById2.setEnabled(z);
            }
            View findViewById3 = H.findViewById(R.id.password);
            if (findViewById3 != null) {
                findViewById3.setEnabled(z);
            }
            CheckBox checkBox = this.I0;
            if (checkBox != null) {
                checkBox.setEnabled(z);
            }
        }
    }

    private void b3() {
        String str;
        long j;
        View s0 = s0();
        final Bundle L = L();
        if (s0 == null) {
            return;
        }
        boolean z = true;
        if (L != null) {
            j = L.getLong("Bind.Login", 0L);
            str = L.getString("Bind.Password", null);
            z = L.getBoolean("Bind.Bind", true);
            this.G0 = (ServerRecord) L.getParcelable("label");
        } else {
            this.G0 = null;
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 != null) {
                j = r0.h();
                this.G0 = r0.seversGetForAccount(j);
                str = "";
            } else {
                str = "";
                j = 0;
            }
        }
        if (j > 0) {
            this.J0.setText(Long.toString(j));
        }
        s0.findViewById(R.id.login).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: qw1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                OTPBindFragment.this.W2(L, view, z2);
            }
        });
        if (str == null || str.isEmpty()) {
            ((TextView) s0.findViewById(R.id.password)).setText("");
        } else {
            ((TextView) s0.findViewById(R.id.password)).setText(str);
        }
        this.I0.setChecked(z);
        Z2(this.G0);
        Y2(z, j, this.G0);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_otp_bind, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        ServerRecord serverRecord = this.G0;
        byte[] bArr = serverRecord != null ? serverRecord.hash : null;
        boolean isChecked = this.I0.isChecked();
        String charSequence = this.K0.getText().toString();
        try {
            long parseLong = Long.parseLong(this.J0.getText().toString());
            if (bArr == null || charSequence == null || charSequence.isEmpty() || parseLong == 0) {
                Toast.makeText(R1(), R.string.otp_invalid_parameters, 1).show();
                return false;
            }
            this.H0 = true;
            v2();
            a3(false);
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return false;
            }
            Publisher.subscribe(7001, this.O0);
            if (!r0.accountsOTPBind(isChecked, parseLong, charSequence, bArr)) {
                Publisher.unsubscribe(7001, this.O0);
                this.H0 = false;
                v2();
                a3(true);
            }
            this.L0.A2(c0(), null);
            this.L0.K2(o0(R.string.otp_processing), o0(R.string.cancel), this.M0);
            return true;
        } catch (NumberFormatException unused) {
            Toast.makeText(R1(), R.string.otp_invalid_parameters, 1).show();
            return false;
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(R.string.otp_title);
        z2(i0().getString(R.string.otp_account_bind));
        View s0 = s0();
        if (s0 != null) {
            TextView textView = (TextView) s0.findViewById(R.id.login);
            if (textView != null) {
                textView.setText("");
            }
            TextView textView2 = (TextView) s0.findViewById(R.id.password);
            if (textView2 != null) {
                textView2.setText("");
            }
        }
        b3();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Publisher.unsubscribe(7001, this.O0);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        view.findViewById(R.id.choose_server).setOnClickListener(this);
        view.findViewById(R.id.bind_check).setOnClickListener(this);
        this.J0 = (TextView) view.findViewById(R.id.login);
        this.K0 = (TextView) view.findViewById(R.id.password);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.check);
        this.I0 = checkBox;
        checkBox.setOnClickListener(new View.OnClickListener() { // from class: pw1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OTPBindFragment.this.V2(view2);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.bind_check) {
            if (id == R.id.choose_server) {
                Bundle bundle = new Bundle();
                T2(bundle);
                NavHostFragment.o2(this).K(R.id.nav_server_list, bundle);
                return;
            }
            return;
        }
        CheckBox checkBox = this.I0;
        if (checkBox != null) {
            checkBox.setChecked(!checkBox.isChecked());
        }
        v2();
        try {
            long parseLong = Long.parseLong(((TextView) s0().findViewById(R.id.login)).getText().toString());
            CheckBox checkBox2 = this.I0;
            if (checkBox2 != null) {
                Y2(checkBox2.isChecked(), parseLong, this.G0);
            }
        } catch (NullPointerException | NumberFormatException unused) {
        }
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        super.x2(menu, menuInflater);
        CheckBox checkBox = this.I0;
        MenuItem add = menu.add(0, R.id.menu_account_delete, 0, checkBox != null ? checkBox.isChecked() : true ? R.string.otp_bind_menu : R.string.otp_unbind);
        add.setShowAsAction(6);
        add.setEnabled(!this.H0);
    }
}
