package defpackage;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import defpackage.le2;
import java.util.Locale;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class co extends k01 {
    y30 M0;
    pk2 N0;
    private cl0 O0;
    private ChatUser P0;
    private TabLayout Q0;
    private EditText R0;
    private TextView S0;
    private ProgressBar T0;

    private void c3() {
        if (this.N0.a()) {
            this.G0.setMinimumHeight((int) (nl1.c() / 2.0f));
        }
    }

    private void d3() {
        R2(this.T0);
        String obj = this.R0.getText().toString();
        r30 e3 = e3();
        cl0 cl0Var = this.O0;
        if (cl0Var != null) {
            this.M0.g(obj, e3, cl0Var, new e21() { // from class: bo
                @Override // defpackage.e21
                public final void a(Object obj2) {
                    co.this.i3((le2) obj2);
                }
            });
            return;
        }
        ChatUser chatUser = this.P0;
        if (chatUser != null) {
            this.M0.h(obj, e3, chatUser, new e21() { // from class: bo
                @Override // defpackage.e21
                public final void a(Object obj2) {
                    co.this.i3((le2) obj2);
                }
            });
        }
    }

    private r30 e3() {
        int selectedTabPosition = this.Q0.getSelectedTabPosition();
        return selectedTabPosition != 0 ? selectedTabPosition != 1 ? selectedTabPosition != 2 ? r30.p : r30.o : r30.n : r30.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        if (m3()) {
            d3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3(le2 le2Var) {
        if (z0()) {
            return;
        }
        J2(this.T0);
        if (le2Var.f() != le2.a.SUCCESS) {
            O2(hb2.L);
        } else {
            n2();
            O2(hb2.E0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(String str) {
        this.S0.setText(String.format(Locale.getDefault(), "%d/%d", Integer.valueOf(str.length()), 150));
    }

    private boolean m3() {
        if (e3() != r30.p || !TextUtils.isEmpty(this.R0.getText())) {
            return true;
        }
        this.R0.setError(o0(hb2.g1));
        return false;
    }

    @Override // defpackage.kg
    protected int H2() {
        return za2.c;
    }

    @Override // defpackage.kg
    public String I2() {
        return co.class.getSimpleName();
    }

    @Override // defpackage.kg
    protected void L2() {
        this.Q0 = (TabLayout) F2(ma2.X3);
        this.R0 = (EditText) F2(ma2.L0);
        this.S0 = (TextView) F2(ma2.M0);
        this.T0 = (ProgressBar) F2(ma2.W1);
        this.R0.addTextChangedListener(new b21() { // from class: xn
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                a21.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                a21.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                a21.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.b21
            public final void q(String str) {
                co.this.l3(str);
            }
        });
        l3("");
        F2(ma2.A).setOnClickListener(new View.OnClickListener() { // from class: yn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                co.this.f3(view);
            }
        });
        F2(ma2.M).setOnClickListener(new View.OnClickListener() { // from class: zn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                co.this.g3(view);
            }
        });
        F2(ma2.n0).setOnClickListener(new View.OnClickListener() { // from class: ao
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                co.this.h3(view);
            }
        });
        c3();
    }

    public co j3(cl0 cl0Var) {
        this.O0 = cl0Var;
        return this;
    }

    public co k3(ChatUser chatUser) {
        this.P0 = chatUser;
        return this;
    }

    @Override // defpackage.kg, com.google.android.material.bottomsheet.b, defpackage.z6, androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        Dialog s2 = super.s2(bundle);
        Window window = s2.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        return s2;
    }
}
