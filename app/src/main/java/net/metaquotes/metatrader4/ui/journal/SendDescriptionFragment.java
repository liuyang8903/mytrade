package net.metaquotes.metatrader4.ui.journal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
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
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import defpackage.eu2;
import defpackage.gp0;
import defpackage.jg2;
import defpackage.lm2;
import defpackage.u20;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SendDescriptionFragment extends b implements TextWatcher {
    private EditText J0;
    public String K0 = "Feedback from MetaTrader 4 Android ";
    private String L0 = null;
    private int M0 = -1;
    private String N0 = null;
    boolean O0 = false;
    jg2 P0;

    private void I2(Intent intent, Activity activity) {
        String str = this.N0;
        if (str == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 24) {
            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(this.N0)));
            return;
        }
        StringBuilder g = eu2.g();
        if (g == null) {
            return;
        }
        String sb = g.toString();
        if (str.startsWith(sb)) {
            str = activity.getCacheDir().getAbsolutePath() + str.substring(sb.length());
        }
        File file = new File(str);
        try {
            file.mkdirs();
            file.delete();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            FileInputStream fileInputStream = new FileInputStream(this.N0);
            byte[] bArr = new byte[Segment.SHARE_MINIMUM];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    intent.putExtra("android.intent.extra.STREAM", gp0.a(activity, "net.metaquotes.metatrader4", file));
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException unused) {
        }
    }

    private boolean J2() {
        String str;
        FragmentActivity H = H();
        if (H == null || this.J0 == null) {
            return false;
        }
        Resources resources = H.getResources();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return false;
        }
        String e = Settings.e();
        AccountRecord accountsGet = r0.accountsGet(r0.h());
        String str2 = this.K0 + r0.h() + "-" + r0.p();
        StringBuilder sb = new StringBuilder(resources.getString(R.string.problem_description));
        sb.append(":\n\n\n");
        if (!TextUtils.isEmpty(this.J0.getText())) {
            sb.append((CharSequence) this.J0.getText());
            sb.append("\n\n");
        }
        if (accountsGet != null) {
            sb.append(accountsGet.m);
            sb.append(",\n");
            sb.append(r0.h());
            sb.append(", ");
            sb.append(r0.p());
            if (e != null) {
                sb.append(",\n");
                sb.append("MQ ID: ");
                sb.append(e);
            }
            sb.append(",\n");
            sb.append("MetaTrader 4");
            sb.append(" build ");
            sb.append(ExceptionHandler.f());
            sb.append(",\n");
            sb.append(Build.BRAND);
            sb.append(" ");
            sb.append(Build.DEVICE);
            sb.append(" (");
            sb.append(Build.DISPLAY);
            sb.append(") ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("(");
            sb.append(Build.VERSION.CODENAME);
            sb.append(")");
            sb.append(" ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("SDK");
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/html");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"mobile@metaquotes.net"});
        intent.putExtra("android.intent.extra.SUBJECT", str2);
        intent.putExtra("android.intent.extra.TEXT", sb.toString());
        I2(intent, H);
        Journal.flush();
        try {
            intent.addFlags(1207959552);
            try {
                str = o0(R.string.problem_description);
            } catch (Resources.NotFoundException | IllegalStateException | NullPointerException unused) {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            Intent createChooser = Intent.createChooser(intent, str);
            createChooser.addFlags(1);
            createChooser.addFlags(2);
            f2(createChooser);
            this.P0.c(this);
            return true;
        } catch (ActivityNotFoundException unused2) {
            Journal.add("Android", "Don't have email account");
            return false;
        }
    }

    public void K2(String str) {
        this.L0 = str;
    }

    public void L2(String str) {
        this.N0 = str;
    }

    public void M2(int i) {
        this.M0 = i;
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_send_description, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        return menuItem.getItemId() == R.id.description_done ? J2() : super.c1(menuItem);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        D2();
        A2(R.string.problem_description);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        lm2 lm2Var = new lm2(L());
        K2(lm2Var.k());
        M2(lm2Var.m());
        L2(lm2Var.l());
        EditText editText = (EditText) view.findViewById(R.id.problem_description);
        this.J0 = editText;
        String str = this.L0;
        if (str != null) {
            editText.setHint(str);
        }
        if (this.M0 != -1) {
            this.J0.addTextChangedListener(this);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.O0 = this.J0.getText().length() >= this.M0;
        v2();
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        MenuItem add = menu.add(0, R.id.description_done, 0, R.string.button_done);
        u20 u20Var = new u20(R1());
        add.setIcon(this.O0 ? u20Var.d(R.drawable.ic_send_mail) : u20Var.c(R.drawable.ic_send_mail, R.color.gray_7));
        add.setShowAsAction(2);
        if (this.M0 != -1) {
            add.setEnabled(this.O0);
        }
        super.x2(menu, menuInflater);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
