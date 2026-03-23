package net.metaquotes.metatrader4.ui.mail;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.e62;
import defpackage.of1;
import defpackage.u10;
import net.metaquotes.common.ui.MetaTraderSpinner;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.MailAddress;
import net.metaquotes.metatrader4.types.MailMessage;
import net.metaquotes.metatrader4.ui.mail.SendMailFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class SendMailFragment extends c implements TextWatcher {
    private MailMessage K0;
    e62 O0;
    private long J0 = 0;
    private TextView L0 = null;
    private EditText M0 = null;
    private EditText N0 = null;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class a extends BaseAdapter {
        final Context m;
        private int n;

        public a(Context context) {
            this.n = 0;
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            this.m = context;
            this.n = r0 != null ? r0.mailAddressTotal() : 0;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.n;
        }

        @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(R.layout.record_param_spinner_dropdown, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.param_title);
            if (textView != null) {
                MailAddress mailAddress = (MailAddress) getItem(i);
                textView.setText(mailAddress == null ? null : mailAddress.b);
            }
            return view;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null) {
                return null;
            }
            return r0.mailAddressGet(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(R.layout.record_param_spinner, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(R.id.param_hint);
            if (textView != null) {
                textView.setText(R.string.mail_send_to_hint);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.param_title);
            if (textView2 != null) {
                MailAddress mailAddress = (MailAddress) getItem(i);
                textView2.setText(mailAddress == null ? null : mailAddress.b);
            }
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            this.n = r0 == null ? 0 : r0.mailAddressTotal();
            super.notifyDataSetChanged();
        }
    }

    private MQString I2(EditText editText) {
        Editable text;
        if (editText == null || (text = editText.getText()) == null) {
            return null;
        }
        MQString mQString = new MQString();
        mQString.a(text.toString().replace("\n", "\r\n"));
        return mQString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        this.M0.requestFocus();
    }

    private boolean K2() {
        EditText editText;
        View s0 = s0();
        if (s0 == null) {
            return false;
        }
        MetaTraderSpinner metaTraderSpinner = (MetaTraderSpinner) s0.findViewById(R.id.param_send_to);
        if (this.M0 == null || (editText = this.N0) == null || metaTraderSpinner == null) {
            return false;
        }
        MQString I2 = I2(editText);
        MQString I22 = I2(this.M0);
        if (TextUtils.isEmpty(I2)) {
            this.N0.requestFocus();
            I2.e();
            I22.e();
            return false;
        }
        if (TextUtils.isEmpty(I22)) {
            this.M0.requestFocus();
            I2.e();
            I22.e();
            return false;
        }
        MailAddress mailAddress = (MailAddress) metaTraderSpinner.getSelectedItem();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && mailAddress != null && I22 != null && I2 != null && r0.mailSend(mailAddress.a, I22, I22.toString(), I2, I2.length())) {
            NavHostFragment.o2(this).P();
        }
        I2.e();
        I22.e();
        return true;
    }

    private void L2(MetaTraderSpinner metaTraderSpinner, a aVar) {
        if (this.K0 != null) {
            for (int i = 0; i < aVar.getCount(); i++) {
                MailAddress mailAddress = (MailAddress) aVar.getItem(i);
                if (mailAddress != null && mailAddress.a == this.K0.d) {
                    metaTraderSpinner.setSelection(i);
                    metaTraderSpinner.setEnabled(false);
                    return;
                }
            }
            for (int i2 = 0; i2 < aVar.getCount(); i2++) {
                MailAddress mailAddress2 = (MailAddress) aVar.getItem(i2);
                if (mailAddress2 != null && mailAddress2.a == this.K0.f) {
                    metaTraderSpinner.setSelection(i2);
                    metaTraderSpinner.setEnabled(false);
                    return;
                }
            }
        }
    }

    private void M2() {
        u2();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (!of1.j()) {
            Z1(true);
        }
        Bundle L = L();
        if (L != null) {
            this.J0 = L.getLong("ParentId", 0L);
        }
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            this.K0 = r0.mailGetById(this.J0);
        }
        return layoutInflater.inflate(R.layout.fragment_send_mail, viewGroup, false);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        M2();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        return menuItem.getItemId() == R.id.menu_mail_send ? K2() : super.c1(menuItem);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        z2(R.string.menu_mail);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        MailMessage mailMessage;
        String str;
        super.n1(view, bundle);
        a aVar = new a(H());
        MetaTraderSpinner metaTraderSpinner = (MetaTraderSpinner) view.findViewById(R.id.param_send_to);
        this.N0 = (EditText) view.findViewById(R.id.param_text);
        this.L0 = (TextView) view.findViewById(R.id.title_subject);
        this.M0 = (EditText) view.findViewById(R.id.param_subject);
        TextView textView = this.L0;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: nb2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SendMailFragment.this.J2(view2);
                }
            });
        }
        EditText editText = this.M0;
        if (editText != null) {
            editText.addTextChangedListener(this);
        }
        EditText editText2 = this.N0;
        if (editText2 != null) {
            editText2.addTextChangedListener(this);
        }
        if (metaTraderSpinner != null) {
            metaTraderSpinner.setAdapter((SpinnerAdapter) aVar);
            L2(metaTraderSpinner, aVar);
        }
        EditText editText3 = (EditText) view.findViewById(R.id.param_subject);
        if (editText3 != null && (mailMessage = this.K0) != null && (str = mailMessage.b) != null) {
            int i = 3;
            if (str.startsWith("Re:")) {
                editText3.setText("Re[1]:" + this.K0.b.substring(3));
            } else if (this.K0.b.startsWith("Re[")) {
                long j = 0;
                while (i < this.K0.b.length() && Character.isDigit(this.K0.b.charAt(i))) {
                    j = (j * 10) + Character.getNumericValue(this.K0.b.charAt(i));
                    i++;
                }
                if (i < this.K0.b.length() && this.K0.b.charAt(i) == ']') {
                    editText3.setText("Re[" + (j + 1) + this.K0.b.substring(i));
                }
            } else {
                editText3.setText("Re: " + this.K0.b);
            }
        }
        if (of1.j()) {
            M2();
        }
    }

    @Override // defpackage.jc
    public void w2(Menu menu, MenuInflater menuInflater) {
        super.w2(menu, menuInflater);
        boolean z = false;
        MenuItem add = menu.add(0, R.id.menu_mail_send, 0, R.string.mail_send);
        add.setIcon(new u10(N()).d(R.drawable.ic_send_mail));
        add.setShowAsAction(2);
        EditText editText = this.N0;
        if (editText == null || this.M0 == null) {
            add.setEnabled(false);
            return;
        }
        Editable text = editText.getText();
        Editable text2 = this.M0.getText();
        if (text != null && text.length() > 0 && text2 != null && text2.length() > 0) {
            z = true;
        }
        add.setEnabled(z);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
