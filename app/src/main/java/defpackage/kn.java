package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import defpackage.r42;
import java.util.Locale;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class kn extends xv0 {
    y20 M0;
    t92 N0;
    private pi0 O0;
    private ChatUser P0;
    private TabLayout Q0;
    private EditText R0;
    private TextView S0;
    private ProgressBar T0;

    private void d3() {
        if (this.N0.a()) {
            this.G0.setMinimumHeight((int) (pf1.c() / 2.0f));
        }
    }

    private void e3() {
        S2(this.T0);
        String obj = this.R0.getText().toString();
        r20 f3 = f3();
        pi0 pi0Var = this.O0;
        if (pi0Var != null) {
            this.M0.g(obj, f3, pi0Var, new sx0() { // from class: jn
                @Override // defpackage.sx0
                public final void a(Object obj2) {
                    kn.this.j3((r42) obj2);
                }
            });
            return;
        }
        ChatUser chatUser = this.P0;
        if (chatUser != null) {
            this.M0.h(obj, f3, chatUser, new sx0() { // from class: jn
                @Override // defpackage.sx0
                public final void a(Object obj2) {
                    kn.this.j3((r42) obj2);
                }
            });
        }
    }

    private r20 f3() {
        int selectedTabPosition = this.Q0.getSelectedTabPosition();
        return selectedTabPosition != 0 ? selectedTabPosition != 1 ? selectedTabPosition != 2 ? r20.p : r20.o : r20.n : r20.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i3(View view) {
        if (n3()) {
            e3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3(r42 r42Var) {
        if (z0()) {
            return;
        }
        K2(this.T0);
        if (r42Var.f() != r42.a.SUCCESS) {
            P2(x12.L);
        } else {
            n2();
            P2(x12.E0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(String str) {
        this.S0.setText(String.format(Locale.getDefault(), "%d/%d", Integer.valueOf(str.length()), 150));
    }

    private boolean n3() {
        if (f3() != r20.p || !TextUtils.isEmpty(this.R0.getText())) {
            return true;
        }
        this.R0.setError(o0(x12.g1));
        return false;
    }

    @Override // defpackage.cg
    protected int I2() {
        return p12.c;
    }

    @Override // defpackage.cg
    public String J2() {
        return kn.class.getSimpleName();
    }

    @Override // defpackage.cg
    protected void M2() {
        this.Q0 = (TabLayout) G2(c12.d4);
        this.R0 = (EditText) G2(c12.Q0);
        this.S0 = (TextView) G2(c12.R0);
        this.T0 = (ProgressBar) G2(c12.b2);
        this.R0.addTextChangedListener(new px0() { // from class: fn
            @Override // android.text.TextWatcher
            public /* synthetic */ void afterTextChanged(Editable editable) {
                ox0.a(this, editable);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.b(this, charSequence, i, i2, i3);
            }

            @Override // android.text.TextWatcher
            public /* synthetic */ void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                ox0.c(this, charSequence, i, i2, i3);
            }

            @Override // defpackage.px0
            public final void q(String str) {
                kn.this.m3(str);
            }
        });
        m3("");
        G2(c12.C).setOnClickListener(new View.OnClickListener() { // from class: gn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kn.this.g3(view);
            }
        });
        G2(c12.P).setOnClickListener(new View.OnClickListener() { // from class: hn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kn.this.h3(view);
            }
        });
        G2(c12.q0).setOnClickListener(new View.OnClickListener() { // from class: in
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kn.this.i3(view);
            }
        });
        d3();
    }

    public kn k3(pi0 pi0Var) {
        this.O0 = pi0Var;
        return this;
    }

    public kn l3(ChatUser chatUser) {
        this.P0 = chatUser;
        return this;
    }
}
